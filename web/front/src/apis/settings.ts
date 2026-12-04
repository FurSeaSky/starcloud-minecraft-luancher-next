import { invoke } from './invoke'
import type { LauncherSettings } from './types'

/**
 * 设置持久化。后端落 JSON 配置文件，前端不做本地缓存以免双写。
 * 后端契约：web/back/.../command/SettingsCommands.java
 */
export const settingsApi = {
  read: () => invoke<LauncherSettings>('settings.read'),

  /** TODO(starcloud): 部分字段（gameDir/memoryMb）改动需要重启生效，返回值带上需重启的字段名 */
  write: (settings: LauncherSettings) =>
    invoke<{ restartRequired: Array<keyof LauncherSettings> }>('settings.write', settings),

  /** TODO(starcloud): 校验 Java 可用性，返回路径与版本，供设置页展示 */
  detectJava: () => invoke<{ path: string; major: number } | null>('settings.detectJava'),
}
