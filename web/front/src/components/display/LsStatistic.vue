<script setup lang="ts">
/**
 * LsStatistic · 大数字+单位展示
 * 仪表盘、数据概览。
 */
withDefaults(defineProps<{
  value: number | string
  title?: string
  suffix?: string
  prefix?: string
  precision?: number
}>(), { title: '', suffix: '', prefix: '', precision: 0 })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <div class="ls-stat" @click="emit('click', $event)">
    <div v-if="title" class="ls-stat__title">{{ title }}</div>
    <div class="ls-stat__value">
      <span v-if="prefix" class="ls-stat__prefix">{{ prefix }}</span>
      <span class="ls-stat__num">{{ typeof value === 'number' ? value.toLocaleString(undefined, { minimumFractionDigits: precision, maximumFractionDigits: precision }) : value }}</span>
      <span v-if="suffix" class="ls-stat__suffix">{{ suffix }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-stat { padding: 4px 0; }
.ls-stat__title { font-size: 12.5px; color: var(--muted); margin-bottom: 4px; }
.ls-stat__value { display: flex; align-items: baseline; gap: 4px; }
.ls-stat__num { font-size: 26px; font-weight: 800; color: var(--heading); font-variant-numeric: tabular-nums; line-height: 1; }
.ls-stat__prefix, .ls-stat__suffix { font-size: 13px; color: var(--muted); font-weight: 600; }
</style>