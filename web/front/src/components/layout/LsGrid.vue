<script setup lang="ts">
/**
 * LsGrid · 网格容器
 * CSS Grid 布局。
 */
withDefaults(defineProps<{
  columns?: number | string
  gap?: number | string
}>(), { columns: 12, gap: 12 })

const gapVal = (v: number | string) => (typeof v === 'number' ? `${v}px` : v)
const colVal = (v: number | string) => (typeof v === 'number' ? `repeat(${v}, 1fr)` : v)
</script>

<template>
  <div class="ls-grid" :style="{ gridTemplateColumns: colVal(columns), gap: gapVal(gap) }">
    <slot />
  </div>
</template>

<style scoped>
.ls-grid { display: grid; }
</style>