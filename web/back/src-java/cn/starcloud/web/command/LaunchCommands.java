package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Launch flow commands.
 *
 * <p>Core has no {@code launch/} package yet, so every step below is a contract: the frontend only
 * consumes {@code phase} plus progress events, and never learns how a process is spawned.
 */
public class LaunchCommands {

  /** TODO(starcloud): 校验版本完整性（缺文件先走 download）→ 拼 classpath 与 JVM 参数 → 起进程。 立即返回，避免窗口在解压资源包时假死。 */
  @KremaCommand("launch.start")
  public CompletableFuture<Void> start(LaunchStartQuery query) {
    return Pending.of("launch.start");
  }

  /** TODO(starcloud): 结束游戏进程并等待退出码；返回终态 {@link LaunchState}， 其中 {@code log} 只保留最后若干行尾部日志。 */
  @KremaCommand("launch.stop")
  public CompletableFuture<LaunchState> stop() {
    return Pending.of("launch.stop");
  }

  /** TODO(starcloud): 返回当前启动状态快照；{@code idle} 时 {@code log} 为空。 */
  @KremaCommand("launch.state")
  public CompletableFuture<LaunchState> state() {
    return Pending.of("launch.state");
  }

  /** Arguments of {@code launch.start}; {@code jvmArgs} is optional. */
  public record LaunchStartQuery(
      String versionId, String accountId, int memoryMb, String jvmArgs) {}

  /**
   * Launch state as the frontend sees it. {@code phase} is one of idle, preparing, launching,
   * running, exited, failed; {@code exitCode} is null until the game exits.
   */
  public record LaunchState(
      String phase, int percent, String stage, List<String> log, Integer exitCode) {}
}
