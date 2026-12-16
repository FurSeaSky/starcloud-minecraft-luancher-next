package cn.starcloud.core.auth.auths;

import cn.starcloud.core.auth.dto.AuthSession;
import cn.starcloud.core.auth.exception.AuthException;
import cn.starcloud.core.auth.itfes.AuthHandle;
import cn.starcloud.core.auth.itfes.AuthState;
import java.io.Console;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * 集成测试：真实访问 Microsoft 设备码登录端点（HITL，需人工在浏览器授权）。
 *
 * <p>默认不执行：failsafe 默认排除 hitl 组，且用例带 {@code @Disabled}；启用方式见 CONTRIBUTING。
 */
class MicrosoftAuthIT {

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
