import { invoke } from './invoke'
import { onEvent } from './events'
import type { MultiplayerRoom, RoomScope } from './types'

/**
 * 联机：局域网靠组播发现，在线房间靠中继服务。
 * 后端契约：web/back/.../command/MultiplayerCommands.java
 */
export const multiplayerApi = {
  /** TODO(starcloud): 局域网扫描需要超时上限，返回已发现的房间快照 */
  discover: (scope: RoomScope) => invoke<MultiplayerRoom[]>('multiplayer.discover', { scope }),

  /** TODO(starcloud): 加入房间需同时准备版本一致性检查，不匹配时返回明确原因 */
  join: (roomId: string, password?: string) =>
    invoke<null>('multiplayer.join', password ? { roomId, password } : { roomId }),

  leave: (roomId: string) => invoke<null>('multiplayer.leave', { roomId }),

  /** TODO(starcloud): 开房返回端口与实际房间信息，供面板展示与复制 */
  host: (versionId: string, options?: { maxPlayers?: number; password?: string }) =>
    invoke<MultiplayerRoom>('multiplayer.host', options ? { versionId, ...options } : { versionId }),

  /** 事件：multiplayer.rooms → 房间列表变化（发现/过期/加入） */
  onRooms: (handler: (rooms: MultiplayerRoom[]) => void) => onEvent('multiplayer.rooms', handler),
}
