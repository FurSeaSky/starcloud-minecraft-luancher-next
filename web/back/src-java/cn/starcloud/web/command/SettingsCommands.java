package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Persistent launcher settings.
 *
 * <p>Settings live in one JSON file under the app config directory; the frontend never caches a
 * copy, otherwise a second writer (CLI, another window) would be silently overwritten.
 */
public class SettingsCommands {

  /** TODO(starcloud): 读配置文件并补上缺省值；文件不存在时返回默认设置而不是失败， 首次启动必须能直接进设置页。 */
  @KremaCommand("settings.read")
  public CompletableFuture<LauncherSettings> read() {
    return Pending.of("settings.read");
  }

  /**
   * TODO(starcloud): 校验并落盘（gameDir 走 LauncherCore 的可读写检查，downloadMirror 转成
   * LauncherCore.setMirror）。返回真正需要重启才生效的字段名。
   */
  @KremaCommand("settings.write")
  public CompletableFuture<WriteResult> write(LauncherSettings settings) {
    return Pending.of("settings.write");
  }

  /** TODO(starcloud): 探测本机可用的 Java，返回路径与主版本号；找不到时返回 null 而不是抛错， 因为启动器可以后续自行下载运行时。 */
  @KremaCommand("settings.detectJava")
  public CompletableFuture<JavaRuntime> detectJava() {
    return Pending.of("settings.detectJava");
  }

  /** Result of {@code settings.write}: the field names that only take effect after a restart. */
  public record WriteResult(List<String> restartRequired) {}

  /** A detected JVM installation. */
  public record JavaRuntime(String path, int major) {}

  /**
   * Settings as the frontend sees them. {@code language} is zh-CN or en-US; {@code downloadMirror}
   * is official or bmclapi.
   */
  public record LauncherSettings(
      String gameDir,
      String language,
      int maxConcurrentDownloads,
      String downloadMirror,
      int memoryMb,
      String jvmArgs,
      boolean closeToTray) {}
}
