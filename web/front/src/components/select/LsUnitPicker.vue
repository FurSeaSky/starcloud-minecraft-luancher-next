<script setup lang="ts">
import { computed } from 'vue'
import LsSelect from '../data/LsSelect.vue'
import type { LsSelectOption } from '../data/LsSelect.vue'

/**
 * LsUnitPicker · 数值+单位
 * 尺寸、重量、时长。
 */
const props = withDefaults(defineProps<{
  modelValue: number
  unit: string
  units?: LsSelectOption[]
  placeholder?: string
  disabled?: boolean
}>(), {
  units: () => [
    { value: 'px', label: 'px' },
    { value: '%', label: '%' },
    { value: 'rem', label: 'rem' },
    { value: 'em', label: 'em' },
  ],
  placeholder: '数值', disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'update:unit', v: string | number): void
}>()

const display = computed(() => (Number.isFinite(props.modelValue) ? String(props.modelValue) : ''))

function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value
  emit('update:modelValue', v === '' ? 0 : Number(v))
}
</script>

<template>
  <div class="ls-unit">
    <input
      class="ls-unit__input"
      type="number"
      :value="display"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
    >
    <div class="ls-unit__sel">
      <LsSelect :model-value="unit" :options="units" :disabled="disabled" @update:model-value="emit('update:unit', $event)" />
    </div>
  </div>
</template>

<style scoped>
.ls-unit { display: flex; gap: 8px; align-items: stretch; margin: 12px 0; max-width: 320px; }
.ls-unit__input {
  flex: 1; min-width: 0; box-sizing: border-box; padding: 10px 12px; font-size: 13.5px;
  font-family: inherit; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); transition: border-color .2s ease, background .35s ease;
}
.ls-unit__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-unit__input:disabled { opacity: .5; cursor: not-allowed; }
.ls-unit__sel { width: 110px; }
.ls-unit__sel :deep(.ls-select) { width: 100%; margin: 0; }
</style>