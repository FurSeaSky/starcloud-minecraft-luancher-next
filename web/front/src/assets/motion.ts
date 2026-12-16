/* ============================================================
   motion.ts · 动效库（TS）
   - 呼吸重置 / 进度条滞涩推进 / 动效开关 / 主题变化监听
   - 主题切换由 theme.ts 负责，本模块只通过 html.dark 感知
   ============================================================ */

export interface MotionRunProgressOptions {
  /** 推进阶段，默认 [20,40,60,80,100] */
  steps?: number[]
  /** 每段回调 */
  onProgress?: (value: number, index: number) => void
  /** 完成回调 */
  onComplete?: () => void
}

export interface MotionStatic {
  /** 当前是否亮色主题（读取 html.dark） */
  isLightStyle(): boolean

  /** 动效总开关 */
  setMotion(bool: boolean): void
  isMotionEnabled(): boolean

  /** 让页面上所有 .motion-breath 的呼吸从周期起点重新开始 */
  restartBreath(): void

  /**
   * 让一个进度条"一段一段"地推进
   * @param target - 进度条填充元素或选择器
   */
  runProgress(target: HTMLElement | string, options?: MotionRunProgressOptions): void

  /**
   * 扫描页面，自动为 [data-motion-*] 元素挂载行为
   * 在 DOMContentLoaded 后自动执行一次
   */
  mount(root?: ParentNode): void
}

/** 扩展 HTMLElement，用于记录是否已挂载 */
interface MotionMountedElement extends HTMLElement {
  __motionMounted?: boolean
}

/* ---------- 动效开关状态 ---------- */
let motionEnabled = true
let themeObserver: MutationObserver | null = null

function applyMotionToDom(): void {
  const root = document.documentElement
  root.classList.toggle('motion-off', !motionEnabled)
}

function persistMotion(): void {
  localStorage.setItem('motion', motionEnabled ? 'on' : 'off')
}

/* ---------- 监听主题变化，自动重置呼吸 ---------- */
function watchTheme(): void {
  const root = document.documentElement
  let lastDark = root.classList.contains('dark')
  themeObserver = new MutationObserver(() => {
    const nowDark = root.classList.contains('dark')
    if (nowDark !== lastDark) {
      lastDark = nowDark
      Motion.restartBreath()
    }
  })
  themeObserver.observe(root, {
    attributes: true,
    attributeFilter: ['class'],
  })
}

const Motion: MotionStatic = {
  isLightStyle(): boolean {
    return !document.documentElement.classList.contains('dark')
  },

  setMotion(bool: boolean): void {
    motionEnabled = !!bool
    applyMotionToDom()
    persistMotion()
  },

  isMotionEnabled(): boolean {
    return motionEnabled
  },

  restartBreath(): void {
    const root = document.documentElement
    root.classList.add('motion-breath-reset')
    // 强制重排，让 animation: none 生效
    void document.body.offsetWidth
    root.classList.remove('motion-breath-reset')
  },

  runProgress(target: HTMLElement | string, options?: MotionRunProgressOptions): void {
    const opts = options ?? {}

    const fill: HTMLElement | null =
      typeof target === 'string'
        ? document.querySelector<HTMLElement>(target)
        : target

    if (!fill) return

    const isDark = !this.isLightStyle()

    const move = isDark ? 400 : 300
    const pause = isDark ? 120 : 60

    const steps = opts.steps ?? [20, 40, 60, 80, 100]
    let i = 0

    fill.style.transition = `width ${move}ms cubic-bezier(.4,0,.2,1)`
    fill.style.width = '0%'

    const next = (): void => {
      if (i >= steps.length) {
        opts.onComplete?.()
        return
      }
      fill.style.width = steps[i] + '%'
      opts.onProgress?.(steps[i], i)
      i++
      setTimeout(next, move + pause)
    }

    setTimeout(next, 100)
  },

  mount(root?: ParentNode): void {
    const scope: ParentNode = root ?? document

    scope
      .querySelectorAll<HTMLElement>('[data-motion-progress]')
      .forEach((el) => {
        const mountedEl = el as MotionMountedElement
        if (mountedEl.__motionMounted) return
        mountedEl.__motionMounted = true

        const trigger =
          el.querySelector<HTMLElement>('[data-motion-progress-trigger]') ?? el
        trigger.addEventListener('click', () => {
          this.runProgress(el)
        })
      })
  },
}

/* ==========================================================
   自动初始化
   ========================================================== */
function init(): void {
  // 动效开关记忆
  const saved = localStorage.getItem('motion')
  if (saved === 'off') motionEnabled = false
  else if (saved === 'on') motionEnabled = true

  applyMotionToDom()
  watchTheme()
  Motion.mount()
}

if (document.readyState === 'loading') {
  document.addEventListener('DOMContentLoaded', init)
} else {
  init()
}

export default Motion
