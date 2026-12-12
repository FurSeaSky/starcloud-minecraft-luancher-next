package cn.starcloud.core.auth.auths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import cn.starcloud.core.auth.dto.AuthSession;
import cn.starcloud.core.auth.dto.YggdrasilAuthSession;
import cn.starcloud.core.auth.dto.YggdrasilTokenJson;
import cn.starcloud.core.auth.enums.AuthFailureReason;
import cn.starcloud.core.auth.exception.AuthException;
import cn.starcloud.core.auth.itfes.AuthState;

import java.io.Console;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;

import org.junit.jupiter.api.*;

/**
 * Drives the Yggdrasil login/refresh/logout requests against a stubbed client, so every branch is
 * reachable without a real skin server.
 */
class YggdrasilAuthTest {

  private static final String SERVER = "https://auth.example.com";

  static final class MockHttp {
    private final HttpClient client;
    private final List<HttpRequest> sent = new ArrayList<>();
    private final Deque<Step> fifo = new ArrayDeque<>();
    private final List<Step> rules = new ArrayList<>();

    record Step(Predicate<String> uriMatch, int status, String body, Throwable failure) {
      static Step of(String uriContains, int status, String body) {
        return new Step(uri -> uri.contains(uriContains), status, body, null);
      }

      static Step failing(String uriContains, Throwable failure) {
        return new Step(uri -> uri.contains(uriContains), 0, null, failure);
      }
    }

    @SuppressWarnings("unchecked")
    MockHttp() {
      client = mock(HttpClient.class);
      try {
        when(client.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
            .thenAnswer(
                inv -> {
                  HttpRequest req = inv.getArgument(0);
                  sent.add(req);
                  Step step = pick(req.uri().toString());
                  if (step == null) {
                    throw new IllegalStateException("No matching response rule for: " + req.uri());
                  }
                  if (step.failure() != null) {
                    throw step.failure();
                  }
                  HttpResponse<String> resp = mock(HttpResponse.class);
                  when(resp.statusCode()).thenReturn(step.status());
                  when(resp.body()).thenReturn(step.body());
                  when(resp.request()).thenReturn(req);
                  when(resp.uri()).thenReturn(req.uri());
                  return resp;
                });
      } catch (Exception e) {
        throw new AssertionError(e);
      }
    }

    private Step pick(String uri) {
      if (!fifo.isEmpty()) {
        Step head = fifo.peek();
        if (head != null && head.uriMatch().test(uri)) {
          return fifo.poll();
        }
      }
      return rules.stream().filter(r -> r.uriMatch().test(uri)).findFirst().orElse(null);
    }

    MockHttp on(String uriContains, int status, String body) {
      rules.add(Step.of(uriContains, status, body));
      return this;
    }

    MockHttp fifo(String uriContains, int status, String body) {
      fifo.add(Step.of(uriContains, status, body));
      return this;
    }

    MockHttp failOn(String uriContains, Throwable failure) {
      rules.add(Step.failing(uriContains, failure));
      return this;
    }

    HttpClient client() {
      return client;
    }

    List<HttpRequest> sent() {
      return sent;
    }

    HttpRequest findByUri(String uriContains) {
      return sent.stream()
          .filter(r -> r.uri().toString().contains(uriContains))
          .findFirst()
          .orElseThrow(() -> new AssertionError("No request was sent for: " + uriContains));
    }

    HttpRequest lastByUri(String uriContains) {
      return sent.stream()
          .filter(r -> r.uri().toString().contains(uriContains))
          .reduce((first, second) -> second)
          .orElseThrow(() -> new AssertionError("No request was sent for: " + uriContains));
    }
  }

  static final class Json {
    static String token(String accessToken, String clientToken, String profileId, String name) {
      String client = clientToken == null ? "" : ",\"clientToken\":\"" + clientToken + "\"";
      String profile =
          profileId == null
              ? ""
              : ",\"selectedProfile\":{\"id\":\"" + profileId + "\",\"name\":\"" + name + "\"}}";
      return "{\"accessToken\":\""
          + accessToken
          + "\""
          + client
          + ",\"availableProfiles\":[{\"id\":\""
          + (profileId == null ? "p1" : profileId)
          + "\",\"name\":\""
          + (name == null ? "Steve" : name)
          + "\"}]"
          + profile;
    }

