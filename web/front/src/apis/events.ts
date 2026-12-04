/**
 * Krema 事件投递统一包装成 { payload, timestamp }（见 krema-bridge 的 __krema_emit），
 * 这里只暴露 payload，避免每个订阅点都拆一次信封。
 */
export interface KremaEvent<T> {
  payload: T
  timestamp: number
}

export function onEvent<T>(name: string, handler: (payload: T) => void): () => void {
  if (!window.krema) return () => {}
  return window.krema.on<KremaEvent<T>>(name, (event) => handler(event?.payload))
}
