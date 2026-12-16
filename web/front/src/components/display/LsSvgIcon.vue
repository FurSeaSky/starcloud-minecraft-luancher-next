<script setup lang="ts">
/**
 * LsSvgIcon · 矢量图标
 * 全站图标统一替换。使用单一 path 的 SVG 图标。
 */
withDefaults(defineProps<{
  name?: string
  path: string
  size?: number
  color?: string
  viewBox?: string
}>(), { name: '', size: 20, color: 'currentColor', viewBox: '0 0 24 24' })
</script>

<template>
  <svg
    class="ls-svg"
    :width="size"
    :height="size"
    :viewBox="viewBox"
    :aria-hidden="name ? undefined : true"
    :role="name ? 'img' : undefined"
    :aria-label="name || undefined"
  >
    <path :d="path" :fill="color" />
  </svg>
</template>

<style scoped>
.ls-svg { display: inline-block; vertical-align: middle; flex-shrink: 0; }
</style>