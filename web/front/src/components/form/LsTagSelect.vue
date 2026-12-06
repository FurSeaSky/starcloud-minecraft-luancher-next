<script setup lang="ts">
/**
 * LsTagSelect · 标签化多选
 * 兴趣、技能选择；标签形态的多选。
 */
export interface LsTagOption {
  value: string | number
  label: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: Array<string | number>
  options: LsTagOption[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: Array<string | number>): void
  (e: 'change', v: Array<string | number>): void
}>()

function has(v: string | number) { return props.modelValue.includes(v) }
function toggle(opt: LsTagOption) {
  if (opt.disabled || props.disabled) return
  const next = has(opt.value)
    ? props.modelValue.filter(v => v !== opt.value)
    : [...props.modelValue, opt.value]
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <div class="ls-tag-sel" :class="{ 'ls-tag-sel--disabled': disabled }">
    <button
      v-for="opt in options"
      :key="opt.value"
      class="ls-tag-sel__tag"
      :class="{ 'ls-tag-sel__tag--on': has(opt.value) }"
      type="button"
      :disabled="opt.disabled || disabled"
      @click="toggle(opt)"
    >
      {{ opt.label }}
    </button>
  </div>
</template>

<style scoped>
.ls-tag-sel {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin: 10px 0;
}
.ls-tag-sel--disabled { opacity: .55; pointer-events: none; }

.ls-tag-sel__tag {
  font-family: inherit;
  font-size: 12.5px;
  font-weight: 600;
  padding: 6px 16px;
  border-radius: 999px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--side-text, var(--text));
  cursor: pointer;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-tag-sel__tag:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-tag-sel__tag:disabled { opacity: .4; cursor: not-allowed; }
.ls-tag-sel__tag--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}
</style>