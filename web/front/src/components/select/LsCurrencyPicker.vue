<script setup lang="ts">
import LsSelect from '../data/LsSelect.vue'
import type { LsSelectOption } from '../data/LsSelect.vue'

/**
 * LsCurrencyPicker · 货币选择
 * 收款币种。
 */
const CURRENCIES: LsSelectOption[] = [
  { value: 'CNY', label: '人民币 CNY' },
  { value: 'USD', label: '美元 USD' },
  { value: 'EUR', label: '欧元 EUR' },
  { value: 'JPY', label: '日元 JPY' },
  { value: 'GBP', label: '英镑 GBP' },
  { value: 'HKD', label: '港币 HKD' },
  { value: 'KRW', label: '韩元 KRW' },
  { value: 'AUD', label: '澳元 AUD' },
]

withDefaults(defineProps<{
  modelValue: string | number | null
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择币种', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()
</script>

<template>
  <LsSelect
    :model-value="modelValue"
    :options="CURRENCIES"
    :placeholder="placeholder"
    :disabled="disabled"
    @update:model-value="emit('update:modelValue', $event)"
    @change="emit('change', $event)"
  />
</template>