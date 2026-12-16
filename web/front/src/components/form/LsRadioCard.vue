<script setup lang="ts">
/**
 * LsRadioCard · 卡片式单选
 * 套餐选择、模板选择。
 */
export interface LsRadioCardOption {
  value: string | number
  label: string
  desc?: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  options: LsRadioCardOption[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

function choose(opt: LsRadioCardOption) {
  if (opt.disabled || props.disabled) return
  emit('update:modelValue', opt.value)
  emit('change', opt.value)
}
</script>

<template>
  <div class="ls-radio-card" :class="{ 'ls-radio-card--disabled': disabled }" role="radiogroup">
    <button
      v-for="opt in options"
      :key="opt.value"
      class="ls-radio-card__cell"
      :class="{ 'ls-radio-card__cell--on': opt.value === modelValue, 'ls-radio-card__cell--disabled': opt.disabled }"
      type="button"
      :disabled="opt.disabled || disabled"
      @click="choose(opt)"
    >
      <i class="ls-radio-card__dot" :class="{ 'ls-radio-card__dot--on': opt.value === modelValue }" />
      <span class="ls-radio-card__main">
        <span class="ls-radio-card__label">{{ opt.label }}</span>
        <span v-if="opt.desc" class="ls-radio-card__desc">{{ opt.desc }}</span>
      </span>
    </button>
  </div>
</template>

<style scoped>
.ls-radio-card {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(11rem, 1fr));
  gap: var(--space-regular);
  margin: 10px 0;
}
.ls-radio-card--disabled { opacity: .6; pointer-events: none; }

.ls-radio-card__cell {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  padding: 14px;
  border-radius: 4px;
  border: 1px solid var(--border);
  background: var(--card);
  text-align: left;
  font-family: inherit;
  cursor: pointer;
  transition: border-color .2s ease, background var(--motion-switch-fade, .15s) ease, box-shadow .2s ease;
}
.ls-radio-card__cell:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-radio-card__cell--on {
  border-color: var(--side, var(--core));
  box-shadow: 0 0 0 1px var(--side, var(--core)) inset;
}
.ls-radio-card__cell--disabled { opacity: .4; pointer-events: none; }

.ls-radio-card__dot {
  flex-shrink: 0;
  width: 16px;
  height: 16px;
  margin-top: 1px;
  border: 1.5px solid var(--border);
  border-radius: 50%;
  position: relative;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-radio-card__dot::after {
  content: '';
  position: absolute;
  inset: 3px;
  border-radius: 50%;
  background: transparent;
  transition: background .18s ease;
}
.ls-radio-card__dot--on { border-color: var(--side, var(--core)); }
.ls-radio-card__dot--on::after { background: var(--side, var(--core)); }

.ls-radio-card__main { flex: 1; min-width: 0; display: flex; flex-direction: column; gap: 3px; }
.ls-radio-card__label {
  font-size: 13.5px;
  font-weight: 600;
  color: var(--text);
  transition: color .35s ease;
}
.ls-radio-card__desc {
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}
</style>