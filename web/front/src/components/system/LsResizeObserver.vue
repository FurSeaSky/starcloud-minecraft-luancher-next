<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsResizeObserver · 尺寸监听封装
 */
export interface LsSize { width: number; height: number }

const emit = defineEmits<{ (e: 'resize', size: LsSize): void }>()
const el = ref<HTMLElement | null>(null)
const size = ref<LsSize>({ width: 0, height: 0 })
let observer: ResizeObserver | null = null

onMounted(() => {
  observer = new ResizeObserver((entries) => {
    const r = entries[0].contentRect
    size.value = { width: r.width, height: r.height }
    emit('resize', size.value)
  })
  if (el.value) observer.observe(el.value)
})
onBeforeUnmount(() => observer?.disconnect())
</script>

<template>
  <div ref="el" class="ls-ro"><slot :size="size" /></div>
</template>

<style scoped>
.ls-ro { display: contents; }
</style>