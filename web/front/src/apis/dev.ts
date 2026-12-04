import { invoke } from './invoke'

/**
 * 开发者选项专用：只读诊断信息 + 危险操作。
 * 这些命令在 release 构建里也应保留，但前端入口受密码保护。
 * 后端契约：web/back/.../command/DevCommands.java
 */
export const devApi = {
  /** 已接通：后端读 CommandRegistry 的命令名，排序后返回 */
  commands: () => invoke<string[]>('dev.commands'),

  /** 已接通：原样执行一次命令并回传耗时 */
  probe: (command: string, args?: Record<string, unknown>) =>
    invoke<{ result: unknown; elapsedMs: number }>('dev.probe', args ? { command, args } : { command }),

  /** 已接通：打开数据/日志/缓存/游戏目录，返回解析后的实际路径 */
  revealPath: (kind: 'data' | 'logs' | 'cache' | 'game') =>
    invoke<{ path: string }>('dev.revealPath', { kind }),

  /** TODO(starcloud): 清空缓存目录，需返回释放的字节数 */
  clearCache: () => invoke<{ freedBytes: number }>('dev.clearCache'),
}
