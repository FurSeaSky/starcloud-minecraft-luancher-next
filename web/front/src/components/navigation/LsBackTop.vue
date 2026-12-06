<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsBackTop · 回到顶部
 * 浮动回顶按钮。
 */
const props = withDefaults(defineProps<{
  threshold?: number
}>(), { threshold: 300 })

const visible = ref(false)
function onScroll() { visible.value = window.scrollY > props.threshold }
function top() { window.scrollTo({ top: 0, behavior: 'smooth' }) }

onMounted(() => window.addEventListener('scroll', onScroll, { passive: true }))
onBeforeUnmount(() => window.removeEventListener('scroll', onScroll))
</script>

<template>
  <transition name="ls-bt">
    <button v-if="visible" class="ls-bt" type="button" aria-label="回到顶部" @click="top">↑</button>
  </transition>
</template>

<style scoped>
.ls-bt {
  position: fixed; right: 24px; bottom: 24px; width: 40px; height: 40px; border-radius: 50%;
  font-size: 18px; cursor: pointer; background: var(--side, var(--core)); color: var(--on-side); border: none;
  box-shadow: 0 4px 14px var(--shadow); z-index: 100;
}
.ls-bt-enter-active, .ls-bt-leave-active { transition: opacity .2s ease, transform .2s ease; }
.ls-bt-enter-from, .ls-bt-leave-to { opacity: 0; transform: translateY(10px); }
</style>