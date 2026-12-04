<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsSlider · 滑杆
 * 数值型设置用滑杆：拖动过程连续，落值离散到 step，避免出现 3.9999G 这种值。
 */
const props = withDefaults(defineProps<{
  modelValue?: number
  min?: number
  max?: number
  step?: number
  disabled?: boolean
  /** 数值右侧的单位，如 GB / MB */
  unit?: string
}>(), { modelValue: 0, min: 0, max: 100, step: 1, disabled: false, unit: '' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'change', v: number): void
}>()

/** 已填充比例，交给 CSS 画轨道的两段对比色 */
const fillPercent = computed(() => {
  const span = props.max - props.min
  if (span <= 0) return 0
  return ((props.modelValue - props.min) / span) * 100
})

function onInput(event: Event) {
  const next = Number((event.target as HTMLInputElement).value)
  emit('update:modelValue', next)
}
</script>

<template>
  <div class="ls-slider" :class="{ 'ls-slider--disabled': disabled }">
    <input
      class="ls-slider__input"
      type="range"
      :min="min"
      :max="max"
      :step="step"
      :value="modelValue"
      :disabled="disabled"
      :style="{ '--fill': `${fillPercent}%` }"
      @input="onInput"
      @change="emit('change', modelValue)"
    >
    <span class="ls-slider__value">{{ modelValue }}{{ unit }}</span>
  </div>
</template>

<style scoped>
.ls-slider {
  display: flex;
  align-items: center;
  gap: var(--space-regular);
  width: 100%;
}
.ls-slider--disabled { opacity: .45; }

.ls-slider__input {
  flex: 1;
  min-width: 0;
  height: 1.25rem;
  margin: 0;
  background: transparent;
  appearance: none;
  cursor: pointer;
}

/* 轨道分两段：已选区用状态色，未选区用描边色 */
.ls-slider__input::-webkit-slider-runnable-track {
  height: .375rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-slider__input::-moz-range-track {
  height: .375rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}

/* 拇指直径取轨道两倍，视觉上压住轨道端点 */
.ls-slider__input::-webkit-slider-thumb {
  appearance: none;
  width: .75rem;
  height: .75rem;
  margin-top: calc(-0.1875rem - 1px);
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}
.ls-slider__input::-moz-range-thumb {
  width: .75rem;
  height: .75rem;
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}

.ls-slider__value {
  flex: none;
  min-width: 3.5rem;
  text-align: right;
  font-size: 13px;
  font-weight: 600;
  color: var(--heading);
  font-variant-numeric: tabular-nums;
}
</style>