    static String tokenNoProfiles(String accessToken, String clientToken) {
      return "{\"accessToken\":\""
          + accessToken
          + "\",\"clientToken\":\""
          + clientToken
          + "\",\"availableProfiles\":[]}";
    }
  }

  private MockHttp http;
  private YggdrasilAuth auth;

  @BeforeEach
  void setUp() {
    http = new MockHttp();
    auth = new YggdrasilAuth();
    auth.setHttpClientForTest(http.client());
    auth.setRequestServer(SERVER);
    auth.setUsername("Steve");
    auth.setPassword("hunter2");
  }

  @AfterEach
  void tearDown() {
    // The interrupt paths restore the flag on the calling thread; clear it or later tests inherit
    // it.
    Thread.interrupted();
  }

  private static void assertFailed(AuthState s, AuthFailureReason reason) {
    assertInstanceOf(AuthState.Failed.class, s, "expected Failed but was: " + s);
    assertEquals(reason, ((AuthState.Failed) s).reason());
  }

  private static YggdrasilAuthSession sessionOf(AuthState s) {
    assertInstanceOf(AuthState.Success.class, s, "expected Success but was: " + s);
    return assertInstanceOf(YggdrasilAuthSession.class, ((AuthState.Success) s).session());
  }

  /** Reads the body of a request the implementation built, which is what the wire would carry. */
  private static String bodyOf(HttpRequest req) {
    HttpRequest.BodyPublisher publisher =
        req.bodyPublisher().orElseThrow(() -> new AssertionError("request has no body"));
    StringBuilder sb = new StringBuilder();
    CompletableFuture<Void> done = new CompletableFuture<>();
    publisher.subscribe(
        new Flow.Subscriber<>() {
          @Override
          public void onSubscribe(Flow.Subscription subscription) {
            subscription.request(Long.MAX_VALUE);
          }

          @Override
          public void onNext(ByteBuffer item) {
            byte[] bytes = new byte[item.remaining()];
            item.get(bytes);
            sb.append(new String(bytes, StandardCharsets.UTF_8));
          }

          @Override
          public void onError(Throwable throwable) {
            done.completeExceptionally(throwable);
          }

          @Override
          public void onComplete() {
            done.complete(null);
          }
        });
    try {
      done.get(2, TimeUnit.SECONDS);
    } catch (Exception e) {
      throw new AssertionError("could not read the request body", e);
    }
    return sb.toString();
  }

