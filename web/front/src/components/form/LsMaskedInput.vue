<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsMaskedInput · 掩码格式输入
 * 电话、身份证格式化；mask 用 9 表示数字、A 表示字母、* 表示任意，其余为字面量。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  mask: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'complete', v: string): void
}>()

const display = computed(() => format(props.modelValue))

function format(value: string): string {
  const clean = value.replace(/[^0-9a-zA-Z]/g, '')
  let out = ''
  let ci = 0
  for (const token of props.mask) {
    if (ci >= clean.length) break
    if (token === '9') {
      if (/\d/.test(clean[ci])) { out += clean[ci]; ci++ } else ci++
    } else if (token === 'A') {
      if (/[a-zA-Z]/.test(clean[ci])) { out += clean[ci].toUpperCase(); ci++ } else ci++
    } else if (token === '*') {
      out += clean[ci]; ci++
    } else {
      out += token
      if (clean[ci] === token) ci++
    }
  }
  return out
}

function onInput(ev: Event) {
  const raw = (ev.target as HTMLInputElement).value
  const digits = raw.replace(/[^0-9a-zA-Z]/g, '')
  emit('update:modelValue', digits)
  if (digits.length >= props.mask.replace(/[^9A*]/g, '').length) {
    emit('complete', format(digits))
  }
}
</script>

<template>
  <input
    class="ls-mask"
    type="text"
    :value="display"
    :placeholder="placeholder || mask"
    :disabled="disabled"
    :maxlength="mask.length"
    @input="onInput"
  >
</template>

<style scoped>
.ls-mask {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  letter-spacing: .04em;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-mask::placeholder { color: var(--muted); opacity: .6; }
.ls-mask:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-mask:disabled { opacity: .5; cursor: not-allowed; }
</style>