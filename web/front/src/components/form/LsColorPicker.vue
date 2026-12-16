<script setup lang="ts">
/**
 * LsColorPicker · 取色/选色
 * 主题定制、标签配色。
 */
withDefaults(defineProps<{
  modelValue: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-cp" :class="{ 'ls-cp--disabled': disabled }">
    <label class="ls-cp__swatch" :style="{ background: modelValue }">
      <input
        class="ls-cp__native"
        type="color"
        :value="modelValue"
        :disabled="disabled"
        @input="onInput"
      >
    </label>
    <span class="ls-cp__value">{{ modelValue }}</span>
  </div>
</template>

<style scoped>
.ls-cp {
  display: inline-flex;
  align-items: center;
  gap: 10px;
  margin: 8px 0;
}
.ls-cp--disabled { opacity: .5; }

.ls-cp__swatch {
  width: 30px;
  height: 30px;
  border: 1px solid var(--border);
  border-radius: 4px;
  cursor: pointer;
  display: inline-flex;
  box-shadow: 0 1px 2px var(--shadow);
  overflow: hidden;
  transition: transform .15s ease;
}
.ls-cp__swatch:hover { transform: scale(1.06); }

.ls-cp__native {
  width: 0;
  height: 0;
  opacity: 0;
  display: block;
}

.ls-cp__value {
  font-size: 12.5px;
  font-weight: 600;
  font-variant-numeric: tabular-nums;
  color: var(--text);
  text-transform: uppercase;
  transition: color .35s ease;
}
</style>