  @Test
  @DisplayName("blank request server -> REQUEST_SERVER_EMPTY, zero HTTP requests")
  void emptyServerFailsFast() {
    auth.setRequestServer("");
    assertFailed(auth.login().state(), AuthFailureReason.REQUEST_SERVER_EMPTY);
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("blank username -> USERNAME_EMPTY, zero HTTP requests")
  void emptyUsernameFailsFast() {
    auth.setUsername("");
    assertFailed(auth.login().state(), AuthFailureReason.USERNAME_EMPTY);
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("blank password -> PASSWORD_EMPTY, zero HTTP requests")
  void emptyPasswordFailsFast() {
    auth.setPassword("");
    assertFailed(auth.login().state(), AuthFailureReason.PASSWORD_EMPTY);
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("blank client token is tolerated: the request omits it and the flow still runs")
  void emptyClientTokenIsTolerated() {
    http.on("authenticate", 200, Json.token("at-1", "ct-1", "uuid-1", "Steve"));

    AuthState s = auth.login().state();
    YggdrasilAuthSession session = sessionOf(s);

    assertEquals("at-1", session.accessToken());
    assertFalse(bodyOf(http.findByUri("authenticate")).contains("clientToken"));
  }

  @Test
  @DisplayName("authenticate request carries credentials on the configured server")
  void loginRequestShape() {
    http.on("authenticate", 200, Json.token("at-1", "ct-1", "uuid-1", "Steve"));
    auth.login();

    HttpRequest req = http.findByUri("authenticate");
    assertEquals(SERVER + "/authserver/authenticate", req.uri().toString());
    assertEquals("POST", req.method());
    String body = bodyOf(req);
    assertTrue(body.contains("\"username\":\"Steve\""), body);
    assertTrue(body.contains("\"password\":\"hunter2\""), body);
  }

  @Test
  @DisplayName("IOException while authenticating -> IO_ERROR with the cause attached")
  void loginIoError() {
    http.failOn("authenticate", new IOException("connection reset"));

    AuthState.Failed failed = assertInstanceOf(AuthState.Failed.class, auth.login().state());
    assertEquals(AuthFailureReason.IO_ERROR, failed.reason());
    assertInstanceOf(IOException.class, failed.cause());
  }

  @Test
  @DisplayName("InterruptedException while authenticating -> cancelled handle")
  void loginInterrupted() {
    http.failOn("authenticate", new InterruptedException("cancelled"));

    AuthState.Failed failed = assertInstanceOf(AuthState.Failed.class, auth.login().state());
    assertEquals(AuthFailureReason.CANCELLED, failed.reason());
  }

  @Test
  @DisplayName("non-200 authenticate -> HTTP_ERROR")
  void loginHttpError() {
    http.on("authenticate", 403, "{\"error\":\"ForbiddenOperationException\"}");

    assertFailed(auth.login().state(), AuthFailureReason.HTTP_ERROR);
  }

  @Test
  @DisplayName("body that is JSON null -> JSON_PARSE")
  void loginJsonNull() {
    http.on("authenticate", 200, "null");

    assertFailed(auth.login().state(), AuthFailureReason.JSON_PARSE);
  }

  @Test
  @DisplayName("malformed JSON -> JSON_PARSE, not an exception escaping login()")
  void loginMalformedJson() {
    http.on("authenticate", 200, "not-json{");

    assertFailed(auth.login().state(), AuthFailureReason.JSON_PARSE);
  }

  @Test
  @DisplayName("empty availableProfiles -> JSON_PARSE")
  void loginNoProfiles() {
    http.on("authenticate", 200, Json.tokenNoProfiles("at-1", "ct-1"));

    assertFailed(auth.login().state(), AuthFailureReason.JSON_PARSE);
  }

  @Test
  @DisplayName("selectedProfile missing -> success with the username fallback and an empty uuid")
  void loginWithoutSelectedProfile() {
    http.on(
        "authenticate",
        200,
        "{\"accessToken\":\"at-1\",\"clientToken\":\"ct-1\","
            + "\"availableProfiles\":[{\"id\":\"uuid-1\",\"name\":\"Alex\"}]}");

    YggdrasilAuthSession session = sessionOf(auth.login().state());

    assertEquals("Steve", session.username());
    assertEquals("", session.uuid());
    assertEquals(1, session.availableProfiles().size());
    assertNull(session.selectedProfile());
  }

  @Test
  @DisplayName("full login -> Success with a YggdrasilAuthSession carrying the profiles")
  void loginSuccess() {
    http.on("authenticate", 200, Json.token("at-1", "ct-1", "uuid-1", "Alex"));

    YggdrasilAuthSession session = sessionOf(auth.login().state());

    assertEquals("Alex", session.username());
    assertEquals("uuid-1", session.uuid());
    assertEquals("at-1", session.accessToken());
    assertEquals("ct-1", session.clientToken());
    assertEquals(1, session.availableProfiles().size());
    assertEquals("uuid-1", session.selectedProfile().id());
    assertNotNull(session.expitesAt());
    assertTrue(session.expitesAt().isAfter(Instant.now()));

    AuthSession base = session.session();
    assertInstanceOf(cn.starcloud.core.auth.dto.DefaultAuthSession.class, base);
  }

  @Test
  @DisplayName("the client token from a successful login is reused by the next request")
  void loginRememberedClientToken() {
    http.on("authenticate", 200, Json.token("at-1", "ct-from-server", "uuid-1", "Alex"));
    auth.login();

    http.on("refresh", 200, Json.token("at-2", null, "uuid-1", "Alex"));
    auth.refresh("at-1");

    assertTrue(bodyOf(http.findByUri("refresh")).contains("\"clientToken\":\"ct-from-server\""));
  }

  @Test
  @DisplayName("refresh without a request server -> AuthException")
  void refreshWithoutServer() {
    auth.setRequestServer("");
    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("at"));
    assertTrue(ex.getMessage().contains("Request server"), ex.getMessage());
  }

  @Test
  @DisplayName("refresh without an access token -> AuthException")
  void refreshWithoutToken() {
    auth.setClientToken("ct");
    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh(""));
    assertTrue(ex.getMessage().contains("Access token"), ex.getMessage());
  }

  @Test
  @DisplayName("refresh without a client token -> AuthException")
  void refreshWithoutClientToken() {
    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("at"));
    assertTrue(ex.getMessage().contains("Client token"), ex.getMessage());
  }

