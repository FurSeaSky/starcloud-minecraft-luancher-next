package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Multiplayer commands: LAN discovery via multicast, online rooms via the relay service.
 *
 * <p>Nothing in core covers this yet; the shapes below are the contract the UI is built against.
 */
public class MultiplayerCommands {

  /** TODO(starcloud): 扫描局域网（或向中继服务查询）并返回已发现的房间；必须有超时上限， 否则关掉网络时界面会一直转圈。 */
  @KremaCommand("multiplayer.discover")
  public CompletableFuture<List<MultiplayerRoom>> discover(ScopeQuery query) {
    return Pending.of("multiplayer.discover");
  }

  /** TODO(starcloud): 加入房间前比对版本与模组列表，不一致时失败并回传具体差异， 而不是让用户进服后被踢。 */
  @KremaCommand("multiplayer.join")
  public CompletableFuture<Void> join(JoinQuery query) {
    return Pending.of("multiplayer.join");
  }

  /** TODO(starcloud): 离开房间并释放连接。 */
  @KremaCommand("multiplayer.leave")
  public CompletableFuture<Void> leave(RoomIdQuery query) {
    return Pending.of("multiplayer.leave");
  }

  /** TODO(starcloud): 开服后返回真实端口与房间信息，供面板展示与复制。 */
  @KremaCommand("multiplayer.host")
  public CompletableFuture<MultiplayerRoom> host(HostQuery query) {
    return Pending.of("multiplayer.host");
  }

  /** Arguments of {@code multiplayer.discover}. {@code scope} is lan or online. */
  public record ScopeQuery(String scope) {}

  /** Arguments of {@code multiplayer.join}. {@code password} is optional. */
  public record JoinQuery(String roomId, String password) {}

  /** Arguments of {@code multiplayer.leave}. */
  public record RoomIdQuery(String roomId) {}

  /** Arguments of {@code multiplayer.host}. */
  public record HostQuery(String versionId, int maxPlayers, String password) {}

  /** One room as the frontend sees it. {@code ping} is milliseconds, 0 meaning not measured. */
  public record MultiplayerRoom(
      String id,
      String name,
      String host,
      int players,
      int maxPlayers,
      String versionId,
      int ping,
      String scope) {}
}
