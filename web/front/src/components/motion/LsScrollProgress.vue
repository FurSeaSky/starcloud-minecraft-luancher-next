<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsScrollProgress · 滚动进度
 */
const p = ref(0)
function onScroll() {
  const h = document.documentElement
  const max = h.scrollHeight - h.clientHeight
  p.value = max > 0 ? (h.scrollTop / max) * 100 : 0
}
onMounted(() => { window.addEventListener('scroll', onScroll, { passive: true }); onScroll() })
onBeforeUnmount(() => window.removeEventListener('scroll', onScroll))
</script>

<template>
  <div class="ls-sprog"><div class="ls-sprog__fill" :style="{ width: `${p}%` }" /></div>
</template>

<style scoped>
.ls-sprog { position: fixed; top: 0; left: 0; right: 0; height: 3px; z-index: 2500; }
.ls-sprog__fill { height: 100%; background: var(--side, var(--core)); transition: width .1s linear; }
</style>