  @Test
  @DisplayName("successful refresh -> new session and the rotated client token is kept")
  void refreshSuccess() {
    auth.setClientToken("ct-old");
    http.on("refresh", 200, Json.token("at-2", "ct-new", "uuid-1", "Alex"));

    AuthSession session = auth.refresh("at-1");

    YggdrasilAuthSession ygg = assertInstanceOf(YggdrasilAuthSession.class, session);
    assertEquals("at-2", ygg.accessToken());
    assertEquals("ct-new", ygg.clientToken());
    assertEquals("Alex", ygg.username());
    assertEquals("uuid-1", ygg.uuid());
    assertTrue(bodyOf(http.findByUri("refresh")).contains("\"accessToken\":\"at-1\""));
    assertTrue(
        Duration.between(Instant.now(), ygg.expitesAt()).toDays() >= 6,
        "expitesAt should be about a week out: " + ygg.expitesAt());

    // The rotated token must pair the next call, otherwise the server rejects the old pairing.
    http.on("refresh", 200, Json.token("at-3", null, "uuid-1", "Alex"));
    auth.refresh("at-2");
    assertTrue(bodyOf(http.lastByUri("refresh")).contains("\"clientToken\":\"ct-new\""));
  }

  @Test
  @DisplayName("refresh response without a client token keeps the previous pairing")
  void refreshKeepsClientToken() {
    auth.setClientToken("ct-old");
    http.on("refresh", 200, Json.token("at-2", null, "uuid-1", "Alex"));

    YggdrasilAuthSession session =
        assertInstanceOf(YggdrasilAuthSession.class, auth.refresh("at-1"));

    assertEquals("ct-old", session.clientToken());
    assertTrue(bodyOf(http.findByUri("refresh")).contains("\"clientToken\":\"ct-old\""));
  }

  @Test
  @DisplayName("refresh response without an accessToken -> AuthException")
  void refreshMissingAccessToken() {
    auth.setClientToken("ct");
    http.on("refresh", 200, "{\"clientToken\":\"ct\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("at"));
    assertTrue(ex.getMessage().contains("missing accessToken"), ex.getMessage());
  }

  @Test
  @DisplayName("malformed refresh body -> AuthException")
  void refreshMalformedBody() {
    auth.setClientToken("ct");
    http.on("refresh", 200, "not-json{");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("at"));
    assertTrue(ex.getMessage().contains("parse"), ex.getMessage());
  }

  @Test
  @DisplayName("non-200 refresh -> AuthException naming the status")
  void refreshHttpError() {
    auth.setClientToken("ct");
    http.on("refresh", 403, "{\"error\":\"ForbiddenOperationException\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("at"));
    assertTrue(ex.getMessage().contains("403"), ex.getMessage());
  }

  @Test
  @DisplayName("IOException during refresh -> AuthException with the cause attached")
  void refreshIoError() {
    auth.setClientToken("ct");
    http.failOn("refresh", new IOException("connection reset"));

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("at"));
    assertTrue(ex.getMessage().contains("IO error"), ex.getMessage());
    assertInstanceOf(IOException.class, ex.getCause());
  }

