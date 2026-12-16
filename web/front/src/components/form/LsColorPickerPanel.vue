<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsColorPickerPanel · 内嵌调色面板
 * 内嵌于弹层/侧栏；预设色板 + 原生取色。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  presets?: string[]
}>(), {
  presets: () => [
    '#4A5A6A', '#6E6878', '#8A6E72', '#B8A05A',
    '#3D6B4A', '#8A5A1E', '#8A3A3A', '#3A4854',
    '#8FA2B4', '#C4A6AA', '#C4A96A', '#D2D0D8',
  ],
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const recent = computed(() => props.modelValue)

function pick(v: string) {
  emit('update:modelValue', v)
  emit('change', v)
}
function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-cp-panel">
    <div class="ls-cp-panel__grid">
      <button
        v-for="c in presets"
        :key="c"
        class="ls-cp-panel__cell"
        :class="{ 'ls-cp-panel__cell--on': c === recent }"
        type="button"
        :style="{ background: c }"
        :aria-label="c"
        @click="pick(c)"
      />
    </div>
    <div class="ls-cp-panel__custom">
      <label class="ls-cp-panel__swatch" :style="{ background: modelValue }">
        <input class="ls-cp-panel__native" type="color" :value="modelValue" @input="onInput">
      </label>
      <span class="ls-cp-panel__hex">{{ modelValue }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-cp-panel {
  display: inline-flex;
  flex-direction: column;
  gap: 12px;
  padding: 14px;
  border: 1px solid var(--border);
  border-radius: 4px;
  background: var(--card);
  box-shadow: 0 8px 28px var(--shadow);
}

.ls-cp-panel__grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 6px;
}

.ls-cp-panel__cell {
  width: 26px;
  height: 26px;
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 0;
  cursor: pointer;
  transition: transform .15s ease, box-shadow .2s ease;
}
.ls-cp-panel__cell:hover { transform: scale(1.1); }
.ls-cp-panel__cell--on {
  box-shadow: 0 0 0 2px var(--card), 0 0 0 4px var(--side, var(--core));
}

.ls-cp-panel__custom {
  display: flex;
  align-items: center;
  gap: 10px;
  padding-top: 10px;
  border-top: 1px solid var(--border);
}
.ls-cp-panel__swatch {
  width: 30px;
  height: 30px;
  border: 1px solid var(--border);
  border-radius: 4px;
  cursor: pointer;
  display: inline-flex;
  overflow: hidden;
}
.ls-cp-panel__native {
  width: 0;
  height: 0;
  opacity: 0;
  display: block;
}
.ls-cp-panel__hex {
  font-size: 12.5px;
  font-weight: 600;
  font-variant-numeric: tabular-nums;
  color: var(--text);
  text-transform: uppercase;
  transition: color .35s ease;
}
</style>