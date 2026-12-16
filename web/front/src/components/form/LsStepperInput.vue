<script setup lang="ts">
/**
 * LsStepperInput · 步进输入
 * 加减按钮调数值；数量、份数小范围调整。
 */
const props = withDefaults(defineProps<{
  modelValue: number
  min?: number
  max?: number
  step?: number
  disabled?: boolean
}>(), { min: 0, max: 99, step: 1, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'change', v: number): void
}>()

function clamp(v: number) {
  let r = v
  if (props.min !== undefined) r = Math.max(props.min, r)
  if (props.max !== undefined) r = Math.min(props.max, r)
  return r
}
function stepDir(dir: number) {
  if (props.disabled) return
  const next = clamp(props.modelValue + dir * props.step)
  emit('update:modelValue', next)
  emit('change', next)
}
function onInput(ev: Event) {
  const n = Number((ev.target as HTMLInputElement).value)
  if (Number.isNaN(n)) return
  const c = clamp(n)
  emit('update:modelValue', c)
}
</script>

<template>
  <div class="ls-stepper" :class="{ 'ls-stepper--disabled': disabled }">
    <button class="ls-stepper__btn" type="button" :disabled="disabled || modelValue <= min" @click="stepDir(-1)">−</button>
    <input
      class="ls-stepper__input"
      type="number"
      :value="modelValue"
      :min="min"
      :max="max"
      :step="step"
      :disabled="disabled"
      @input="onInput"
    >
    <button class="ls-stepper__btn" type="button" :disabled="disabled || modelValue >= max" @click="stepDir(1)">+</button>
  </div>
</template>

<style scoped>
.ls-stepper {
  display: inline-flex;
  align-items: stretch;
  border: 1px solid var(--border);
  border-radius: 3px;
  overflow: hidden;
  background: var(--card);
  transition: border-color .2s ease, background .35s ease;
}
.ls-stepper--disabled { opacity: .5; }

.ls-stepper__btn {
  width: 34px;
  border: none;
  background: var(--bg-deep);
  color: var(--text);
  font-size: 16px;
  line-height: 1;
  cursor: pointer;
  font-family: inherit;
  transition: background .2s ease, color .2s ease;
}
.ls-stepper__btn:hover:not(:disabled) { background: var(--side, var(--core)); color: var(--on-side); }
.ls-stepper__btn:disabled { opacity: .4; cursor: not-allowed; }

.ls-stepper__input {
  width: 52px;
  border: none;
  border-left: 1px solid var(--border);
  border-right: 1px solid var(--border);
  background: transparent;
  color: var(--text);
  text-align: center;
  font-size: 13.5px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
.ls-stepper__input:focus { outline: none; }
.ls-stepper__input::-webkit-outer-spin-button,
.ls-stepper__input::-webkit-inner-spin-button { -webkit-appearance: none; margin: 0; }
</style>