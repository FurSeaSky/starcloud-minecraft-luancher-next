package cn.starcloud.web.command;

import build.krema.core.KremaCommand;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Download queue commands.
 *
 * <p>Core owns the scheduler; this layer only maps its tasks to the frontend view and forwards
 * control. Progress is pushed through {@code downloads.progress} rather than polled.
 */
public class DownloadCommands {

  /** TODO(starcloud): 入队后立即返回任务 id。同一 versionId + kind 的重复请求必须复用既有任务， 否则用户连点两下会拿到两条并行队列。 */
  @KremaCommand("downloads.enqueue")
  public CompletableFuture<Tasks.TaskHandle> enqueue(DownloadEnqueueQuery query) {
    return Pending.of("downloads.enqueue");
  }

  /** TODO(starcloud): 返回全部任务快照，供页面首次进入时渲染。 */
  @KremaCommand("downloads.list")
  public CompletableFuture<List<DownloadTask>> list() {
    return Pending.of("downloads.list");
  }

  /** TODO(starcloud): 暂停任务，保留已完成的分片。 */
  @KremaCommand("downloads.pause")
  public CompletableFuture<Void> pause(TaskIdQuery query) {
    return Pending.of("downloads.pause");
  }

  /** TODO(starcloud): 从断点续传；后端已支持 Range 请求。 */
  @KremaCommand("downloads.resume")
  public CompletableFuture<Void> resume(TaskIdQuery query) {
    return Pending.of("downloads.resume");
  }

  /** TODO(starcloud): 取消必须真正中断调度，不能只把状态标记成 cancelled。 */
  @KremaCommand("downloads.cancel")
  public CompletableFuture<Void> cancel(TaskIdQuery query) {
    return Pending.of("downloads.cancel");
  }

  /** TODO(starcloud): 清理已结束的任务条目，不影响磁盘上的成品。 */
  @KremaCommand("downloads.clearFinished")
  public CompletableFuture<Void> clearFinished() {
    return Pending.of("downloads.clearFinished");
  }

  /** Arguments of {@code downloads.enqueue}. {@code kind} is version, resourcepack or modpack. */
  public record DownloadEnqueueQuery(String versionId, String kind) {}

  /** Arguments of the commands that act on one task. */
  public record TaskIdQuery(String taskId) {}

  /** One queue entry. {@code state} is one of queued, running, paused, failed, done, cancelled. */
  public record DownloadTask(String id, String label, String state, Tasks.TaskProgress progress) {}
}
