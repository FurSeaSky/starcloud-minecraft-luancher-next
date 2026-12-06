<script setup lang="ts">
/**
 * LsToggleButton · 按下态切换按钮
 * 工具栏状态切换（加粗/斜体等）。
 */
withDefaults(defineProps<{
  modelValue: boolean
  disabled?: boolean
  label?: string
}>(), { disabled: false, label: '' })

const emit = defineEmits<{ (e: 'update:modelValue', v: boolean): void }>()
</script>

<template>
  <button
    class="ls-tb"
    :class="{ 'ls-tb--on': modelValue }"
    type="button"
    :disabled="disabled"
    :aria-pressed="modelValue"
    :aria-label="label || undefined"
    @click="emit('update:modelValue', !modelValue)"
  >
    <slot />
  </button>
</template>

<style scoped>
.ls-tb {
  display: inline-flex; align-items: center; justify-content: center;
  width: 32px; height: 32px; font-family: inherit; font-size: 15px;
  border: 1px solid var(--border); border-radius: 3px; background: transparent;
  color: var(--muted); cursor: pointer;
  transition: background .15s ease, color .15s ease, border-color .15s ease;
}
.ls-tb:disabled { opacity: .45; cursor: not-allowed; }
.ls-tb:hover:not(:disabled) { color: var(--text); border-color: var(--side, var(--core)); }
.ls-tb--on { background: var(--side, var(--core)); border-color: var(--side, var(--core)); color: var(--on-side); }
</style>