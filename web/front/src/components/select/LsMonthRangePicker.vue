<script setup lang="ts">
import LsMonthPicker from './LsMonthPicker.vue'

/**
 * LsMonthRangePicker · 月份区间
 * 账期、统计区间。
 */
withDefaults(defineProps<{
  start: string
  end: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:start', v: string): void
  (e: 'update:end', v: string): void
}>()
</script>

<template>
  <div class="ls-mrp">
    <LsMonthPicker :model-value="start" :disabled="disabled" placeholder="开始月份" @update:model-value="emit('update:start', $event)" />
    <span class="ls-mrp__sep">至</span>
    <LsMonthPicker :model-value="end" :disabled="disabled" placeholder="结束月份" @update:model-value="emit('update:end', $event)" />
  </div>
</template>

<style scoped>
.ls-mrp { display: flex; align-items: center; gap: 10px; margin: 10px 0; }
.ls-mrp__sep { font-size: 12px; color: var(--muted); }
</style>