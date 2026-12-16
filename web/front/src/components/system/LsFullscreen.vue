<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsFullscreen · 全屏容器
 */
const isFull = ref(false)
const el = ref<HTMLElement | null>(null)

function onFsChange() {
  isFull.value = !!document.fullscreenElement
}

async function toggle() {
  if (!el.value) return
  try {
    if (!document.fullscreenElement) {
      await el.value.requestFullscreen()
    } else {
      await document.exitFullscreen()
    }
    onFsChange()
  } catch { /* ignore */ }
}
document.addEventListener('fullscreenchange', onFsChange)
</script>

<template>
  <div ref="el" class="ls-full"><slot :is-fullscreen="isFull" :toggle="toggle" /></div>
</template>

<style scoped>
.ls-full:fullscreen { width: 100vw; height: 100vh; overflow: auto; }
</style>