// theme.ts
import { ref, watch } from 'vue'
import type { App, Plugin, InjectionKey, Ref } from 'vue'


const isLight = ref(true)


function applyToDom(light: boolean) {
  const root = document.documentElement
  root.classList.toggle('dark', !light)

  // 呼吸重置
  root.classList.add('motion-breath-reset')
  void document.body.offsetWidth
  root.classList.remove('motion-breath-reset')
}

// 初始值：localStorage > 系统偏好
;(function initTheme() {
  const saved = localStorage.getItem('theme')
  if (saved === 'dark') isLight.value = false
  else if (saved === 'light') isLight.value = true
  else isLight.value = !window.matchMedia('(prefers-color-scheme: dark)').matches

  applyToDom(isLight.value)   // 立刻同步，避免闪烁
})()

watch(isLight, (val) => {
  applyToDom(val)
  localStorage.setItem('theme', val ? 'light' : 'dark')
})


export function changeLight(bool: boolean) {
  isLight.value = bool
}
export function isLightStyle() {
  return isLight.value
}
export { isLight }


export const themePlugin: Plugin = {
  install(app: App) {
    app.config.globalProperties.$theme = { changeLight, isLightStyle, isLight }
    app.provide(ThemeKey, { isLight, changeLight, isLightStyle })
  }
}

export const ThemeKey: InjectionKey<{
  isLight: Ref<boolean>
  changeLight: (b: boolean) => void
  isLightStyle: () => boolean
}> = globalThis.Symbol('theme')
