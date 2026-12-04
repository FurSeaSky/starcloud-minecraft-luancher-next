package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import build.krema.core.platform.Platform;
import cn.starcloud.web.AppInfo;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/** Application-level commands: runtime facts, exit, directories, log tail. */
public class AppCommands {

  /** Cheap environment facts for the About page; everything here is synchronous on purpose. */
  @KremaCommand("app.runtime")
  public AppRuntimeInfo runtime() {
    return new AppRuntimeInfo(
        AppInfo.VERSION,
        AppInfo.TITLE,
        Platform.current().name().toLowerCase(),
        System.getProperty("os.arch", "unknown"),
        System.getProperty("java.version", "unknown"));
  }

  /**
   * TODO(starcloud): 关闭窗口前完成会话与配置落盘，再结束事件循环。
   *
   * <p>在落地前前端会退化为内建的 {@code window:close}（见 web/front/src/apis/app.ts），所以这里
   * 保持失败而不是假装成功，避免退出流程悄悄跳过了落盘。
   */
  @KremaCommand("app.quit")
  public CompletableFuture<Void> quit() {
    return Pending.of("app.quit");
  }

  /** TODO(starcloud): 用平台的资源管理器打开 LauncherCore 当前游戏目录。 */
  @KremaCommand("app.openGameDir")
  public CompletableFuture<Void> openGameDir() {
    return Pending.of("app.openGameDir");
  }

  /** TODO(starcloud): 返回最近 {@code limit} 条日志（新的在前），级别过滤在后端完成， 前端不做全量拉取。 */
  @KremaCommand("app.recentLogs")
  public CompletableFuture<List<LogEntry>> recentLogs(LogQuery query) {
    return Pending.of("app.recentLogs");
  }

  /** Arguments of {@code app.recentLogs}. */
  public record LogQuery(int limit) {}

  /** One line of the launcher log. {@code time} is ISO-8601 local time. */
  public record LogEntry(String level, String time, String message) {}

  /** Environment facts shown on the About page. */
  public record AppRuntimeInfo(
      String version, String title, String platform, String arch, String javaVersion) {}
}
