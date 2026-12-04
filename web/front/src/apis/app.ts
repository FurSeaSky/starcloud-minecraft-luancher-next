import { invoke } from './invoke'
import type { AppRuntimeInfo, LogEntry } from './types'

/**
 * 应用级命令。
 * 后端契约：web/back/src-java/cn/starcloud/web/command/AppCommands.java
 */
export const appApi = {
  runtime: () => invoke<AppRuntimeInfo>('app.runtime'),

  /**
   * TODO(starcloud): 后端补 app.quit —— 在窗口关闭前完成会话与配置落盘。
   * 在它落地之前退化为关闭主窗口：Krema 的主窗口 label 是 window-N，
   * 取 window:list 的第一项（首个创建窗口即主窗口），事件循环随之结束。
   */
  quit: async (): Promise<null> => {
    try {
      return await invoke<null>('app.quit')
    } catch {
      const { windows } = await invoke<{ windows: string[] }>('window:list')
      const main = windows[0]
      if (!main) throw new Error('没有可关闭的窗口')
      await invoke<null>('window:close', { label: main })
      return null
    }
  },

  minimize: () => invoke<null>('window:minimize'),
  maximize: () => invoke<null>('window:maximize'),

  // TODO(starcloud): 由 Core 的 LauncherCorePath 提供，前端只做展示
  openGameDir: () => invoke<null>('app.openGameDir'),

  // TODO(starcloud): 返回最近 n 条日志，level 过滤由后端完成，避免前端全量拉取
  recentLogs: (limit = 200) => invoke<LogEntry[]>('app.recentLogs', { limit }),
}