  @Test
  @DisplayName("logout without a request server / token / client token -> AuthException")
  void logoutValidation() {
    auth.setRequestServer("");
    assertTrue(
        assertThrows(AuthException.class, () -> auth.logout("at"))
            .getMessage()
            .contains("Request server"));

    auth.setRequestServer(SERVER);
    assertTrue(
        assertThrows(AuthException.class, () -> auth.logout(""))
            .getMessage()
            .contains("Access token"));

    assertTrue(
        assertThrows(AuthException.class, () -> auth.logout("at"))
            .getMessage()
            .contains("Client token"));
  }

  @Test
  @DisplayName("logout 200 -> invalidate request sent and the local client token cleared")
  void logoutSuccess() {
    auth.setClientToken("ct");
    http.on("invalidate", 200, "");

    auth.logout("at-1");

    HttpRequest req = http.findByUri("invalidate");
    assertEquals(SERVER + "/authserver/invalidate", req.uri().toString());
    assertTrue(bodyOf(req).contains("\"accessToken\":\"at-1\""));
    assertTrue(bodyOf(req).contains("\"clientToken\":\"ct\""));

    // A cleared pairing must make the next logout fail its precondition instead of reusing it.
    AuthException ex = assertThrows(AuthException.class, () -> auth.logout("at-1"));
    assertTrue(ex.getMessage().contains("Client token"), ex.getMessage());
  }

  @Test
  @DisplayName("logout accepts 204 No Content, the status a real server returns")
  void logoutNoContent() {
    auth.setClientToken("ct");
    http.on("invalidate", 204, "");

    auth.logout("at-1");

    assertEquals(1, http.sent().size());
  }

