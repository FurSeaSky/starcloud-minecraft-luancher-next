import { invoke } from './invoke'
import type { VersionChannel, VersionDetail, VersionStatus, VersionSummary } from './types'

/**
 * 版本与账号之外的「游戏内容」查询。
 * 后端契约：web/back/.../command/VersionCommands.java（已存在 versions.list，其余为新增）
 */
export const versionApi = {
  list: (channel?: VersionChannel) =>
    invoke<VersionSummary[]>('versions.list', channel ? { channel } : {}),

  /** TODO(starcloud): 返回带安装态与进度的合并视图；单次聚合，避免前端 N 次调用 */
  status: (channel?: VersionChannel) =>
    invoke<VersionStatus[]>('versions.status', channel ? { channel } : {}),

  /** TODO(starcloud): 解析 version.json 后的完整清单（libraries/assets/arguments） */
  detail: (versionId: string) => invoke<VersionDetail>('versions.detail', { versionId }),

  /** TODO(starcloud): 安装/修复，立即返回任务 id，进度走 downloads.progress 事件 */
  install: (versionId: string) => invoke<{ taskId: string }>('versions.install', { versionId }),

  /** TODO(starcloud): 删除本地版本目录，正在运行时后端需拒绝 */
  remove: (versionId: string) => invoke<null>('versions.remove', { versionId }),
}
