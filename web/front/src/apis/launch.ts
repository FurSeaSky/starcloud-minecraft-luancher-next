import { invoke } from './invoke'
import { onEvent } from './events'
import type { LaunchRequest, LaunchState } from './types'

/**
 * 启动流程。所有耗时步骤都在后端，前端只消费 phase + 进度事件。
 * 后端契约：web/back/.../command/LaunchCommands.java（core 尚无 launch 包，需新建）
 */
export const launchApi = {
  /** TODO(starcloud): 校验版本完整性 → 拼参数 → 起进程，立即返回，进度走 launch.state */
  start: (request: LaunchRequest) => invoke<null>('launch.start', request),

  /** TODO(starcloud): 结束游戏进程并等待退出码，返回最终 LaunchState */
  stop: () => invoke<LaunchState>('launch.stop'),

  state: () => invoke<LaunchState>('launch.state'),

  /** 事件：launch.state → LaunchState */
  onState: (handler: (state: LaunchState) => void) => onEvent('launch.state', handler),
}
