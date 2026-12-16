<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsThumbnail · 小尺寸图片预览
 * 图集列表、上传回显。
 */
withDefaults(defineProps<{
  src: string
  alt?: string
  width?: number
  height?: number
  ratio?: number
}>(), { alt: '', width: 72, height: 72, ratio: 0 })

const failed = ref(false)
</script>

<template>
  <span
    class="ls-th"
    :style="{
      width: `${width}px`,
      height: ratio ? 'auto' : `${height}px`,
      aspectRatio: ratio ? String(ratio) : undefined,
    }"
  >
    <img v-if="!failed" class="ls-th__img" :src="src" :alt="alt" @error="failed = true">
    <span v-else class="ls-th__fallback">▧</span>
  </span>
</template>

<style scoped>
.ls-th {
  display: inline-flex; align-items: center; justify-content: center; overflow: hidden;
  border: 1px solid var(--border); border-radius: 3px; background: var(--bg-deep); flex-shrink: 0;
}
.ls-th__img { width: 100%; height: 100%; object-fit: cover; display: block; }
.ls-th__fallback { color: var(--muted); font-size: 20px; }
</style>