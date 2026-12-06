<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsSliderWithLabel · 滑块 + 刻度标签组合
 * 带标签的取值选择。
 */
const props = withDefaults(defineProps<{
  modelValue?: number
  min?: number
  max?: number
  step?: number
  disabled?: boolean
  /** 标签文案，可用 {value} 占位 */
  format?: string
}>(), { modelValue: 0, min: 0, max: 100, step: 1, disabled: false, format: '{value}' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
}>()

const label = computed(() => props.format.replace('{value}', String(props.modelValue)))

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
  <div class="ls-sl-lbl" :class="{ 'ls-sl-lbl--disabled': disabled }">
    <div class="ls-sl-lbl__row">
      <input
        class="ls-sl-lbl__input"
        type="range"
        :min="min"
        :max="max"
        :step="step"
        :value="modelValue"
        :disabled="disabled"
        :style="{ '--fill': `${fillPercent}%` }"
        @input="onInput"
      >
      <span class="ls-sl-lbl__value">{{ label }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-sl-lbl { width: 100%; margin: 12px 0; }
.ls-sl-lbl--disabled { opacity: .45; }

.ls-sl-lbl__row {
  display: flex;
  align-items: center;
  gap: var(--space-regular);
}

.ls-sl-lbl__input {
  flex: 1;
  min-width: 0;
  height: 1.25rem;
  margin: 0;
  background: transparent;
  appearance: none;
  cursor: pointer;
}
.ls-sl-lbl__input::-webkit-slider-runnable-track {
  height: .375rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-sl-lbl__input::-moz-range-track {
  height: .375rem;
  border-radius: 999px;
  background: linear-gradient(
    to right,
    var(--side, var(--core)) 0 var(--fill),
    var(--bg-deep) var(--fill) 100%
  );
  border: 1px solid var(--border);
}
.ls-sl-lbl__input::-webkit-slider-thumb {
  appearance: none;
  width: .75rem;
  height: .75rem;
  margin-top: calc(-0.1875rem - 1px);
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}
.ls-sl-lbl__input::-moz-range-thumb {
  width: .75rem;
  height: .75rem;
  border-radius: 50%;
  border: 1px solid var(--border);
  background: var(--card);
  box-shadow: 0 1px 2px var(--shadow);
}

.ls-sl-lbl__value {
  flex: none;
  min-width: 3.5rem;
  text-align: right;
  font-size: 13px;
  font-weight: 600;
  color: var(--heading);
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
</style>