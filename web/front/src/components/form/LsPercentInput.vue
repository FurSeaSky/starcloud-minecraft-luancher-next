<script setup lang="ts">
/**
 * LsPercentInput · 百分比输入
 * 折扣、利率。
 */
const props = withDefaults(defineProps<{
  modelValue: number | null
  min?: number
  max?: number
  disabled?: boolean
}>(), { min: 0, max: 100, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number | null): void
  (e: 'blur', v: number | null): void
}>()

function onInput(ev: Event) {
  const raw = (ev.target as HTMLInputElement).value
  const n = Number(raw)
  if (raw === '') emit('update:modelValue', null)
  else if (!Number.isNaN(n)) emit('update:modelValue', n)
}
function onBlur() {
  if (props.modelValue === null) { emit('blur', null); return }
  const c = Math.min(props.max, Math.max(props.min, props.modelValue))
  emit('update:modelValue', c)
  emit('blur', c)
}
</script>

<template>
  <div class="ls-percent" :class="{ 'ls-percent--disabled': disabled }">
    <input
      class="ls-percent__input"
      type="number"
      inputmode="decimal"
      :value="modelValue === null ? '' : modelValue"
      :min="min"
      :max="max"
      :disabled="disabled"
      @input="onInput"
      @blur="onBlur"
    >
    <span class="ls-percent__unit">%</span>
  </div>
</template>

<style scoped>
.ls-percent {
  display: flex;
  align-items: center;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  overflow: hidden;
  transition: border-color .2s ease, background .35s ease;
}
.ls-percent:focus-within { border-color: var(--side, var(--core)); }
.ls-percent--disabled { opacity: .5; }

.ls-percent__input {
  flex: 1;
  min-width: 0;
  box-sizing: border-box;
  padding: 10px 12px;
  border: none;
  background: transparent;
  color: var(--text);
  font-size: 13.5px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
.ls-percent__input:focus { outline: none; }
.ls-percent__input::-webkit-outer-spin-button,
.ls-percent__input::-webkit-inner-spin-button { -webkit-appearance: none; margin: 0; }

.ls-percent__unit {
  padding: 10px 12px 10px 0;
  font-size: 13px;
  font-weight: 600;
  color: var(--muted);
  transition: color .35s ease;
}
</style>