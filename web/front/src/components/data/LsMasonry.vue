<script setup lang="ts">
/**
 * LsMasonry · 瀑布流布局
 * 图片流。基于 CSS 多列。
 */
withDefaults(defineProps<{
  items?: unknown[]
  columns?: number
  gap?: number
}>(), { items: () => [], columns: 3, gap: 12 })

const emit = defineEmits<{ (e: 'item-click', index: number, item: unknown): void }>()
</script>

<template>
  <div class="ls-masonry" :style="{ columnCount: columns, columnGap: `${gap}px` }">
    <div
      v-for="(it, i) in items"
      :key="i"
      class="ls-masonry__item"
      :style="{ marginBottom: `${gap}px` }"
      @click="emit('item-click', i, it)"
    >
      <slot :item="it" :index="i">{{ it }}</slot>
    </div>
  </div>
</template>

<style scoped>
.ls-masonry { column-gap: 12px; }
.ls-masonry__item { break-inside: avoid; display: inline-block; width: 100%; }
</style>