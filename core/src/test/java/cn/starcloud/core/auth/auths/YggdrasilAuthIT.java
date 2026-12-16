package cn.starcloud.core.auth.auths;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import cn.starcloud.core.auth.dto.AuthSession;
import cn.starcloud.core.auth.dto.YggdrasilAuthSession;
import cn.starcloud.core.auth.itfes.AuthState;
import java.io.Console;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * 集成测试：真实访问 Yggdrasil 验证服务器（HITL，需人工输入账号密码）。
 *
 * <p>默认不执行：failsafe 默认排除 hitl 组，且用例带 {@code @Disabled}；启用方式见 CONTRIBUTING。
 */
class YggdrasilAuthIT {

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
