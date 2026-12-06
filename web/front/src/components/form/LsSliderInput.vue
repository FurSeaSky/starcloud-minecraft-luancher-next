<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsSliderInput · 滑块 + 数字输入联动
 * 精确取值且需快捷拖动。
 */
const props = withDefaults(defineProps<{
  modelValue?: number
  min?: number
  max?: number
  step?: number
  disabled?: boolean
}>(), { modelValue: 0, min: 0, max: 100, step: 1, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
}>()

const fillPercent = computed(() => {
  const span = props.max - props.min
  if (span <= 0) return 0
  return ((props.modelValue - props.min) / span) * 100
})

function clamp(v: number) {
  return Math.min(props.max, Math.max(props.min, v))
}
function onSlider(ev: Event) {
  emit('update:modelValue', Number((ev.target as HTMLInputElement).value))
}
function onNumber(ev: Event) {
  const n = Number((ev.target as HTMLInputElement).value)
  if (!Number.isNaN(n)) emit('update:modelValue', clamp(n))
}
</script>

<template>
  <div class="ls-sl-in" :class="{ 'ls-sl-in--disabled': disabled }">
    <input
      class="ls-sl-in__slider"
      type="range"
      :min="min"
      :max="max"
      :step="step"
      :value="modelValue"
      :disabled="disabled"
      :style="{ '--fill': `${fillPercent}%` }"
      @input="onSlider"
    >
    <input
      class="ls-sl-in__num"
      type="number"
      :min="min"
      :max="max"
      :step="step"
      :value="modelValue"
      :disabled="disabled"
      @input="onNumber"
    >
  </div>
</template>

<style scoped>
.ls-sl-in {
  display: flex;
  align-items: center;
  gap: var(--space-regular);
  width: 100%;
  margin: 12px 0;
}
.ls-sl-in--disabled { opacity: .45; }

.ls-sl-in__slider {
  flex: 1;
  min-width: 0;
  height: 1.25rem;
  margin: 0;
  background: transparent;
  appearance: none;
  cursor: pointer;
}
.ls-sl-in__slider::-webkit-slider-runnable-track {
  height: .375rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-sl-in__slider::-moz-range-track {
  height: .375rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-sl-in__slider::-webkit-slider-thumb {
  appearance: none;
  width: .75rem;
  height: .75rem;
  margin-top: calc(-0.1875rem - 1px);
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}
.ls-sl-in__slider::-moz-range-thumb {
  width: .75rem;
  height: .75rem;
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}

.ls-sl-in__num {
  flex: none;
  width: 64px;
  box-sizing: border-box;
  padding: 8px 10px;
  font-size: 13px;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  text-align: center;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-sl-in__num:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-sl-in__num::-webkit-outer-spin-button,
.ls-sl-in__num::-webkit-inner-spin-button { -webkit-appearance: none; margin: 0; }
</style>