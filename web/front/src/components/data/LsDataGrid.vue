<script setup lang="ts">
/**
 * LsDataGrid · 卡片网格
 * 卡片式数据网格。
 */
withDefaults(defineProps<{
  items?: unknown[]
  columns?: number
  gap?: number
}>(), { items: () => [], columns: 3, gap: 12 })
</script>

<template>
  <div
    class="ls-grid"
    :style="{ gridTemplateColumns: `repeat(${columns}, 1fr)`, gap: `${gap}px` }"
  >
    <div v-for="(it, i) in items" :key="i" class="ls-grid__cell">
      <slot :item="it" :index="i">{{ it }}</slot>
    </div>
    <div v-if="!items.length" class="ls-grid__empty">暂无数据</div>
  </div>
</template>

<style scoped>
.ls-grid { display: grid; }
.ls-grid__cell { min-width: 0; }
.ls-grid__empty { grid-column: 1 / -1; text-align: center; color: var(--muted); padding: 24px; }
</style>