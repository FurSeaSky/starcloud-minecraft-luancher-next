package cn.starcloud.core.auth.auths;

import cn.starcloud.core.auth.dto.AuthSession;
import cn.starcloud.core.auth.dto.DefaultAuthSession;
import cn.starcloud.core.auth.dto.YggdrasilAuthSession;
import cn.starcloud.core.auth.dto.YggdrasilTokenJson;
import cn.starcloud.core.auth.enums.AuthFailureReason;
import cn.starcloud.core.auth.exception.AuthException;
import cn.starcloud.core.auth.itfes.AuthHandle;
import cn.starcloud.core.auth.itfes.AuthState;
import cn.starcloud.core.auth.itfes.IAuth;
import com.google.gson.Gson;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.HashMap;

public class YggdrasilAuth implements IAuth {
  //TODO 记得补文档和测试
  private static final Logger LOG = LoggerFactory.getLogger(YggdrasilAuth.class);


  private String requestServer = "";
  private String username = "";
  private String password = "";//if can get password from computer.Then encrypt or don't encrypt is not important.
  private String clientToken = "";
  private HttpClient httpClient = HttpClient.newHttpClient();

  public void setRequestServer(String requestServer) {
    this.requestServer = requestServer;
  }

  public void setHttpClientForTest(HttpClient httpClient) {
    this.httpClient = httpClient;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public void setClientToken(String clientToken) {
    this.clientToken = clientToken;
  }
  @Override
  public AuthSession refresh(String refreshToken) throws AuthException {
    //TODO 待完成refresh
    return null;
  }

  @Override
  public void logout(String accessToken) throws AuthException {
    //TODO 待完成logout
  }

  @Override
  public AuthHandle login() {
    DefaultAuthHandle handle = new DefaultAuthHandle();
    if(requestServer.isEmpty()){
      handle.update(new AuthState.Failed(AuthFailureReason.REQUEST_SERVER_EMPTY,new AuthException("Request server is empty")));
      return handle;
    }
    if(username.isEmpty()){
      handle.update(new AuthState.Failed(AuthFailureReason.USERNAME_EMPTY,new AuthException("Username is empty")));
      return handle;
    }
    if(password.isEmpty()){
      handle.update(new AuthState.Failed(AuthFailureReason.PASSWORD_EMPTY,new AuthException("Password is empty")));
      return handle;
    }
    if(clientToken.isEmpty()){
      LOG.warn("Client token is empty");
    }
    handle.update(new AuthState.Pending());
    Gson gson = new Gson();
    HashMap<String, String> loginBody = new HashMap<>();
    loginBody.put("username", username);
    loginBody.put("password", password);
    if(!clientToken.isEmpty()){
      loginBody.put("clientToken", clientToken);
    }
    HttpRequest authenticateRequest = HttpRequest.newBuilder()
        .uri(URI.create(requestServer + "/authserver/authenticate"))
        .header("Content-Type", "application/json; charset=utf-8")
        .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(loginBody)))
        .build();
    HttpResponse<String> loginResponse = null;
    try{
      loginResponse = httpClient.send(authenticateRequest, HttpResponse.BodyHandlers.ofString());
    }catch(IOException e){
      LOG.error("Error sending request",e);
      handle.update(new AuthState.Failed(AuthFailureReason.IO_ERROR,e));
      return handle;
    }catch(InterruptedException e){
      LOG.error("Error sending request",e);
      handle.cancel();
      return handle;
    }
    if(!(loginResponse == null) && loginResponse.statusCode() == 200){
      YggdrasilTokenJson loginJson = gson.fromJson(loginResponse.body(), YggdrasilTokenJson.class);
      if(loginJson == null){
        handle.update(new AuthState.Failed(AuthFailureReason.JSON_PARSE,new AuthException("JSON parse error")));
        return handle;
      }
      if(loginJson.availableProfiles() == null || loginJson.availableProfiles().isEmpty()){
        LOG.warn("Available profiles is empty");
        handle.update(new AuthState.Failed(AuthFailureReason.JSON_PARSE,new AuthException("No available profiles")));
        return handle;
      }
      if(loginJson.selectedProfile() == null){
        LOG.warn("No selected profile");
      }
      String clientTokenToSave = (loginJson.clientToken() != null && !loginJson.clientToken().isEmpty())
          ? loginJson.clientToken()
          : this.clientToken;

      String profileName = loginJson.selectedProfile() != null
          ? loginJson.selectedProfile().name()
          : username;

      String profileUuid = loginJson.selectedProfile() != null
          ? loginJson.selectedProfile().id()
          : "";

      AuthSession baseSession = new DefaultAuthSession(
          profileName,
          profileUuid,
          loginJson.accessToken(),
          loginJson.accessToken(),
          Instant.now().plusSeconds(60L * 60 * 24 * 7)
      );

      YggdrasilAuthSession authSession = new YggdrasilAuthSession(
          baseSession,
          clientTokenToSave,
          loginJson.availableProfiles(),
          loginJson.selectedProfile()
      );
      handle.update(new AuthState.Success(authSession));
      return handle;
    }else if(!(loginResponse == null)){
      handle.update(new AuthState.Failed(AuthFailureReason.HTTP_ERROR,new AuthException("HTTP error: " + loginResponse.statusCode()+" "+loginResponse.body())));
      return handle;
    }else{
      handle.update(new AuthState.Failed(AuthFailureReason.NULLPOINTER,new AuthException("Response is null")));
      return handle;
    }
  }
}
