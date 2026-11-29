import type { KremaApi } from '../krema'

/** One published Minecraft version, as the backend sends it. */
export interface VersionSummary {
  id: string
  type: string
  releaseTime: string
}

/** Release channel to filter by; omitted means every channel. */
export type VersionChannel = 'release' | 'snapshot' | 'old_beta' | 'old_alpha'

function bridge(): KremaApi {
  const api = window.krema
  if (!api) {
    // The page also runs in a plain browser during `vite dev`, where the shell is absent.
    throw new Error('Krema bridge unavailable: open this page inside the desktop shell')
  }
  return api
}

/** Lists published versions, optionally narrowed to one channel. */
export function listVersions(channel?: VersionChannel): Promise<VersionSummary[]> {
  return bridge().invoke<VersionSummary[]>('versions.list', channel ? { channel } : {})
}

/** Returns the shell version reported by the backend. */
export function getAppVersion(): Promise<string> {
  return bridge().invoke<string>('app.version')
}

/** True when the page is running inside the Krema shell rather than a bare browser. */
export function isShellAvailable(): boolean {
  return typeof window !== 'undefined' && Boolean(window.krema)
}
