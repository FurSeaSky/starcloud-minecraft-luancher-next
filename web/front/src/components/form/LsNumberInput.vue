<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsNumberInput · 数字输入
 * 带 min/max/step 校验的数字输入；金额、数量精确输入。
 */
const props = withDefaults(defineProps<{
  modelValue: number | null
  min?: number
  max?: number
  step?: number
  placeholder?: string
  disabled?: boolean
}>(), { min: undefined, max: undefined, step: 1, placeholder: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number | null): void
  (e: 'blur', v: number | null): void
}>()

const text = ref(props.modelValue === null ? '' : String(props.modelValue))

function clamp(v: number): number {
  let r = v
  if (props.min !== undefined) r = Math.max(props.min, r)
  if (props.max !== undefined) r = Math.min(props.max, r)
  return r
}

function onInput(ev: Event) {
  const raw = (ev.target as HTMLInputElement).value
  text.value = raw
  if (raw === '') emit('update:modelValue', null)
  else {
    const n = Number(raw)
    if (!Number.isNaN(n)) emit('update:modelValue', n)
  }
}
function onBlur() {
  if (text.value === '') { emit('blur', null); return }
  const n = Number(text.value)
  if (Number.isNaN(n)) return
  const c = clamp(n)
  text.value = String(c)
  emit('update:modelValue', c)
  emit('blur', c)
}
</script>

<template>
  <input
    class="ls-num"
    type="number"
    inputmode="decimal"
    :value="text"
    :min="min"
    :max="max"
    :step="step"
    :placeholder="placeholder"
    :disabled="disabled"
    @input="onInput"
    @blur="onBlur"
  >
</template>

<style scoped>
.ls-num {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-num::placeholder { color: var(--muted); opacity: .6; }
.ls-num:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-num:disabled { opacity: .5; cursor: not-allowed; }
.ls-num::-webkit-outer-spin-button,
.ls-num::-webkit-inner-spin-button { -webkit-appearance: none; margin: 0; }
</style>