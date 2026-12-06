<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsGradientPicker · 渐变色选择
 * 背景、主题渐变配置；两色 + 角度。
 */
export interface LsGradient {
  from: string
  to: string
  angle?: number
}

const props = withDefaults(defineProps<{
  modelValue: LsGradient
  presets?: Array<{ from: string; to: string }>
  disabled?: boolean
}>(), {
  presets: () => [
    { from: '#4A5A6A', to: '#8A6E72' },
    { from: '#3A4854', to: '#8FA2B4' },
    { from: '#B8A05A', to: '#8A5A1E' },
    { from: '#3D6B4A', to: '#8A3A3A' },
  ],
  disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: LsGradient): void
  (e: 'change', v: LsGradient): void
}>()

const css = computed(() => {
  const angle = props.modelValue.angle ?? 135
  return `linear-gradient(${angle}deg, ${props.modelValue.from}, ${props.modelValue.to})`
})

function set(partial: Partial<LsGradient>) {
  const next = { ...props.modelValue, ...partial }
  emit('update:modelValue', next)
  emit('change', next)
}
function pickColor(key: 'from' | 'to', v: string) {
  set({ [key]: v })
}
function onAngle(ev: Event) {
  set({ angle: Number((ev.target as HTMLInputElement).value) })
}
</script>

<template>
  <div class="ls-grad" :class="{ 'ls-grad--disabled': disabled }">
    <div class="ls-grad__preview" :style="{ background: css }" />
    <div class="ls-grad__presets">
      <button
        v-for="(p, i) in presets"
        :key="i"
        class="ls-grad__preset"
        type="button"
        :style="{ background: `linear-gradient(135deg, ${p.from}, ${p.to})` }"
        :disabled="disabled"
        @click="set({ from: p.from, to: p.to })"
      />
    </div>
    <div class="ls-grad__controls">
      <label class="ls-grad__control">
        <span class="ls-grad__name">起</span>
        <input class="ls-grad__color" type="color" :value="modelValue.from" :disabled="disabled" @input="pickColor('from', ($event.target as HTMLInputElement).value)">
      </label>
      <label class="ls-grad__control">
        <span class="ls-grad__name">止</span>
        <input class="ls-grad__color" type="color" :value="modelValue.to" :disabled="disabled" @input="pickColor('to', ($event.target as HTMLInputElement).value)">
      </label>
      <input class="ls-grad__angle" type="range" min="0" max="360" step="1" :value="modelValue.angle ?? 135" :disabled="disabled" @input="onAngle">
      <span class="ls-grad__deg">{{ modelValue.angle ?? 135 }}°</span>
    </div>
  </div>
</template>

<style scoped>
.ls-grad { margin: 12px 0; display: flex; flex-direction: column; gap: 10px; }
.ls-grad--disabled { opacity: .55; pointer-events: none; }

.ls-grad__preview {
  height: 56px;
  border-radius: 4px;
  border: 1px solid var(--border);
}

.ls-grad__presets {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}
.ls-grad__preset {
  width: 34px;
  height: 26px;
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 0;
  cursor: pointer;
  transition: transform .15s ease;
}
.ls-grad__preset:hover:not(:disabled) { transform: scale(1.08); }

.ls-grad__controls {
  display: flex;
  align-items: center;
  gap: 12px;
  flex-wrap: wrap;
}
.ls-grad__control {
  display: inline-flex;
  align-items: center;
  gap: 6px;
}
.ls-grad__name {
  font-size: 11px;
  font-weight: 600;
  color: var(--muted);
}
.ls-grad__color {
  width: 26px;
  height: 26px;
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 0;
  background: transparent;
  cursor: pointer;
}
.ls-grad__angle {
  flex: 1;
  min-width: 80px;
  accent-color: var(--side, var(--core));
}
.ls-grad__deg {
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  font-variant-numeric: tabular-nums;
  min-width: 32px;
}
</style>