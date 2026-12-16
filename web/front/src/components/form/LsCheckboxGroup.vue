<script setup lang="ts">
/**
 * LsCheckboxGroup · 多选组
 * 多条件筛选、权限勾选。
 */
export interface LsCheckboxOption {
  value: string | number
  label: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: Array<string | number>
  options: LsCheckboxOption[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: Array<string | number>): void
  (e: 'change', v: Array<string | number>): void
}>()

function has(v: string | number) { return props.modelValue.includes(v) }
function toggle(opt: LsCheckboxOption) {
  if (opt.disabled || props.disabled) return
  const next = has(opt.value)
    ? props.modelValue.filter(v => v !== opt.value)
    : [...props.modelValue, opt.value]
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <div class="ls-check-group" :class="{ 'ls-check-group--disabled': disabled }">
    <label
      v-for="opt in options"
      :key="opt.value"
      class="ls-check-group__row"
      :class="{ 'ls-check-group__row--disabled': opt.disabled }"
    >
      <input
        class="ls-check-group__native"
        type="checkbox"
        :checked="has(opt.value)"
        :disabled="opt.disabled || disabled"
        @change="toggle(opt)"
      >
      <i class="ls-check-group__box" :class="{ 'ls-check-group__box--on': has(opt.value) }">✓</i>
      <span class="ls-check-group__label">{{ opt.label }}</span>
    </label>
  </div>
</template>

<style scoped>
.ls-check-group {
  margin: 10px 0;
  display: flex;
  flex-direction: column;
  gap: 6px;
}
.ls-check-group--disabled { opacity: .6; pointer-events: none; }

.ls-check-group__row {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  user-select: none;
}
.ls-check-group__row--disabled { opacity: .4; pointer-events: none; }

.ls-check-group__native {
  position: absolute;
  opacity: 0;
  width: 0;
  height: 0;
}

.ls-check-group__box {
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
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-check-group__box--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}

.ls-check-group__label {
  font-size: 13.5px;
  color: var(--text);
  transition: color .35s ease;
}
</style>