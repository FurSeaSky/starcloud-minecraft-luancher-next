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
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Login against a Yggdrasil (authlib-injector style) authentication server.
 *
 * <p>Configure {@link #setRequestServer(String) requestServer} plus the credentials before calling
 * {@link #login()}; the three endpoints used are {@code /authserver/authenticate}, {@code
 * /authserver/refresh} and {@code /authserver/invalidate}. Unlike {@link MicrosoftAuth} the flow is
 * a single request and {@link #login()} blocks until the server answers.
 *
 * <p>The client token is a shared secret between the launcher and the server: when the server
 * returns one it replaces the locally configured value, and {@link #logout(String)} clears it so
 * the next login starts a fresh pairing.
 */
public class YggdrasilAuth implements IAuth {
  private static final Logger LOG = LoggerFactory.getLogger(YggdrasilAuth.class);

  private String requestServer = "";
  private String username = "";
  private String password = "";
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
    if (requestServer == null || requestServer.isEmpty()) {
      throw new AuthException("Request server is empty");
    }
    if (refreshToken == null || refreshToken.isEmpty()) {
      throw new AuthException("Access token is empty");
    }
    if (clientToken == null || clientToken.isEmpty()) {
      throw new AuthException("Client token is empty");
    }

    Gson gson = new Gson();
    HashMap<String, String> body = new HashMap<>();
    body.put("accessToken", refreshToken);
    body.put("clientToken", clientToken);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(requestServer + "/authserver/refresh"))
            .header("Content-Type", "application/json; charset=utf-8")
            .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(body)))
            .build();

    HttpResponse<String> response;
    try {
      response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    } catch (IOException e) {
      LOG.error("Error sending refresh request", e);
      throw new AuthException("IO error during refresh", e);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new AuthException("Refresh interrupted", e);
    }

    if (response.statusCode() != 200) {
      throw new AuthException(
          "Refresh failed, HTTP " + response.statusCode() + ": " + response.body());
    }

    YggdrasilTokenJson json;
    try {
      json = gson.fromJson(response.body(), YggdrasilTokenJson.class);
    } catch (JsonSyntaxException e) {
      throw new AuthException("Refresh response parse error or missing accessToken", e);
    }
    if (json == null || json.accessToken() == null || json.accessToken().isEmpty()) {
      throw new AuthException("Refresh response parse error or missing accessToken");
    }

    String newClientToken =
        (json.clientToken() != null && !json.clientToken().isEmpty())
            ? json.clientToken()
            : this.clientToken;

    // 刷新后本地 clientToken 同步更新，保证下次 refresh 配对正确
    this.clientToken = newClientToken;

    String profileName = json.selectedProfile() != null ? json.selectedProfile().name() : username;
    String profileUuid = json.selectedProfile() != null ? json.selectedProfile().id() : "";

    AuthSession baseSession =
        new DefaultAuthSession(
            profileName,
            profileUuid,
            json.accessToken(),
            json.accessToken(),
            Instant.now().plusSeconds(60L * 60 * 24 * 7));

    return new YggdrasilAuthSession(
        baseSession, newClientToken, json.availableProfiles(), json.selectedProfile());
  }

  @Override
  public void logout(String accessToken) throws AuthException {
    if (requestServer == null || requestServer.isEmpty()) {
      throw new AuthException("Request server is empty");
    }
    if (accessToken == null || accessToken.isEmpty()) {
      throw new AuthException("Access token is empty");
    }
    if (clientToken == null || clientToken.isEmpty()) {
      throw new AuthException("Client token is empty");
    }

    Gson gson = new Gson();
    HashMap<String, String> body = new HashMap<>();
    body.put("accessToken", accessToken);
    body.put("clientToken", clientToken);

    HttpRequest request =
        HttpRequest.newBuilder()
            .uri(URI.create(requestServer + "/authserver/invalidate"))
            .header("Content-Type", "application/json; charset=utf-8")
            .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(body)))
            .build();

    HttpResponse<String> response;
    try {
      response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    } catch (IOException e) {
      LOG.error("Error sending invalidate request", e);
      throw new AuthException("IO error during logout", e);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new AuthException("Logout interrupted", e);
    }

    if (response.statusCode() != 204 && response.statusCode() != 200) {
      throw new AuthException(
          "Logout failed, HTTP " + response.statusCode() + ": " + response.body());
    }
    // 成功后本地清理，避免旧令牌继续被使用
    this.clientToken = "";
  }

  @Override
  public AuthHandle login() {
    DefaultAuthHandle handle = new DefaultAuthHandle();
    if (requestServer.isEmpty()) {
      handle.update(
          new AuthState.Failed(
              AuthFailureReason.REQUEST_SERVER_EMPTY,
              new AuthException("Request server is empty")));
      return handle;
    }
    if (username.isEmpty()) {
      handle.update(
          new AuthState.Failed(
              AuthFailureReason.USERNAME_EMPTY, new AuthException("Username is empty")));
      return handle;
    }
    if (password.isEmpty()) {
      handle.update(
          new AuthState.Failed(
              AuthFailureReason.PASSWORD_EMPTY, new AuthException("Password is empty")));
      return handle;
    }
    if (clientToken.isEmpty()) {
      LOG.warn("Client token is empty");
    }
    handle.update(new AuthState.Pending());
    Gson gson = new Gson();
    HashMap<String, Object> loginBody = new HashMap<>();
    loginBody.put("agent", Map.of("name", "Minecraft", "version", 1));
    loginBody.put("username", username);
    loginBody.put("password", password);
    if (!clientToken.isEmpty()) {
      loginBody.put("clientToken", clientToken);
    }
    HttpRequest authenticateRequest =
        HttpRequest.newBuilder()
            .uri(URI.create(requestServer + "/authserver/authenticate"))
            .header("Content-Type", "application/json; charset=utf-8")
            .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(loginBody)))
            .build();
    HttpResponse<String> loginResponse = null;
    try {
      loginResponse = httpClient.send(authenticateRequest, HttpResponse.BodyHandlers.ofString());
    } catch (IOException e) {
      LOG.error("Error sending request", e);
      handle.update(new AuthState.Failed(AuthFailureReason.IO_ERROR, e));
      return handle;
    } catch (InterruptedException e) {
      LOG.error("Error sending request", e);
      handle.cancel();
      return handle;
    }
    if (!(loginResponse == null) && loginResponse.statusCode() == 200) {
      YggdrasilTokenJson loginJson;
      try {
        loginJson = gson.fromJson(loginResponse.body(), YggdrasilTokenJson.class);
      } catch (JsonSyntaxException e) {
        handle.update(
            new AuthState.Failed(
                AuthFailureReason.JSON_PARSE, new AuthException("JSON parse error", e)));
        return handle;
      }
      if (loginJson == null) {
        handle.update(
            new AuthState.Failed(
                AuthFailureReason.JSON_PARSE, new AuthException("JSON parse error")));
        return handle;
      }
      if (loginJson.availableProfiles() == null || loginJson.availableProfiles().isEmpty()) {
        LOG.warn("Available profiles is empty");
        handle.update(
            new AuthState.Failed(
                AuthFailureReason.JSON_PARSE, new AuthException("No available profiles")));
        return handle;
      }
      if (loginJson.selectedProfile() == null) {
        LOG.warn("No selected profile");
      }
      String clientTokenToSave =
          (loginJson.clientToken() != null && !loginJson.clientToken().isEmpty())
              ? loginJson.clientToken()
              : this.clientToken;

      String profileName =
          loginJson.selectedProfile() != null ? loginJson.selectedProfile().name() : username;

      String profileUuid =
          loginJson.selectedProfile() != null ? loginJson.selectedProfile().id() : "";

      AuthSession baseSession =
          new DefaultAuthSession(
              profileName,
              profileUuid,
              loginJson.accessToken(),
              loginJson.accessToken(),
              Instant.now().plusSeconds(60L * 60 * 24 * 7));

      YggdrasilAuthSession authSession =
          new YggdrasilAuthSession(
              baseSession,
              clientTokenToSave,
              loginJson.availableProfiles(),
              loginJson.selectedProfile());
      this.clientToken = clientTokenToSave;
      handle.update(new AuthState.Success(authSession));
      return handle;
    } else if (!(loginResponse == null)) {
      handle.update(
          new AuthState.Failed(
              AuthFailureReason.HTTP_ERROR,
              new AuthException(
                  "HTTP error: " + loginResponse.statusCode() + " " + loginResponse.body())));
      return handle;
    } else {
      handle.update(
          new AuthState.Failed(
              AuthFailureReason.NULLPOINTER, new AuthException("Response is null")));
      return handle;
    }
  }
}
