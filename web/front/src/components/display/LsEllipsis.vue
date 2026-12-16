<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsEllipsis · 单行/多行省略
 * 列表标题溢出。
 */
const props = withDefaults(defineProps<{
  text: string
  lines?: number
}>(), { lines: 1 })

const style = computed<Record<string, string | number>>(() => {
  if (props.lines > 1) {
    return {
      display: '-webkit-box',
      '-webkit-line-clamp': props.lines,
      '-webkit-box-orient': 'vertical',
      overflow: 'hidden',
    } as Record<string, string | number>
  }
  return {
    display: 'block',
    whiteSpace: 'nowrap',
    overflow: 'hidden',
    textOverflow: 'ellipsis',
  } as Record<string, string | number>
})
</script>

<template>
  <span class="ls-ell" :style="style" :title="text">{{ text }}</span>
</template>

<style scoped>
.ls-ell { overflow: hidden; }
</style>