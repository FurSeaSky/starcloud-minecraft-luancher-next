export interface KremaApi {
  invoke<T = unknown>(command: string, args?: Record<string, unknown>): Promise<T>
  on<T = unknown>(event: string, callback: (data: T) => void): () => void
}

declare global {
  interface Window {
    krema: KremaApi
  }
}

export {}
