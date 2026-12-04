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

  /** TODO(starcloud): 在版本清单上叠加本地安装态（versions/&lt;id&gt;/json 是否存在）与进行中的安装 进度，一次返回合并视图，避免前端逐版本发问。 */
  @KremaCommand("versions.status")
  public CompletableFuture<List<VersionStatus>> listStatus(VersionListQuery query) {
    return Pending.of("versions.status");
  }

  /**
   * TODO(starcloud): 用 core 的 VersionJsonParser 解析 version.json，回传 libraries、assets 与启动参数
   * 摘要，供详情面板展示。
   */
  @KremaCommand("versions.detail")
  public CompletableFuture<VersionDetail> detail(VersionIdQuery query) {
    return Pending.of("versions.detail");
  }

  /** TODO(starcloud): 交给 download/ 补齐缺失文件，入队后立即返回任务 id，进度走 {@code downloads.progress} 事件。 */
  @KremaCommand("versions.install")
  public CompletableFuture<Tasks.TaskHandle> install(VersionIdQuery query) {
    return Pending.of("versions.install");
  }

  /** TODO(starcloud): 删除本地版本目录；该版本正在运行时必须拒绝并说明原因。 */
  @KremaCommand("versions.remove")
  public CompletableFuture<Void> remove(VersionIdQuery query) {
    return Pending.of("versions.remove");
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

  /** Arguments of the commands that only need a channel filter. */
  public record VersionListQuery(String channel) {}

  /** Arguments of the commands that act on one version. */
  public record VersionIdQuery(String versionId) {}

  /** One version as the frontend sees it. */
  public record VersionSummary(String id, String type, String releaseTime) {}

  /** Install state of one version. {@code progress} is absent unless an install is running. */
  public record VersionStatus(
      String id, String type, String releaseTime, String state, Tasks.TaskProgress progress) {}

  /** Parsed {@code version.json}, trimmed to what the detail panel shows. */
  public record VersionDetail(
      String id,
      String type,
      String releaseTime,
      String javaVersion,
      String loader,
      String assetIndex,
      String downloadUrl) {}
}
