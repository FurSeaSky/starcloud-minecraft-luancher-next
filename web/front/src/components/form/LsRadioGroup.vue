<script setup lang="ts">
/**
 * LsRadioGroup · 单选组
 * 互斥选项集合。
 */
export interface LsRadioOption {
  value: string | number
  label: string
  desc?: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  options: LsRadioOption[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

function choose(opt: LsRadioOption) {
  if (opt.disabled || props.disabled) return
  emit('update:modelValue', opt.value)
  emit('change', opt.value)
}
</script>

<template>
  <div class="ls-radio-group" :class="{ 'ls-radio-group--disabled': disabled }" role="radiogroup">
    <label
      v-for="opt in options"
      :key="opt.value"
      class="ls-radio-group__row"
      :class="{ 'ls-radio-group__row--disabled': opt.disabled }"
    >
      <input
        class="ls-radio-group__native"
        type="radio"
        :checked="opt.value === modelValue"
        :disabled="opt.disabled || disabled"
        @change="choose(opt)"
      >
      <i class="ls-radio-group__dot" :class="{ 'ls-radio-group__dot--on': opt.value === modelValue }" />
      <span class="ls-radio-group__main">
        <span class="ls-radio-group__label">{{ opt.label }}</span>
        <span v-if="opt.desc" class="ls-radio-group__desc">{{ opt.desc }}</span>
      </span>
    </label>
  </div>
</template>

<style scoped>
.ls-radio-group {
  margin: 10px 0;
  display: flex;
  flex-direction: column;
  gap: 6px;
}
.ls-radio-group--disabled { opacity: .6; pointer-events: none; }

.ls-radio-group__row {
  display: flex;
  align-items: flex-start;
  gap: 8px;
  cursor: pointer;
  user-select: none;
}
.ls-radio-group__row--disabled { opacity: .4; pointer-events: none; }

.ls-radio-group__native {
  position: absolute;
  opacity: 0;
  width: 0;
  height: 0;
}

.ls-radio-group__dot {
  flex-shrink: 0;
  width: 16px;
  height: 16px;
  margin-top: 1px;
  border: 1.5px solid var(--border);
  border-radius: 50%;
  position: relative;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-radio-group__dot::after {
  content: '';
  position: absolute;
  inset: 3px;
  border-radius: 50%;
  background: transparent;
  transition: background .18s ease;
}
.ls-radio-group__dot--on { border-color: var(--side, var(--core)); }
.ls-radio-group__dot--on::after { background: var(--side, var(--core)); }

.ls-radio-group__main { display: flex; flex-direction: column; gap: 2px; }
.ls-radio-group__label {
  font-size: 13.5px;
  color: var(--text);
  transition: color .35s ease;
}
.ls-radio-group__desc {
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}
</style>