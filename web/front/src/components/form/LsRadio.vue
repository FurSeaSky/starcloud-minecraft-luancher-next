<script setup lang="ts">
/**
 * LsRadio · 单选
 * 2~5 个互斥选项。
 */
withDefaults(defineProps<{
  modelValue: boolean
  label?: string
  disabled?: boolean
}>(), { label: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
  (e: 'change', v: boolean): void
}>()
</script>

<template>
  <label class="ls-radio" :class="{ 'ls-radio--disabled': disabled }">
    <input
      class="ls-radio__native"
      type="radio"
      :checked="modelValue"
      :disabled="disabled"
      @change="emit('update:modelValue', true); emit('change', true)"
    >
    <i class="ls-radio__dot" :class="{ 'ls-radio__dot--on': modelValue }" />
    <span v-if="label" class="ls-radio__label">{{ label }}</span>
  </label>
</template>

<style scoped>
.ls-radio {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  user-select: none;
  margin: 6px 0;
}
.ls-radio--disabled { opacity: .5; cursor: not-allowed; }

.ls-radio__native {
  position: absolute;
  opacity: 0;
  width: 0;
  height: 0;
}

.ls-radio__dot {
  flex-shrink: 0;
  width: 16px;
  height: 16px;
  border: 1.5px solid var(--border);
  border-radius: 50%;
  position: relative;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-radio__dot::after {
  content: '';
  position: absolute;
  inset: 3px;
  border-radius: 50%;
  background: transparent;
  transition: background .18s ease;
}
.ls-radio__dot--on {
  border-color: var(--side, var(--core));
}
.ls-radio__dot--on::after { background: var(--side, var(--core)); }

.ls-radio__label {
  font-size: 13.5px;
  color: var(--text);
  transition: color .35s ease;
}
</style>