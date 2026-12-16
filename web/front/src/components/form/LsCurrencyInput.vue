<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsCurrencyInput · 金额输入
 * 带货币符号/千分位；价格、预算。
 */
const props = withDefaults(defineProps<{
  modelValue: number | null
  symbol?: string
  placeholder?: string
  disabled?: boolean
  decimals?: number
}>(), { symbol: '¥', placeholder: '0.00', disabled: false, decimals: 2 })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number | null): void
  (e: 'blur', v: number | null): void
}>()

const display = computed(() => {
  if (props.modelValue === null) return ''
  return props.modelValue.toLocaleString('zh-CN', {
    minimumFractionDigits: props.decimals,
    maximumFractionDigits: props.decimals,
  })
})

function onInput(ev: Event) {
  const raw = (ev.target as HTMLInputElement).value.replace(/[^0-9.\-]/g, '')
  const n = Number(raw)
  emit('update:modelValue', raw === '' ? null : (Number.isNaN(n) ? null : n))
}
function onBlur() {
  emit('blur', props.modelValue)
}
</script>

<template>
  <div class="ls-cur" :class="{ 'ls-cur--disabled': disabled }">
    <span class="ls-cur__symbol">{{ symbol }}</span>
    <input
      class="ls-cur__input"
      type="text"
      inputmode="decimal"
      :value="display"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
      @blur="onBlur"
    >
  </div>
</template>

<style scoped>
.ls-cur {
  display: flex;
  align-items: center;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  overflow: hidden;
  transition: border-color .2s ease, background .35s ease;
}
.ls-cur:focus-within { border-color: var(--side, var(--core)); }
.ls-cur--disabled { opacity: .5; }

.ls-cur__symbol {
  padding: 10px 4px 10px 12px;
  font-size: 13px;
  font-weight: 700;
  color: var(--muted);
  transition: color .35s ease;
}
.ls-cur__input {
  flex: 1;
  min-width: 0;
  box-sizing: border-box;
  padding: 10px 12px 10px 4px;
  border: none;
  background: transparent;
  color: var(--text);
  font-size: 13.5px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
.ls-cur__input:focus { outline: none; }
.ls-cur__input::placeholder { color: var(--muted); opacity: .6; }
</style>