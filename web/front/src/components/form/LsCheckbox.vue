<script setup lang="ts">
/**
 * LsCheckbox · 复选框
 * 协议勾选、多条件筛选。
 */
const props = withDefaults(defineProps<{
  modelValue: boolean
  label?: string
  disabled?: boolean
  /** 不确定态 */
  indeterminate?: boolean
}>(), { label: '', disabled: false, indeterminate: false })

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
  <label class="ls-check" :class="{ 'ls-check--disabled': disabled }">
    <input
      class="ls-check__native"
      type="checkbox"
      :checked="modelValue"
      :disabled="disabled"
      @change="toggle"
    >
    <i class="ls-check__box" :class="{ 'ls-check__box--on': modelValue || indeterminate }">{{ indeterminate ? '−' : '✓' }}</i>
    <span v-if="label" class="ls-check__label">{{ label }}</span>
  </label>
</template>

<style scoped>
.ls-check {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  user-select: none;
  margin: 6px 0;
}
.ls-check--disabled { opacity: .5; cursor: not-allowed; }

.ls-check__native {
  position: absolute;
  opacity: 0;
  width: 0;
  height: 0;
}

.ls-check__box {
  flex-shrink: 0;
  width: 16px;
  height: 16px;
  border: 1.5px solid var(--border);
  border-radius: 3px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  font-style: normal;
  font-weight: 700;
  color: transparent;
  background: transparent;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-check__box--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}

.ls-check__label {
  font-size: 13.5px;
  color: var(--text);
  transition: color .35s ease;
}
</style>