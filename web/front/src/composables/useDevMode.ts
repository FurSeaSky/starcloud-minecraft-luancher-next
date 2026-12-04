import { ref } from 'vue'

/**
 * 开发者选项的解锁状态。
 * 只放内存 + sessionStorage：锁只在本次会话有效，重开窗口即恢复锁定，
 * 避免把「开发者身份」当成持久配置，误发给正常用户。
 */
const PASSWORD = 'FurrySeaSky'
const STORAGE_KEY = 'starcloud.dev.unlocked'

const unlocked = ref(sessionStorage.getItem(STORAGE_KEY) === '1')

export function useDevMode() {
  function unlock(input: string): boolean {
    if (input !== PASSWORD) return false
    unlocked.value = true
    sessionStorage.setItem(STORAGE_KEY, '1')
    return true
  }

  function lock() {
    unlocked.value = false
    sessionStorage.removeItem(STORAGE_KEY)
  }

  return { unlocked, unlock, lock }
}
