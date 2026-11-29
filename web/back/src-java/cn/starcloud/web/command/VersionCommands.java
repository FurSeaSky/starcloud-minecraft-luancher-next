package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import cn.starcloud.core.game.version.Version;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;
import cn.starcloud.web.AppInfo;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Version-related commands exposed to the frontend. */
public class VersionCommands {

  private static final Logger log = LoggerFactory.getLogger(VersionCommands.class);

  private final Version version = new Version();
  private final ExecutorService worker =
      Executors.newThreadPerTaskExecutor(Thread.ofVirtual().name("version-", 0).factory());

  /**
   * Returns the published versions, optionally filtered to one release channel.
   *
   * <p>Runs off the UI thread: the first call performs an HTTP request for the manifest.
   *
   * @param query channel filter, {@code null} or an absent channel means every version
   * @return the matching versions in manifest order
   */
  @KremaCommand("versions.list")
  public CompletableFuture<List<VersionSummary>> listVersions(VersionListQuery query) {
    String channel = query == null ? null : query.channel();
    return CompletableFuture.supplyAsync(() -> load(channel), worker)
        .whenComplete(
            (entries, error) ->
                log.info("versions.list channel={} -> {}", channel, describe(entries, error)));
  }

  /** Returns the shell's own version string; kept synchronous to prove both call shapes work. */
  @KremaCommand("app.version")
  public String appVersion() {
    log.info("app.version -> {}", AppInfo.VERSION);
    return AppInfo.VERSION;
  }

  private static String describe(List<VersionSummary> entries, Throwable error) {
    return error != null ? "failed: " + error : entries.size() + " entries";
  }

  private List<VersionSummary> load(String channel) {
    List<VersionManifestEntry> entries =
        channel == null || channel.isBlank()
            ? version.getVersionList()
            : version.getVersionsByType(channel);
    return entries.stream()
        .map(e -> new VersionSummary(e.id(), e.type(), e.releaseTime()))
        .toList();
  }

  /** Arguments of {@code versions.list}. */
  public record VersionListQuery(String channel) {}

  /** One version as the frontend sees it. */
  public record VersionSummary(String id, String type, String releaseTime) {}
}
