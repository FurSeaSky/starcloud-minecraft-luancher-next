<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsParallax · 视差滚动
 */
const props = withDefaults(defineProps<{
  speed?: number
}>(), { speed: 0.3 })

const offset = ref(0)
const el = ref<HTMLElement | null>(null)

function onScroll() {
  if (!el.value) return
  const rect = el.value.getBoundingClientRect()
  const vh = window.innerHeight
  const mid = rect.top + rect.height / 2 - vh / 2
  offset.value = mid * props.speed
}

onMounted(() => {
  window.addEventListener('scroll', onScroll, { passive: true })
  onScroll()
})
onBeforeUnmount(() => window.removeEventListener('scroll', onScroll))
</script>

<template>
  <div ref="el" class="ls-para" :style="{ transform: `translateY(${offset}px)` }"><slot /></div>
</template>

<style scoped>
.ls-para { will-change: transform; }
</style>