  @Test
  @DisplayName("non-200 logout -> AuthException, client token not cleared")
  void logoutHttpError() {
    auth.setClientToken("ct");
    http.fifo("invalidate", 403, "{\"error\":\"ForbiddenOperationException\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.logout("at-1"));
    assertTrue(ex.getMessage().contains("403"), ex.getMessage());

    // The pairing survives a failed revocation, so a retry can still succeed.
    http.fifo("invalidate", 204, "");
    auth.logout("at-1");
    assertEquals(
        2, http.sent().stream().filter(r -> r.uri().toString().contains("invalidate")).count());
  }

  @Test
  @DisplayName("IOException during logout -> AuthException with the cause attached")
  void logoutIoError() {
    auth.setClientToken("ct");
    http.failOn("invalidate", new IOException("connection reset"));

    AuthException ex = assertThrows(AuthException.class, () -> auth.logout("at-1"));
    assertTrue(ex.getMessage().contains("IO error"), ex.getMessage());
    assertInstanceOf(IOException.class, ex.getCause());
  }

  @Test
  @DisplayName("YggdrasilAuthSession delegates to its base session and tolerates a null one")
  void sessionDelegation() {
    YggdrasilAuthSession empty = new YggdrasilAuthSession(null, "ct", List.of(), null);
    assertEquals("", empty.username());
    assertEquals("", empty.uuid());
    assertEquals("", empty.accessToken());
    assertEquals("", empty.refreshToken());
    assertNull(empty.expitesAt());

    YggdrasilTokenJson.AvailableProfile profile =
        new YggdrasilTokenJson.AvailableProfile("uuid", "Alex");
    YggdrasilAuthSession full =
        new YggdrasilAuthSession(
            new cn.starcloud.core.auth.dto.DefaultAuthSession(
                "Alex", "uuid", "at", "at", Instant.MAX),
            "ct",
            List.of(profile),
            profile);
    assertEquals("Alex", full.username());
    assertEquals(Instant.MAX, full.expitesAt());
  }

  @Test
  @Tag("hitl")
  @Disabled("HitL test disabled")
  @DisplayName("HITL: real Yggdrasil login, refresh and logout (enter credentials manually)")
  void hitlRealLogin() throws Exception {
    String server = System.getProperty("hitl.yggdrasilServer");
    if (server == null || server.isBlank()) {
      server =
          prompt("Enter the Yggdrasil server URL (e.g. https://auth.example.com/api/yggdrasil): ");
    }
    String username = System.getProperty("hitl.username");
    if (username == null || username.isBlank()) {
      username = prompt("Enter the Yggdrasil username: ");
    }
    String password = System.getProperty("hitl.password");
    if (password == null || password.isBlank()) {
      password = prompt("Enter the Yggdrasil password: ");
    }
    runHitl(server.trim(), username.trim(), password, 120);
  }

  public static void main(String[] args) throws Exception {
    String server = prompt("Enter the Yggdrasil server URL: ");
    String username = prompt("Enter the Yggdrasil username: ");
    String password = prompt("Enter the Yggdrasil password: ");
    runHitl(server.trim(), username.trim(), password, 120);
    System.exit(0);
  }

  static void runHitl(String server, String username, String password, long timeoutSec)
      throws Exception {
    YggdrasilAuth auth = new YggdrasilAuth();
    auth.setRequestServer(server);
    auth.setUsername(username);
    auth.setPassword(password);

    System.out.println("========== HITL real Yggdrasil ==========");
    System.out.println("server   = " + server);
    System.out.println("username = " + username);
    System.out.println("-----------------------------------------");

    long t0 = System.currentTimeMillis();
    AuthState state = auth.login().state();
    printState(state, System.currentTimeMillis() - t0);

    if (!(state instanceof AuthState.Success success)) {
      System.out.println("login did not succeed, stopping before refresh/logout");
      return;
    }

    long t1 = System.currentTimeMillis();
    AuthSession refreshed = auth.refresh(success.session().accessToken());
    YggdrasilAuthSession ygg = assertInstanceOf(YggdrasilAuthSession.class, refreshed);
    System.out.println("[+" + (System.currentTimeMillis() - t1) + "ms] refresh ok");
    System.out.println("  username     = " + refreshed.username());
    System.out.println("  uuid         = " + refreshed.uuid());
    System.out.println("  accessToken  = " + mask(refreshed.accessToken()));
    System.out.println("  clientToken  = " + mask(ygg.clientToken()));

    long t2 = System.currentTimeMillis();
    auth.logout(refreshed.accessToken());
    System.out.println("[+" + (System.currentTimeMillis() - t2) + "ms] logout ok");
    System.out.println("total elapsed: " + (System.currentTimeMillis() - t0) + "ms");
  }

  private static void printState(AuthState s, long elapsedMs) {
    String prefix = "[" + elapsedMs + "ms] ";
    if (s instanceof AuthState.Success ok) {
      YggdrasilAuthSession session = (YggdrasilAuthSession) ok.session();
      System.out.println(prefix + "✅ Success");
      System.out.println("  session      = " + session.username() + " (" + session.uuid() + ")");
      System.out.println("  accessToken  = " + mask(session.accessToken()));
      System.out.println("  clientToken  = " + mask(session.clientToken()));
      System.out.println("  profiles     = " + session.availableProfiles().size());
    } else if (s instanceof AuthState.Failed f) {
      System.out.println(prefix + "❌ Failed reason=" + f.reason());
      if (f.cause() != null) {
        f.cause().printStackTrace(System.out);
      }
    } else {
      System.out.println(prefix + "state: " + s);
    }
  }

  private static String mask(String token) {
    if (token == null) return null;
    if (token.length() <= 12) return "***";
    return token.substring(0, 6) + "..." + token.substring(token.length() - 4);
  }

  private static String prompt(String msg) {
    Console console = System.console();
    if (console == null) {
      throw new IllegalStateException(
          "No console attached. Run the HITL main() in a real terminal, "
              + "or pass the values via -Dhitl.* system properties.");
    }
    String line = console.readLine(msg);
    return line == null ? "" : line;
  }
}
