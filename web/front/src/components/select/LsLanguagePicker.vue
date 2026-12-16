<script setup lang="ts">
import LsSelect from '../data/LsSelect.vue'
import type { LsSelectOption } from '../data/LsSelect.vue'

/**
 * LsLanguagePicker · 语言选择
 * 多语言。
 */
const LANGS: LsSelectOption[] = [
  { value: 'zh-CN', label: '简体中文' },
  { value: 'zh-TW', label: '繁體中文' },
  { value: 'en-US', label: 'English' },
  { value: 'ja-JP', label: '日本語' },
  { value: 'ko-KR', label: '한국어' },
  { value: 'fr-FR', label: 'Français' },
  { value: 'de-DE', label: 'Deutsch' },
  { value: 'es-ES', label: 'Español' },
]

withDefaults(defineProps<{
  modelValue: string | number | null
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择语言', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()
</script>

<template>
  <LsSelect
    :model-value="modelValue"
    :options="LANGS"
    :placeholder="placeholder"
    :disabled="disabled"
    @update:model-value="emit('update:modelValue', $event)"
    @change="emit('change', $event)"
  />
</template>