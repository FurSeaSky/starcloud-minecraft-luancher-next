<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsWatermark · 水印层
 * 敏感信息、署名。
 */
const props = withDefaults(defineProps<{
  text?: string
  opacity?: number
  rotate?: number
}>(), { text: '', opacity: 0.06, rotate: -30 })

const bg = computed(() => {
  if (!props.text) return ''
  const svg = `<svg xmlns="http://www.w3.org/2000/svg" width="200" height="140"><text x="100" y="70" font-size="16" fill="#000" transform="rotate(${props.rotate} 100 70)" text-anchor="middle">${props.text}</text></svg>`
  return `url("data:image/svg+xml,${encodeURIComponent(svg)}")`
})
</script>

<template>
  <div class="ls-wm" :style="{ backgroundImage: bg, opacity }">
    <slot />
  </div>
</template>

<style scoped>
.ls-wm { position: relative; width: 100%; }
</style>