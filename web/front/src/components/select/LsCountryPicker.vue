<script setup lang="ts">
import LsSelect from '../data/LsSelect.vue'
import type { LsSelectOption } from '../data/LsSelect.vue'

/**
 * LsCountryPicker · 国家/地区选择
 * 国际化注册。
 */
const COUNTRIES: LsSelectOption[] = [
  { value: 'CN', label: '中国' },
  { value: 'US', label: '美国' },
  { value: 'JP', label: '日本' },
  { value: 'KR', label: '韩国' },
  { value: 'GB', label: '英国' },
  { value: 'FR', label: '法国' },
  { value: 'DE', label: '德国' },
  { value: 'AU', label: '澳大利亚' },
  { value: 'CA', label: '加拿大' },
  { value: 'SG', label: '新加坡' },
]

withDefaults(defineProps<{
  modelValue: string | number | null
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择国家/地区', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()
</script>

<template>
  <LsSelect
    :model-value="modelValue"
    :options="COUNTRIES"
    :placeholder="placeholder"
    :disabled="disabled"
    @update:model-value="emit('update:modelValue', $event)"
    @change="emit('change', $event)"
  />
</template>