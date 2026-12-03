import { h, render, ref } from 'vue'
import LsMessageHost from './LsMessageHost.vue'

/**
 * LsMessage · 浮层消息（命令式）
 * 轻量通知：自动消失、无遮罩、顶部居中悬浮胶囊。
 * 用法：LsMessage.info('…') / LsMessage.success({ title: '…', content: '…' })
 */

export type LsMessageType = 'success' | 'warning' | 'error' | 'info'

export interface LsMessageOptions {
  title?: string
  content: string
  /** 展示时长 ms，默认 3000 */
  duration?: number
}

export interface LsMessageItem extends LsMessageOptions {
  id: number
  type: LsMessageType
  leaving?: boolean
}

export const lsMessages = ref<LsMessageItem[]>([])

let seed = 0
let hostMounted = false

const DEFAULT_DURATION = 3000

function remove(id: number) {
  const i = lsMessages.value.findIndex(m => m.id === id)
  if (i >= 0) lsMessages.value.splice(i, 1)
}

function push(type: LsMessageType, opts: LsMessageOptions | string) {
  mountHost()
  const item: LsMessageItem = {
    id: ++seed,
    type,
    ...(typeof opts === 'string' ? { content: opts } : opts),
  }
  lsMessages.value.push(item)
  const duration = item.duration ?? DEFAULT_DURATION
  if (duration > 0) window.setTimeout(() => remove(item.id), duration)
  return item.id
}

/** 把宿主渲染到 body 下的一次性容器（幂等） */
function mountHost() {
  if (hostMounted) return
  hostMounted = true
  const box = document.createElement('div')
  box.id = 'ls-message-host'
  document.body.appendChild(box)
  render(h(LsMessageHost), box)
}

export const LsMessage = {
  success: (opts: LsMessageOptions | string) => push('success', opts),
  warning: (opts: LsMessageOptions | string) => push('warning', opts),
  error: (opts: LsMessageOptions | string) => push('error', opts),
  info: (opts: LsMessageOptions | string) => push('info', opts),
  /** 手动移除一条消息 */
  remove,
} as const

export default LsMessage
