<script setup lang="ts">
import LsTimePicker from './LsTimePicker.vue'

/**
 * LsTimeRangePicker · 起止时间选择
 * 排班、时段筛选。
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
  <div class="ls-trp">
    <LsTimePicker
      :model-value="start"
      :disabled="disabled"
      placeholder="开始时间"
      @update:model-value="emit('update:start', $event)"
    />
    <span class="ls-trp__sep">—</span>
    <LsTimePicker
      :model-value="end"
      :disabled="disabled"
      placeholder="结束时间"
      @update:model-value="emit('update:end', $event)"
    />
  </div>
</template>

<style scoped>
.ls-trp { display: flex; align-items: center; gap: 10px; margin: 10px 0; }
.ls-trp__sep { font-size: 12px; color: var(--muted); }
</style>