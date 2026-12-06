<script setup lang="ts">
import LsSelect from '../data/LsSelect.vue'
import type { LsSelectOption } from '../data/LsSelect.vue'

/**
 * LsTimezonePicker · 时区选择
 * 国际化。
 */
const ZONES: LsSelectOption[] = [
  { value: 'Asia/Shanghai', label: 'UTC+8 北京/上海' },
  { value: 'Asia/Tokyo', label: 'UTC+9 东京' },
  { value: 'Asia/Seoul', label: 'UTC+9 首尔' },
  { value: 'Asia/Singapore', label: 'UTC+8 新加坡' },
  { value: 'Europe/London', label: 'UTC+0 伦敦' },
  { value: 'Europe/Paris', label: 'UTC+1 巴黎' },
  { value: 'America/New_York', label: 'UTC-5 纽约' },
  { value: 'America/Los_Angeles', label: 'UTC-8 洛杉矶' },
]

withDefaults(defineProps<{
  modelValue: string | number | null
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择时区', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()
</script>

<template>
  <LsSelect
    :model-value="modelValue"
    :options="ZONES"
    :placeholder="placeholder"
    :disabled="disabled"
    @update:model-value="emit('update:modelValue', $event)"
    @change="emit('change', $event)"
  />
</template>