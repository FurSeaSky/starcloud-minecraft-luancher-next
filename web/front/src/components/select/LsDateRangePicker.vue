<script setup lang="ts">
import LsDatePicker from './LsDatePicker.vue'

/**
 * LsDateRangePicker · 起止日期区间
 * 报表筛选、订单时间范围。
 */
withDefaults(defineProps<{
  start: string
  end: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:start', v: string): void
  (e: 'update:end', v: string): void
  (e: 'change', v: { start: string; end: string }): void
}>()
</script>

<template>
  <div class="ls-drp">
    <LsDatePicker
      :model-value="start"
      :disabled="disabled"
      placeholder="开始日期"
      @update:model-value="emit('update:start', $event)"
      @change="emit('change', { start: $event, end })"
    />
    <span class="ls-drp__sep">至</span>
    <LsDatePicker
      :model-value="end"
      :disabled="disabled"
      placeholder="结束日期"
      @update:model-value="emit('update:end', $event)"
      @change="emit('change', { start, end: $event })"
    />
  </div>
</template>

<style scoped>
.ls-drp { display: flex; align-items: center; gap: 10px; margin: 10px 0; }
.ls-drp__sep { font-size: 12px; color: var(--muted); }
</style>