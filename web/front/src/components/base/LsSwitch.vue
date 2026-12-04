<script setup lang="ts">
/**
 * LsSwitch · 开关
 * 布尔型设置的唯一控件：二态，不承载第三个值（不确定/继承用 LsSelect）。
 */
const props = withDefaults(defineProps<{
  modelValue?: boolean
  disabled?: boolean
  label?: string
}>(), { modelValue: false, disabled: false, label: '' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
  (e: 'change', v: boolean): void
}>()

function toggle() {
  if (props.disabled) return
  const next = !props.modelValue
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <button
    class="ls-switch"
    :class="{ 'ls-switch--on': modelValue }"
    type="button"
    role="switch"
    :aria-checked="modelValue"
    :aria-label="label || undefined"
    :disabled="disabled"
    @click="toggle"
  >
    <span class="ls-switch__knob" />
  </button>
</template>

<style scoped>
.ls-switch {
  position: relative;
  flex: none;
  width: 2.5rem;
  height: 1.375rem;
  padding: 0;
  border: 1px solid var(--border);
  border-radius: 999px;
  background: var(--bg-deep);
  cursor: pointer;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}
.ls-switch:disabled { opacity: .45; cursor: not-allowed; }

.ls-switch--on {
  background: var(--side, var(--core));
  border-color: transparent;
}

.ls-switch__knob {
  position: absolute;
  top: 50%;
  left: .1875rem;
  width: .9375rem;
  height: .9375rem;
  border-radius: 50%;
  background: var(--card);
  transform: translateY(-50%);
  transition: left var(--motion-switch-fade, .15s) var(--motion-ease, ease);
}
.ls-switch--on .ls-switch__knob { left: calc(100% - .9375rem - .1875rem); }
</style>
