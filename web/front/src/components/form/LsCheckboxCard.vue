<script setup lang="ts">
/**
 * LsCheckboxCard · 卡片式多选
 * 多选配置项。
 */
export interface LsCheckboxCardOption {
  value: string | number
  label: string
  desc?: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: Array<string | number>
  options: LsCheckboxCardOption[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: Array<string | number>): void
  (e: 'change', v: Array<string | number>): void
}>()

function has(v: string | number) { return props.modelValue.includes(v) }
function toggle(opt: LsCheckboxCardOption) {
  if (opt.disabled || props.disabled) return
  const next = has(opt.value)
    ? props.modelValue.filter(v => v !== opt.value)
    : [...props.modelValue, opt.value]
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <div class="ls-check-card" :class="{ 'ls-check-card--disabled': disabled }">
    <button
      v-for="opt in options"
      :key="opt.value"
      class="ls-check-card__cell"
      :class="{ 'ls-check-card__cell--on': has(opt.value), 'ls-check-card__cell--disabled': opt.disabled }"
      type="button"
      :disabled="opt.disabled || disabled"
      @click="toggle(opt)"
    >
      <i class="ls-check-card__box" :class="{ 'ls-check-card__box--on': has(opt.value) }">✓</i>
      <div class="ls-check-card__main">
        <span class="ls-check-card__label">{{ opt.label }}</span>
        <span v-if="opt.desc" class="ls-check-card__desc">{{ opt.desc }}</span>
      </div>
    </button>
  </div>
</template>

<style scoped>
.ls-check-card {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(11rem, 1fr));
  gap: var(--space-regular);
  margin: 10px 0;
}
.ls-check-card--disabled { opacity: .6; pointer-events: none; }

.ls-check-card__cell {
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
.ls-check-card__cell:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-check-card__cell--on {
  border-color: var(--side, var(--core));
  box-shadow: 0 0 0 1px var(--side, var(--core)) inset;
}
.ls-check-card__cell--disabled { opacity: .4; pointer-events: none; }

.ls-check-card__box {
  flex-shrink: 0;
  width: 16px;
  height: 16px;
  margin-top: 1px;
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
.ls-check-card__box--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}

.ls-check-card__main { flex: 1; min-width: 0; display: flex; flex-direction: column; gap: 3px; }
.ls-check-card__label {
  font-size: 13.5px;
  font-weight: 600;
  color: var(--text);
  transition: color .35s ease;
}
.ls-check-card__desc {
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}
</style>