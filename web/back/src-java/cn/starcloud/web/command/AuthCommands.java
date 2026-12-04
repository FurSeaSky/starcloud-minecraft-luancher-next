package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/** Account commands. Microsoft login follows the device-code flow of core's auth package. */
public class AuthCommands {

  /** TODO(starcloud): 从 core 的签名会话里列出已有账号；token 不越过 IPC 边界。 */
  @KremaCommand("auth.list")
  public CompletableFuture<List<AccountProfile>> list() {
    return Pending.of("auth.list");
  }

  /**
   * TODO(starcloud): 向 Microsoft 申请设备码，返回 userCode 与 verificationUri 供前端展示， 真正的轮询在 {@code
   * auth.awaitMicrosoft} 里进行。
   */
  @KremaCommand("auth.beginMicrosoft")
  public CompletableFuture<DeviceCode> beginMicrosoft() {
    return Pending.of("auth.beginMicrosoft");
  }

  /** TODO(starcloud): 轮询令牌端点直到用户完成授权或超时；结果同时通过 {@code auth.result} 事件广播，因为前端此刻可能已经切走页面。 */
  @KremaCommand("auth.awaitMicrosoft")
  public CompletableFuture<AccountProfile> awaitMicrosoft() {
    return Pending.of("auth.awaitMicrosoft");
  }

  /** TODO(starcloud): 离线账号只校验用户名（3-16 位 [A-Za-z0-9_]），UUID 由用户名派生， 与官方离线服务器的算法保持一致。 */
  @KremaCommand("auth.createOffline")
  public CompletableFuture<AccountProfile> createOffline(OfflineNameQuery query) {
    return Pending.of("auth.createOffline");
  }

  /** TODO(starcloud): 移除账号并清理其缓存的令牌文件。 */
  @KremaCommand("auth.remove")
  public CompletableFuture<Void> remove(AccountIdQuery query) {
    return Pending.of("auth.remove");
  }

  /** Arguments of {@code auth.createOffline}. */
  public record OfflineNameQuery(String name) {}

  /** Arguments of {@code auth.remove}. */
  public record AccountIdQuery(String accountId) {}

  /** Device-code handshake material the frontend shows before the user authorises. */
  public record DeviceCode(String userCode, String verificationUri, int expiresIn) {}

  /** One account as the frontend sees it. {@code auth} is {@code microsoft} or {@code offline}. */
  public record AccountProfile(String id, String name, String uuid, String auth, String skinUrl) {}
}
