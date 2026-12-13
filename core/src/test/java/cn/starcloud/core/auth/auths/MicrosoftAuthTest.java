package cn.starcloud.core.auth.auths;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import cn.starcloud.core.auth.dto.AuthSession;
import cn.starcloud.core.auth.dto.TokenSuccessJson;
import cn.starcloud.core.auth.enums.AuthFailureReason;
import cn.starcloud.core.auth.exception.AbortFlow;
import cn.starcloud.core.auth.exception.AuthException;
import cn.starcloud.core.auth.itfes.AuthHandle;
import cn.starcloud.core.auth.itfes.AuthState;

import java.io.Console;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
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
 * Drives the whole device code chain against a stubbed client, so every failure branch is reachable
 * without a Microsoft account or network access.
 */
class MicrosoftAuthTest {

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

    /**
     * Only consumes the FIFO head when it matches the URI; otherwise the device code request would
     * swallow the stub queued for the first token poll.
     */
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
          .orElseThrow(
              () -> new AssertionError("No matching request was sent for: " + uriContains));
    }

    HttpRequest lastByUri(String uriContains) {
      return sent.stream()
          .filter(r -> r.uri().toString().contains(uriContains))
          .reduce((first, second) -> second)
          .orElseThrow(
              () -> new AssertionError("No matching request was sent for: " + uriContains));
    }
  }

  static final class Json {
    static String deviceCode(String dc, String uc, int interval, int expiresIn) {
      return "{\"device_code\":\""
          + dc
          + "\",\"user_code\":\""
          + uc
          + "\","
          + "\"verification_uri\":\"https://microsoft.com/link\","
          + "\"expires_in\":"
          + expiresIn
          + ",\"interval\":"
          + interval
          + ","
          + "\"message\":\"To sign in, use a web browser to open the page...\"}";
    }

    static String tokenSuccess(String at, String rt, int expiresIn) {
      return "{\"access_token\":\""
          + at
          + "\",\"refresh_token\":\""
          + rt
          + "\","
          + "\"expires_in\":"
          + expiresIn
          + ",\"token_type\":\"Bearer\"}";
    }

    static String xbl(String token, String uhs) {
      return "{\"Token\":\""
          + token
          + "\",\"DisplayClaims\":{\"xui\":[{\"uhs\":\""
          + uhs
          + "\"}]}}";
    }

    static String xsts(String token) {
      return "{\"Token\":\"" + token + "\"}";
    }

    static String mcToken(String at, int expiresIn) {
      return "{\"access_token\":\"" + at + "\",\"expires_in\":" + expiresIn + "}";
    }

    static String profile(String id, String name) {
      return "{\"id\":\"" + id + "\",\"name\":\"" + name + "\"}";
    }

    static String error(String code) {
      return "{\"error\":\"" + code + "\"}";
    }
  }

  static AuthState awaitTerminal(AuthHandle handle, long timeoutSec) throws InterruptedException {
    long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(timeoutSec);
    while (System.nanoTime() < deadline) {
      AuthState s = handle.state();
      if (s instanceof AuthState.Success || s instanceof AuthState.Failed) return s;
      Thread.sleep(20);
    }
    throw new AssertionError("Timed out waiting for a terminal state, current: " + handle.state());
  }

  private MockHttp http;

  @BeforeEach
  void setUp() {
    http = new MockHttp();
    MicrosoftAuth.setHttpClientForTest(http.client());
  }

  @AfterEach
  void tearDown() {
    MicrosoftAuth.setHttpClientForTest(null);
  }

  private MicrosoftAuth newAuth(String cid, boolean legacy) {
    MicrosoftAuth a = new MicrosoftAuth();
    a.setClientID(cid);
    a.setLegacy(legacy);
    return a;
  }

  /** Registers the same stub for both endpoint families. */
  private void stubDeviceCode(int status, String body) {
    http.on("oauth20_connect", status, body);
    http.on("devicecode", status, body);
  }

  private static void assertFailed(AuthState s, AuthFailureReason reason) {
    assertInstanceOf(AuthState.Failed.class, s, "expected Failed but was: " + s);
    assertEquals(reason, ((AuthState.Failed) s).reason());
  }

  private void stubRefreshChain(String msAt, String msRt, String mcAt, String uuid, String name) {
    http.on("oauth20_token", 200, Json.tokenSuccess(msAt, msRt, 3600));
    http.on("oauth2/v2.0/token", 200, Json.tokenSuccess(msAt, msRt, 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken(mcAt, 86400));
    http.on("minecraft/profile", 200, Json.profile(uuid, name));
  }

  /** Reads the body the implementation built, which is what the wire would carry. */
  static String bodyOf(HttpRequest req) {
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

  private void stubFullSuccessChain(
      String at,
      String rt,
      String xblToken,
      String uhs,
      String xstsToken,
      String mcAt,
      String uuid,
      String name) {
    stubDeviceCode(200, Json.deviceCode("dc", "USER-CODE", 1, 900));
    http.fifo("token", 200, Json.tokenSuccess(at, rt, 3600));
    http.on("user/authenticate", 200, Json.xbl(xblToken, uhs));
    http.on("xsts/authorize", 200, Json.xsts(xstsToken));
    http.on("login_with_xbox", 200, Json.mcToken(mcAt, 86400));
    http.on("minecraft/profile", 200, Json.profile(uuid, name));
  }

  @Test
  @DisplayName("blank clientId -> INVALID_CLIENT_ID, zero HTTP requests")
  void emptyClientIdFailsFast() throws Exception {
    MicrosoftAuth auth = newAuth("", true);
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CLIENT_ID);
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("null clientId -> INVALID_CLIENT_ID")
  void nullClientIdFailsFast() throws Exception {
    MicrosoftAuth auth = new MicrosoftAuth();
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CLIENT_ID);
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("refresh without a clientId -> AuthException, zero HTTP requests")
  void refreshWithoutClientId() {
    MicrosoftAuth auth = new MicrosoftAuth();
    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt"));
    assertEquals("clientId is null", ex.getMessage());
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("refresh without a refresh token -> AuthException, zero HTTP requests")
  void refreshWithoutToken() {
    MicrosoftAuth auth = newAuth("cid", true);
    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh(""));
    assertEquals("refreshToken is null", ex.getMessage());
    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("refresh runs the full chain and returns the new session")
  void refreshSuccess() {
    MicrosoftAuth auth = newAuth("cid", true);
    stubRefreshChain("ms-at-2", "rt-new", "mc-at-2", "uuid-1", "Alex");

    AuthSession session = auth.refresh("rt-old");

    assertEquals("Alex", session.username());
    assertEquals("uuid-1", session.uuid());
    assertEquals("mc-at-2", session.accessToken());
    assertEquals("rt-new", session.refreshToken());
    assertTrue(session.expitesAt().isAfter(Instant.now()));

    HttpRequest tokenReq = http.findByUri("oauth20_token");
    String body = bodyOf(tokenReq);
    assertTrue(body.contains("grant_type=refresh_token"), body);
    assertTrue(body.contains("refresh_token=rt-old"), body);
    assertTrue(body.contains("client_id=cid"), body);
  }

  @Test
  @DisplayName("modern refresh posts to the microsoftonline token endpoint with offline_access")
  void refreshModernEndpoints() {
    MicrosoftAuth auth = newAuth("cid", false);
    stubRefreshChain("ms-at-2", "rt-new", "mc-at-2", "uuid-1", "Alex");

    auth.refresh("rt-old");

    HttpRequest tokenReq = http.findByUri("oauth2/v2.0/token");
    assertEquals(MicrosoftAuth.MODERN_TOKEN_URL, tokenReq.uri().toString());
    String body = bodyOf(tokenReq);
    assertTrue(body.contains("offline_access"), body);
  }

  @Test
  @DisplayName("a refresh response without a new refresh token keeps the one passed in")
  void refreshKeepsRefreshToken() {
    MicrosoftAuth auth = newAuth("cid", false);
    http.on("oauth2/v2.0/token", 200, "{\"access_token\":\"ms-at-2\",\"expires_in\":3600}");
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken("mc-at-2", 86400));
    http.on("minecraft/profile", 200, Json.profile("uuid-1", "Alex"));

    assertEquals("rt-old", auth.refresh("rt-old").refreshToken());
  }

  @Test
  @DisplayName("token endpoint non-200 during refresh -> AuthException naming the status")
  void refreshTokenEndpointError() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 400, Json.error("invalid_grant"));

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("400"), ex.getMessage());
    assertTrue(ex.getMessage().contains("invalid_grant"), ex.getMessage());
  }

  @Test
  @DisplayName("refresh response without access_token -> AuthException")
  void refreshMissingAccessToken() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 200, "{\"refresh_token\":\"rt-new\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("missing access_token"), ex.getMessage());
  }

  @Test
  @DisplayName("malformed refresh body -> AuthException, not a JsonSyntaxException")
  void refreshMalformedBody() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 200, "not-json{");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("json parse failed"), ex.getMessage());
  }

  @Test
  @DisplayName("IOException during refresh -> AuthException with the cause attached")
  void refreshIoError() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.failOn("oauth20_token", new IOException("connection reset"));

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("IO error"), ex.getMessage());
    assertInstanceOf(IOException.class, ex.getCause());
  }

  @Test
  @DisplayName("refresh stops when XBL returns no uhs")
  void refreshXblMissingUhs() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 200, Json.tokenSuccess("ms-at-2", "rt-new", 3600));
    http.on("user/authenticate", 200, "{\"Token\":\"xbl\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("XBL"), ex.getMessage());
    assertTrue(
        http.sent().stream().noneMatch(r -> r.uri().toString().contains("xsts")),
        "refresh must stop before XSTS when XBL has no uhs");
  }

  @Test
  @DisplayName("refresh stops when XSTS rejects the token")
  void refreshXstsError() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 200, Json.tokenSuccess("ms-at-2", "rt-new", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 401, "{\"error\":\"XSTS error\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("XSTS"), ex.getMessage());
  }

  @Test
  @DisplayName("refresh stops when Minecraft login returns no token")
  void refreshMinecraftLoginError() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 200, Json.tokenSuccess("ms-at-2", "rt-new", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, "{}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("Minecraft"), ex.getMessage());
  }

  @Test
  @DisplayName("refresh stops when the profile is incomplete")
  void refreshProfileError() {
    MicrosoftAuth auth = newAuth("cid", true);
    http.on("oauth20_token", 200, Json.tokenSuccess("ms-at-2", "rt-new", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken("mc-at-2", 86400));
    http.on("minecraft/profile", 200, "{\"id\":\"uuid-1\"}");

    AuthException ex = assertThrows(AuthException.class, () -> auth.refresh("rt-old"));
    assertTrue(ex.getMessage().contains("profile"), ex.getMessage());
  }

  @Test
  @DisplayName("logout without a cached refresh token sends no request and does not throw")
  void logoutWithoutCachedToken() {
    MicrosoftAuth auth = newAuth("cid", false);

    assertDoesNotThrow(() -> auth.logout("mc-at"));

    assertTrue(http.sent().isEmpty());
  }

  @Test
  @DisplayName("logout revokes the refresh token cached by a modern login")
  void logoutRevokesCachedToken() throws Exception {
    MicrosoftAuth auth = newAuth("cid", false);
    stubFullSuccessChain("ms-at", "ms-rt", "xbl", "uhs", "xsts", "mc-at", "uuid-1", "Alex");
    awaitTerminal(auth.login(), 30);

    http.on("/revoke", 200, "");
    auth.logout("mc-at");

    HttpRequest revoke = http.findByUri("/revoke");
    assertEquals(MicrosoftAuth.MODERN_REVOKE_URL, revoke.uri().toString());
    assertEquals("POST", revoke.method());
    String body = bodyOf(revoke);
    assertTrue(body.contains("token=ms-rt"), body);
    assertTrue(body.contains("client_id=cid"), body);
    assertTrue(body.contains("token_type_hint=refresh_token"), body);
  }

  @Test
  @DisplayName("logout percent-encodes the values it sends to the revocation endpoint")
  void logoutEncodesRevokeBody() throws Exception {
    MicrosoftAuth auth = newAuth("cid", false);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "rt with space&amp", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken("mc-at", 86400));
    http.on("minecraft/profile", 200, Json.profile("uuid-1", "Alex"));
    awaitTerminal(auth.login(), 30);

    http.on("/revoke", 200, "");
    auth.logout("mc-at");

    String body = bodyOf(http.findByUri("/revoke"));
    assertTrue(body.contains("token=rt+with+space%26amp"), body);
  }

  @Test
  @DisplayName("logout skips revocation on the legacy endpoint, which has no such API")
  void logoutLegacySkipsRevoke() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubFullSuccessChain("ms-at", "ms-rt", "xbl", "uhs", "xsts", "mc-at", "uuid-1", "Alex");
    awaitTerminal(auth.login(), 30);
    int before = http.sent().size();

    auth.logout("mc-at");

    assertEquals(before, http.sent().size(), "legacy logout must not call any endpoint");
  }

  @Test
  @DisplayName("a failing revocation is swallowed so the local cleanup still happens")
  void logoutRemoteFailureStillClears() throws Exception {
    MicrosoftAuth auth = newAuth("cid", false);
    stubFullSuccessChain("ms-at", "ms-rt", "xbl", "uhs", "xsts", "mc-at", "uuid-1", "Alex");
    awaitTerminal(auth.login(), 30);
    http.failOn("/revoke", new IOException("connection reset"));

    assertDoesNotThrow(() -> auth.logout("mc-at"));
    assertNull(auth.clientId);
    assertTrue(auth.isLegacy);
    // A cleared instance has no client id, so logging in again fails fast instead of silently
    // reusing the revoked configuration.
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CLIENT_ID);
  }

  @Test
  @DisplayName("logout clears clientId, isLegacy and the cached token")
  void logoutClearsConfiguration() throws Exception {
    MicrosoftAuth auth = newAuth("cid", false);
    stubFullSuccessChain("ms-at", "ms-rt", "xbl", "uhs", "xsts", "mc-at", "uuid-1", "Alex");
    awaitTerminal(auth.login(), 30);

    http.on("/revoke", 200, "");
    auth.logout("mc-at");

    assertNull(auth.clientId);
    assertTrue(auth.isLegacy);

    // With the cached token gone, a second logout has nothing to revoke.
    int before = http.sent().size();
    auth.logout("mc-at");
    assertEquals(before, http.sent().size());
  }

  @Test
  @DisplayName("encode percent-encodes form values")
  void encodeDirect() {
    assertEquals("a+b", MicrosoftAuth.encode("a b"));
    assertEquals("a%26b%3Dc", MicrosoftAuth.encode("a&b=c"));
    assertEquals("", MicrosoftAuth.encode(""));
  }

  @Test
  @DisplayName("device code non-200 -> INVALID_CLIENT_ID")
  void deviceCodeNon200() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(400, Json.error("invalid_client"));
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CLIENT_ID);
  }

  @Test
  @DisplayName("device code malformed JSON -> INVALID_CREDENTIALS")
  void deviceCodeBadJson() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, "not-json{");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("device code fields missing -> INVALID_CREDENTIALS")
  void deviceCodeMissingFields() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, "{\"device_code\":\"dc\"}");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("device code succeeds -> first request hits the device code endpoint")
  void deviceCodeEmitsWaiting() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubFullSuccessChain("ms-at", "ms-rt", "xbl", "uhs", "xsts", "mc-at", "uuid", "Alex");
    awaitTerminal(auth.login(), 30);
    assertEquals(MicrosoftAuth.LEGACY_DEVICE_CODE_URL, http.sent().get(0).uri().toString());
  }

  @Test
  @DisplayName("authorization_pending twice, then success")
  void pendingThenSuccess() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 400, Json.error("authorization_pending"));
    http.fifo("token", 400, Json.error("authorization_pending"));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "ms-rt", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken("mc-at", 86400));
    http.on("minecraft/profile", 200, Json.profile("uuid", "Steve"));
    assertInstanceOf(AuthState.Success.class, awaitTerminal(auth.login(), 30));
  }

  @Test
  @DisplayName("slow_down adds 5s to the interval, flow still succeeds (>= 7s)")
  void slowDownThenSuccess() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 400, Json.error("slow_down"));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "ms-rt", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken("mc-at", 86400));
    http.on("minecraft/profile", 200, Json.profile("uuid", "Steve"));

    long t0 = System.nanoTime();
    AuthState s = awaitTerminal(auth.login(), 30);
    long ms = (System.nanoTime() - t0) / 1_000_000;
    assertInstanceOf(AuthState.Success.class, s);
    assertTrue(ms >= 7000, "after slow_down the flow needs >= 7000ms but took " + ms + "ms");
  }

  @Test
  @DisplayName("expired_token → DEVICE_CODE_EXPIRED")
  void expiredToken() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 400, Json.error("expired_token"));
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.DEVICE_CODE_EXPIRED);
  }

  @Test
  @DisplayName("authorization_declined → CANCELLED")
  void declined() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 400, Json.error("authorization_declined"));
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.CANCELLED);
  }

  @Test
  @DisplayName("poll succeeds but access_token is missing -> INVALID_CREDENTIALS")
  void tokenMissingAccessToken() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 200, "{\"refresh_token\":\"rt\"}");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("XBL response without uhs -> INVALID_CREDENTIALS")
  void xblMissingUhs() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "ms-rt", 3600));
    http.on("user/authenticate", 200, "{\"Token\":\"xbl\"}");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("XSTS non-200 -> INVALID_CREDENTIALS")
  void xstsNon200() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "ms-rt", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 401, "{\"error\":\"XSTS error\"}");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("MC login without access_token -> INVALID_CREDENTIALS")
  void mcLoginMissingToken() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "ms-rt", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, "{}");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("profile without name -> INVALID_CREDENTIALS")
  void profileMissingName() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubDeviceCode(200, Json.deviceCode("dc", "uc", 1, 900));
    http.fifo("token", 200, Json.tokenSuccess("ms-at", "ms-rt", 3600));
    http.on("user/authenticate", 200, Json.xbl("xbl", "uhs"));
    http.on("xsts/authorize", 200, Json.xsts("xsts"));
    http.on("login_with_xbox", 200, Json.mcToken("mc-at", 86400));
    http.on("minecraft/profile", 200, "{\"id\":\"uuid\"}");
    assertFailed(awaitTerminal(auth.login(), 30), AuthFailureReason.INVALID_CREDENTIALS);
  }

  @Test
  @DisplayName("full flow -> Success with the expected session fields")
  void fullSuccessSession() throws Exception {
    MicrosoftAuth auth = newAuth("cid", true);
    stubFullSuccessChain(
        "ms-at", "ms-refresh", "xbl-tok", "UHS-1", "xsts-tok", "mc-access", "uuid-abc", "Notch");

    AuthState s = awaitTerminal(auth.login(), 30);
    assertInstanceOf(AuthState.Success.class, s, "actual: " + s);
    AuthSession session = ((AuthState.Success) s).session();
    assertEquals("Notch", session.username());
    assertEquals("uuid-abc", session.uuid());
    assertEquals("mc-access", session.accessToken());
    assertEquals("ms-refresh", session.refreshToken());
    assertNotNull(session.expitesAt());
    assertTrue(session.expitesAt().isAfter(java.time.Instant.now()));

    List<String> uris = http.sent().stream().map(r -> r.uri().toString()).toList();
    assertTrue(uris.get(0).contains("devicecode") || uris.get(0).contains("oauth20_connect"));
    assertTrue(uris.get(uris.size() - 1).contains("minecraft/profile"));
  }

  @Test
  @DisplayName("modern mode uses the modern endpoints")
  void modernModeUsesModernUrls() throws Exception {
    MicrosoftAuth auth = newAuth("cid", false);
    stubFullSuccessChain("a", "r", "x", "u", "y", "m", "id", "n");
    awaitTerminal(auth.login(), 30);
    assertTrue(http.sent().get(0).uri().toString().contains("microsoftonline.com"));
  }

  @Test
  @DisplayName("parseError parses correctly and returns null on invalid input")
  void parseErrorDirect() {
    assertEquals(
        "authorization_pending", MicrosoftAuth.parseError(Json.error("authorization_pending")));
    assertNull(MicrosoftAuth.parseError("not-json"));
    assertNull(MicrosoftAuth.parseError("{}"));
  }

  @Test
  @DisplayName("parseTokenSuccess succeeds; a missing access_token throws AbortFlow")
  void parseTokenSuccessDirect() {
    MicrosoftAuth auth = newAuth("cid", true);
    DefaultAuthHandle h = new DefaultAuthHandle();
    TokenSuccessJson ok = auth.parseTokenSuccess(h, Json.tokenSuccess("a", "r", 3600));
    assertEquals("a", ok.accessToken());
    assertEquals("r", ok.refreshToken());

    DefaultAuthHandle h2 = new DefaultAuthHandle();
    assertThrows(AbortFlow.class, () -> auth.parseTokenSuccess(h2, "{\"refresh_token\":\"r\"}"));
    assertInstanceOf(AuthState.Failed.class, h2.state());
  }

  @Test
  @Tag("hitl")
  @Disabled
  @DisplayName("HITL: real device code login (authorize manually in a browser)")
  void hitlRealLogin() throws Exception {
    String clientId = resolveClientId();
    boolean legacy = resolveLegacy();
    runHitl(clientId, legacy, 300);
  }

  @Test
  @Tag("hitl")
  @Disabled
  @DisplayName("HITL: real login, then refresh, then logout (confirm each step by hand)")
  void hitlRefreshAndLogout() throws Exception {
    String clientId = resolveClientId();
    boolean legacy = resolveLegacy();
    runHitlRefreshLogout(clientId, legacy, 300);
  }

  static String resolveClientId() {
    String clientId = System.getProperty("hitl.clientId");
    if (clientId == null || clientId.isBlank()) {
      clientId = prompt("Enter the Microsoft OAuth clientId: ");
    }
    return clientId.trim();
  }

  static boolean resolveLegacy() {
    return !"false".equalsIgnoreCase(System.getProperty("hitl.legacy", "true"));
  }

  public static void main(String[] args) throws Exception {
    String clientId = prompt("Enter the Microsoft OAuth clientId: ");
    String mode = prompt("Which mode? (1=legacy, 2=modern, default 1): ");
    boolean legacy = !"2".equals(mode.trim());
    String flow = prompt("Which flow? (1=login only, 2=login+refresh+logout, default 1): ");
    if ("2".equals(flow.trim())) {
      runHitlRefreshLogout(clientId.trim(), legacy, 300);
    } else {
      runHitl(clientId.trim(), legacy, 300);
    }
    System.exit(0);
  }
  static void runHitl(String clientId, boolean legacy, long timeoutSec) throws Exception {
    MicrosoftAuth.setHttpClientForTest(null);
    MicrosoftAuth auth = new MicrosoftAuth();
    auth.setClientID(clientId);
    auth.setLegacy(legacy);

    System.out.println("========== HITL real login ==========");
    System.out.println("clientId = " + clientId);
    System.out.println("mode     = " + (legacy ? "legacy" : "modern"));
    System.out.println("timeout  = " + timeoutSec + "s");
    System.out.println("-----------------------------------");

    long t0 = System.currentTimeMillis();
    AuthState last = awaitHitlState(auth.login(), t0, timeoutSec);
    System.out.println("===================================");
    if (last instanceof AuthState.Success ok) {
      System.out.println("login succeeded");
      printSession(ok.session());
    } else if (last instanceof AuthState.Failed f) {
      printFailure("login", f);
    } else {
      return;
    }
    System.out.println("total elapsed: " + (System.currentTimeMillis() - t0) + "ms");

    if (!(last instanceof AuthState.Success ok)) {
      return;
    }
    String refreshToken = ok.session().refreshToken();
    if (refreshToken == null || refreshToken.isEmpty()) {
      System.out.println("no refresh token in the session, refresh and logout cannot be exercised");
      return;
    }

    long t1 = System.currentTimeMillis();
    AuthSession refreshed;
    try {
      refreshed = auth.refresh(refreshToken);
    } catch (AuthException e) {
      System.out.println("[+" + (System.currentTimeMillis() - t1) + "ms] refresh failed");
      System.out.println("  message = " + e.getMessage());
      e.printStackTrace(System.out);
      return; 
    }
    System.out.println("[+" + (System.currentTimeMillis() - t1) + "ms] refresh succeeded");
    printSession(refreshed);
    System.out.println("  token rotated = " + !refreshToken.equals(refreshed.refreshToken()));

    long t2 = System.currentTimeMillis();
    auth.logout(refreshed.accessToken());
    System.out.println("[+" + (System.currentTimeMillis() - t2) + "ms] logout returned");
    System.out.println("  clientId cleared = " + (auth.clientId == null));

    // The cleared configuration must refuse the next refresh locally, without a network round trip.
    try {
      auth.refresh(refreshed.refreshToken());
      System.out.println("!! refresh after logout unexpectedly succeeded");
    } catch (AuthException e) {
      System.out.println("  refresh after logout rejected locally: " + e.getMessage());
    }
    System.out.println("total elapsed: " + (System.currentTimeMillis() - t0) + "ms");
  }
  /**
   * Walks login → refresh → logout on a real account. Each step prints its own timing so a slow or
   * failing refresh can be told apart from a slow login.
   */
  static void runHitlRefreshLogout(String clientId, boolean legacy, long timeoutSec)
      throws Exception {
    MicrosoftAuth.setHttpClientForTest(null);
    MicrosoftAuth auth = new MicrosoftAuth();
    auth.setClientID(clientId);
    auth.setLegacy(legacy);

    System.out.println("========== HITL refresh and logout ==========");
    System.out.println("clientId = " + clientId);
    System.out.println("mode     = " + (legacy ? "legacy" : "modern"));
    System.out.println("---------------------------------------------");

    long t0 = System.currentTimeMillis();
    AuthState loginState = awaitHitlState(auth.login(), t0, timeoutSec);
    if (!(loginState instanceof AuthState.Success ok)) {
      if (loginState instanceof AuthState.Failed f) printFailure("login", f);
      System.out.println("login did not succeed, refresh and logout cannot be exercised");
      return;
    }
    System.out.println("login succeeded");
    printSession(ok.session());

    String refreshToken = ok.session().refreshToken();
    if (refreshToken == null || refreshToken.isEmpty()) {
      System.out.println("no refresh token in the session, refresh cannot be exercised");
      return;
    }

    long t1 = System.currentTimeMillis();
    AuthSession refreshed;
    try {
      refreshed = auth.refresh(refreshToken);
    } catch (AuthException e) {
      System.out.println("[+" + (System.currentTimeMillis() - t1) + "ms] refresh failed");
      System.out.println("  message = " + e.getMessage());
      e.printStackTrace(System.out);
      return;
    }
    System.out.println("[+" + (System.currentTimeMillis() - t1) + "ms] refresh succeeded");
    printSession(refreshed);
    System.out.println("  token rotated = " + !refreshToken.equals(refreshed.refreshToken()));

    long t2 = System.currentTimeMillis();
    auth.logout(refreshed.accessToken());
    System.out.println("[+" + (System.currentTimeMillis() - t2) + "ms] logout returned");
    System.out.println("  clientId cleared = " + (auth.clientId == null));

    // The cleared configuration must refuse the next refresh locally, without a network round trip.
    try {
      auth.refresh(refreshed.refreshToken());
      System.out.println("!! refresh after logout unexpectedly succeeded");
    } catch (AuthException e) {
      System.out.println("  refresh after logout rejected locally: " + e.getMessage());
    }
    System.out.println("total elapsed: " + (System.currentTimeMillis() - t0) + "ms");
  }

  /**
   * Polls the handle until it reaches a terminal state, printing every transition.
   *
   * @return the terminal state, or {@code null} when the timeout expired first
   */
  static AuthState awaitHitlState(AuthHandle handle, long t0, long timeoutSec)
      throws InterruptedException {
    long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(timeoutSec);
    AuthState prev = null;
    AuthState last = null;
    while (System.nanoTime() < deadline) {
      AuthState cur = handle.state();
      if (cur != prev) {
        printState(cur, System.currentTimeMillis() - t0);
        prev = cur;
        last = cur;
      }
      if (cur instanceof AuthState.Success || cur instanceof AuthState.Failed) {
        return cur;
      }
      Thread.sleep(200);
    }
    System.out.println("!! timed out, current state: " + handle.state());
    handle.cancel();
    return last instanceof AuthState.Success || last instanceof AuthState.Failed ? last : null;
  }

  private static void printSession(AuthSession s) {
    System.out.println("  username     = " + s.username());
    System.out.println("  uuid         = " + s.uuid());
    System.out.println("  expitesAt    = " + s.expitesAt());
    System.out.println("  accessToken  = " + mask(s.accessToken()));
    System.out.println("  refreshToken = " + mask(s.refreshToken()));
  }

  private static void printFailure(String step, AuthState.Failed f) {
    System.out.println(step + " failed");
    System.out.println("  reason  = " + f.reason());
    System.out.println("  message = " + (f.error() == null ? null : f.error()));
    if (f.cause() != null) {
      f.cause().printStackTrace(System.out);
    }
  }

  private static void printState(AuthState s, long elapsedMs) {
    String prefix = "[" + elapsedMs + "ms] ";
    if (s == null) {
      System.out.println(prefix + "state: null");
    } else if (s instanceof AuthState.WaitingForUser w) {
      System.out.println(prefix + "⏳ WaitingForUser");
      System.out.println("  message         = " + w.instruction());
      System.out.println("  verificationUri = " + w.url());
      System.out.println("  userCode        = " + w.code());
      System.out.println("  >>> open the URI above in a browser and enter the userCode <<<");
    } else if (s instanceof AuthState.Success ok) {
      System.out.println(prefix + "✅ Success");
      System.out.println(
          "  session = " + ok.session().username() + " (" + ok.session().uuid() + ")");
    } else if (s instanceof AuthState.Failed f) {
      System.out.println(prefix + "❌ Failed reason=" + f.reason());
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
