<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsRangeSlider · 双滑块区间
 * 价格区间、评分区间等双端取值。
 */
const props = withDefaults(defineProps<{
  modelValue: [number, number]
  min?: number
  max?: number
  step?: number
  disabled?: boolean
}>(), { min: 0, max: 100, step: 1, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: [number, number]): void
  (e: 'change', v: [number, number]): void
}>()

const low = computed(() => Math.min(props.modelValue[0], props.modelValue[1]))
const high = computed(() => Math.max(props.modelValue[0], props.modelValue[1]))

const lowPercent = computed(() => ((low.value - props.min) / (props.max - props.min)) * 100)
const highPercent = computed(() => ((high.value - props.min) / (props.max - props.min)) * 100)

function onLow(ev: Event) {
  const v = Number((ev.target as HTMLInputElement).value)
  const next: [number, number] = [Math.min(v, high.value), high.value]
  emit('update:modelValue', next)
}
function onHigh(ev: Event) {
  const v = Number((ev.target as HTMLInputElement).value)
  const next: [number, number] = [low.value, Math.max(v, low.value)]
  emit('update:modelValue', next)
}
function onChange() {
  emit('change', [low.value, high.value])
}
</script>

<template>
  <div class="ls-range" :class="{ 'ls-range--disabled': disabled }">
    <div class="ls-range__track">
      <div
        class="ls-range__fill"
        :style="{ left: `${lowPercent}%`, width: `${highPercent - lowPercent}%` }"
      />
      <input
        class="ls-range__input"
        type="range"
        :min="min"
        :max="max"
        :step="step"
        :value="low"
        :disabled="disabled"
        @input="onLow"
        @change="onChange"
      >
      <input
        class="ls-range__input"
        type="range"
        :min="min"
        :max="max"
        :step="step"
        :value="high"
        :disabled="disabled"
        @input="onHigh"
        @change="onChange"
      >
    </div>
    <div class="ls-range__vals">
      <span>{{ low }}</span>
      <span>{{ high }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-range { width: 100%; margin: 12px 0; }
.ls-range--disabled { opacity: .45; }

.ls-range__track {
  position: relative;
  height: 1.25rem;
}
.ls-range__fill {
  position: absolute;
  top: 50%;
  transform: translateY(-50%);
  height: .375rem;
  border-radius: 999px;
  background: var(--side, var(--core));
}

.ls-range__input {
  position: absolute;
  inset: 0;
  width: 100%;
  height: 1.25rem;
  margin: 0;
  background: transparent;
  appearance: none;
  pointer-events: none;
}
.ls-range__input::-webkit-slider-thumb {
  appearance: none;
  pointer-events: auto;
  width: .75rem;
  height: .75rem;
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
  cursor: pointer;
}
.ls-range__input::-moz-range-thumb {
  pointer-events: auto;
  width: .75rem;
  height: .75rem;
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
  cursor: pointer;
}
.ls-range__input::-webkit-slider-runnable-track {
  height: .375rem;
  border-radius: 999px;
  background: var(--bg-deep);
  border: 1px solid var(--border);
}
.ls-range__input::-moz-range-track {
  height: .375rem;
  border-radius: 999px;
  background: var(--bg-deep);
  border: 1px solid var(--border);
}

.ls-range__vals {
  display: flex;
  justify-content: space-between;
  margin-top: 2px;
  font-size: 12px;
  font-weight: 600;
  color: var(--heading);
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
</style>