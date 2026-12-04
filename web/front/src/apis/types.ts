/**
 * 前后端共用契约类型。
 * 每条 interface 都对应 web/back 里一个 record；改这里必须同步 Java 侧，
 * 否则运行期字段悄悄对不上，比编译错误更难查。
 */

/** 版本渠道，取值与 Minecraft 官方版本清单一致 */
export type VersionChannel = 'release' | 'snapshot' | 'old_beta' | 'old_alpha'

export interface VersionSummary {
  id: string
  /** 后端透传原始字符串：新增渠道时前端不应直接崩 */
  type: string
  releaseTime: string
}

export type InstallState = 'absent' | 'installing' | 'ready' | 'broken'

export interface TaskProgress {
  current: number
  total: number
  /** 0 - 100，后端算好，前端不再二次折算 */
  percent: number
  stage: string
}

export interface VersionStatus extends VersionSummary {
  state: InstallState
  progress?: TaskProgress
}

export interface VersionDetail extends VersionSummary {
  javaVersion?: string
  loader?: string
  assetIndex?: string
  downloadUrl?: string
}

export type AuthKind = 'microsoft' | 'offline'

export interface AccountProfile {
  id: string
  name: string
  uuid: string
  auth: AuthKind
  skinUrl?: string
}

export type LaunchPhase = 'idle' | 'preparing' | 'launching' | 'running' | 'exited' | 'failed'

export interface LaunchRequest {
  versionId: string
  accountId: string
  memoryMb: number
  jvmArgs?: string
}

export interface LaunchState {
  phase: LaunchPhase
  percent: number
  stage: string
  /** 后端按行推送的原始日志，前端只做渲染 */
  log: string[]
  exitCode?: number
}

export type TaskState = 'queued' | 'running' | 'paused' | 'failed' | 'done' | 'cancelled'

export type DownloadKind = 'version' | 'resourcepack' | 'modpack'

export interface DownloadRequest {
  versionId: string
  kind: DownloadKind
}

export interface DownloadTask {
  id: string
  label: string
  state: TaskState
  progress: TaskProgress
}

export type RoomScope = 'lan' | 'online'

export interface MultiplayerRoom {
  id: string
  name: string
  host: string
  players: number
  maxPlayers: number
  versionId: string
  /** 毫秒；0 表示尚未探测 */
  ping: number
  scope: RoomScope
}

export interface LauncherSettings {
  gameDir: string
  language: 'zh-CN' | 'en-US'
  maxConcurrentDownloads: number
  downloadMirror: 'official' | 'bmclapi'
  memoryMb: number
  jvmArgs: string
  closeToTray: boolean
}

export interface AppRuntimeInfo {
  version: string
  title: string
  platform: string
  arch: string
  javaVersion: string
}

export interface LogEntry {
  level: 'info' | 'warn' | 'error'
  time: string
  message: string
}
