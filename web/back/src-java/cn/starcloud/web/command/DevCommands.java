package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import build.krema.core.api.path.AppPaths;
import build.krema.core.api.shell.Shell;
import build.krema.core.ipc.IpcHandler.IpcRequest;
import build.krema.core.main.KremaContext;
import cn.starcloud.core.launcherCore.LauncherCore;
import cn.starcloud.web.AppInfo;
import com.fasterxml.jackson.databind.JsonNode;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Diagnostics for the password-gated developer panel.
 *
 * <p>The read-only probes are real: they only forward to Krema's registry and path helpers.
 * Anything that touches user data stays pending.
 */
public class DevCommands {

  /** Same derivation Krema uses, so the panel opens the directories the app actually writes to. */
  private static final String APP_IDENTIFIER =
      AppInfo.TITLE.toLowerCase().replaceAll("[^a-z0-9]", "");

  /** Returns every registered command name, sorted so the panel list is stable between calls. */
  @KremaCommand("dev.commands")
  public List<String> commands() {
    return KremaContext.current().getCommandRegistry().getCommandNames().stream().sorted().toList();
  }

  /**
   * Runs one command once and reports its wall-clock cost.
   *
   * <p>Developer-only: arguments are passed through raw, bypassing the named-field mapping the IPC
   * bridge normally performs, so this sees exactly what the caller sent.
   */
  @KremaCommand("dev.probe")
  public CompletableFuture<ProbeResult> probe(ProbeQuery query) {
    return CompletableFuture.supplyAsync(
        () -> {
          long start = System.nanoTime();
          JsonNode args = query.args() == null ? null : query.args();
          try {
            Object result =
                KremaContext.current()
                    .getCommandRegistry()
                    .invoke(new IpcRequest(query.command(), args == null ? emptyArgs() : args));
            return new ProbeResult(result, elapsedMs(start));
          } catch (Exception e) {
            throw new IllegalStateException("probe failed: " + e.getMessage(), e);
          }
        });
  }

  /** Opens one of the launcher's own directories and reports the resolved path. */
  @KremaCommand("dev.revealPath")
  public CompletableFuture<RevealedPath> revealPath(PathKindQuery query) {
    Path path = resolvePath(query == null ? null : query.kind());
    String target = path.toString();
    return CompletableFuture.supplyAsync(
        () -> {
          new Shell().showItemInFolder(target);
          return new RevealedPath(target);
        });
  }

  /** TODO(starcloud): 递归清空缓存目录并返回释放的字节数；正在下载的文件必须跳过。 */
  @KremaCommand("dev.clearCache")
  public CompletableFuture<ClearResult> clearCache() {
    return Pending.of("dev.clearCache");
  }

  private static JsonNode emptyArgs() {
    return build.krema.core.util.Json.mapper().createObjectNode();
  }

  private static Path resolvePath(String kind) {
    if (kind == null) {
      throw new IllegalArgumentException("kind is required");
    }
    AppPaths paths = new AppPaths(AppInfo.TITLE, APP_IDENTIFIER);
    return switch (kind) {
      case "data" -> paths.getAppDataDir();
      case "logs" -> paths.getAppLogDir();
      case "cache" -> paths.getAppCacheDir();
      case "game" -> LauncherCore.getInstance().getCurrentMinecraftGameDir();
      default -> throw new IllegalArgumentException("unknown path kind: " + kind);
    };
  }

  private static long elapsedMs(long startNanos) {
    return (System.nanoTime() - startNanos) / 1_000_000L;
  }

  /** Arguments of {@code dev.probe}; {@code args} is forwarded verbatim. */
  public record ProbeQuery(String command, JsonNode args) {}

  /** Arguments of {@code dev.revealPath}. {@code kind} is data, logs, cache or game. */
  public record PathKindQuery(String kind) {}

  /** Raw command output plus its cost. */
  public record ProbeResult(Object result, long elapsedMs) {}

  /** Directory that was opened. */
  public record RevealedPath(String path) {}

  /** Result of {@code dev.clearCache}. */
  public record ClearResult(long freedBytes) {}
}
