<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsScaleSlider · 刻度尺式滑动选值
 * 需精确刻度感知的取值。
 */
const props = withDefaults(defineProps<{
  modelValue?: number
  min?: number
  max?: number
  step?: number
  disabled?: boolean
}>(), { modelValue: 0, min: 0, max: 100, step: 10, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'change', v: number): void
}>()

const ticks = computed(() => {
  const arr: number[] = []
  for (let v = props.min; v <= props.max; v += props.step) arr.push(v)
  if (arr[arr.length - 1] !== props.max) arr.push(props.max)
  return arr
})

const fillPercent = computed(() => {
  const span = props.max - props.min
  if (span <= 0) return 0
  return ((props.modelValue - props.min) / span) * 100
})

function onInput(ev: Event) {
  emit('update:modelValue', Number((ev.target as HTMLInputElement).value))
}
</script>

<template>
  <div class="ls-scale" :class="{ 'ls-scale--disabled': disabled }">
    <input
      class="ls-scale__input"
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
    <div class="ls-scale__ticks">
      <span v-for="t in ticks" :key="t" class="ls-scale__tick" :style="{ left: `${((t - min) / (max - min)) * 100}%` }">
        {{ t }}
      </span>
    </div>
  </div>
</template>

<style scoped>
.ls-scale { width: 100%; margin: 12px 0; padding-bottom: 18px; }
.ls-scale--disabled { opacity: .45; }

.ls-scale__input {
  width: 100%;
  height: 1.25rem;
  margin: 0;
  background: transparent;
  appearance: none;
  cursor: pointer;
  display: block;
}
.ls-scale__input::-webkit-slider-runnable-track {
  height: .5rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-scale__input::-moz-range-track {
  height: .5rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-scale__input::-webkit-slider-thumb {
  appearance: none;
  width: .8rem;
  height: .8rem;
  margin-top: calc(-0.25rem - 1px);
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}
.ls-scale__input::-moz-range-thumb {
  width: .8rem;
  height: .8rem;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}

.ls-scale__ticks {
  position: relative;
  height: 14px;
  margin-top: 4px;
}
.ls-scale__tick {
  position: absolute;
  transform: translateX(-50%);
  font-size: 10px;
  color: var(--muted);
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
</style>