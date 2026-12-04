import { invoke } from './invoke'
import { onEvent } from './events'
import type { AccountProfile, AuthKind } from './types'

/**
 * 账号。微软登录是设备码流程：前端拿到验证码与链接后展示，等待后端推送结果。
 * 后端契约：web/back/.../auth/（core 已有 auth/ 包，命令层需新建）
 */
export const authApi = {
  list: () => invoke<AccountProfile[]>('auth.list'),

  /** TODO(starcloud): 返回 device code 与 verification_uri，用户在浏览器完成授权 */
  beginMicrosoft: () =>
    invoke<{ userCode: string; verificationUri: string; expiresIn: number }>('auth.beginMicrosoft'),

  /** TODO(starcloud): 后端轮询完成或失败后 emit auth.result */
  awaitMicrosoft: () => invoke<AccountProfile>('auth.awaitMicrosoft'),

  /** TODO(starcloud): 离线账号只校验用户名合法性（3-16 位 [A-Za-z0-9_]） */
  createOffline: (name: string) => invoke<AccountProfile>('auth.createOffline', { name }),

  remove: (accountId: string) => invoke<null>('auth.remove', { accountId }),

  /** 事件：auth.result → { ok, account?, reason? } */
  onResult: (handler: (result: { ok: boolean; account?: AccountProfile; reason?: string }) => void) =>
    onEvent('auth.result', handler),

  kindLabel: (kind: AuthKind) => (kind === 'microsoft' ? '微软账号' : '离线账号'),
}
