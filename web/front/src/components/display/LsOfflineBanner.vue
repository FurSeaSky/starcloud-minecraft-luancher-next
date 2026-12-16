<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsOfflineBanner · 离线提示条
 * 无网络。
 */
withDefaults(defineProps<{
  message?: string
}>(), { message: '当前处于离线状态，部分功能可能不可用' })

const offline = ref(false)
function setOffline() { offline.value = !navigator.onLine }
onMounted(() => {
  offline.value = !navigator.onLine
  window.addEventListener('online', setOffline)
  window.addEventListener('offline', setOffline)
})
onBeforeUnmount(() => {
  window.removeEventListener('online', setOffline)
  window.removeEventListener('offline', setOffline)
})
</script>

<template>
  <Transition name="ls-ob">
    <div v-if="offline" class="ls-ob" role="status">{{ message }}</div>
  </Transition>
</template>

<style scoped>
.ls-ob {
  padding: 8px 16px; text-align: center; font-size: 12.5px; font-weight: 600;
  background: #f59e0b; color: #fff;
}
.ls-ob-enter-active, .ls-ob-leave-active { transition: all .25s ease; }
.ls-ob-enter-from, .ls-ob-leave-to { opacity: 0; transform: translateY(-100%); }
</style>