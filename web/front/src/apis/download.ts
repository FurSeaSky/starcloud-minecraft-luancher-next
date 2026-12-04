import { invoke } from './invoke'
import { onEvent } from './events'
import type { DownloadRequest, DownloadTask, TaskState } from './types'

/**
 * 下载与安装（core 已有 download/ 包，命令层需要把 DownloadTask 映射成前端视图）。
 * 后端契约：web/back/.../command/DownloadCommands.java
 */
export const downloadApi = {
  /** TODO(starcloud): 入队后立刻返回任务 id；同一 versionId+kind 需做去重 */
  enqueue: (request: DownloadRequest) => invoke<{ taskId: string }>('downloads.enqueue', request),

  /** TODO(starcloud): 返回全部任务的快照，前端首次进入页面时用 */
  list: () => invoke<DownloadTask[]>('downloads.list'),

  pause: (taskId: string) => invoke<null>('downloads.pause', { taskId }),
  resume: (taskId: string) => invoke<null>('downloads.resume', { taskId }),

  /** TODO(starcloud): 取消要同时中断 core 的 DownloadSchedulerAsync，不能只标记状态 */
  cancel: (taskId: string) => invoke<null>('downloads.cancel', { taskId }),

  clearFinished: () => invoke<null>('downloads.clearFinished'),

  /** 事件：downloads.progress → { taskId, state, progress } */
  onProgress: (handler: (update: { taskId: string; state: TaskState; progress: DownloadTask['progress'] }) => void) =>
    onEvent('downloads.progress', handler),
}
