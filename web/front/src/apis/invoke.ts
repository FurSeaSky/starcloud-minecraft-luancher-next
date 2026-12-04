/**
 * IPC 通用封装：所有 apis 模块只经由这里进 bridge。
 * 三类失败在这里归一，页面拿到的永远是 ApiError，不必各自判断壳在不在。
 */
import type { KremaApi } from '@/krema'

export class ApiError extends Error {
  readonly command: string
  readonly cause?: unknown

  constructor(message: string, command: string, cause?: unknown) {
    super(message)
    this.name = 'ApiError'
    this.command = command
    this.cause = cause
  }
}

export function hasShell(): boolean {
  return typeof window !== 'undefined' && !!window.krema
}

function shell(): KremaApi {
  if (!hasShell()) {
    throw new ApiError('桌面壳未就绪：请在 Krema 窗口中打开', 'bridge')
  }
  return window.krema
}

/** args 收窄成 object：契约类型是具名 interface，天然没有索引签名 */
export async function invoke<T>(command: string, args: object = {}): Promise<T> {
  try {
    return await shell().invoke<T>(command, args as Record<string, unknown>)
  } catch (error) {
    throw new ApiError(apiErrorText(error), command, error)
  }
}

/** 供页面直接展示的失败文案：后端抛什么就显示什么，不吞细节 */
export function apiErrorText(error: unknown): string {
  if (error instanceof Error) return error.message
  return String(error)
}
