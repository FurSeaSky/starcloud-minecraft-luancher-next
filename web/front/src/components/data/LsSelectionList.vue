<script setup lang="ts">
/**
 * LsSelectionList · 选择列表
 * 多选列表；勾选框强调继承 --side。
 */
export interface LsSelectionOption {
  value: string | number
  label: string
  desc?: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  options: LsSelectionOption[]
  modelValue: Array<string | number>
  disabled?: boolean
}>(), { modelValue: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: Array<string | number>): void
  (e: 'change', v: Array<string | number>): void
}>()

function checked(value: string | number) {
  return props.modelValue.includes(value)
}
function toggle(opt: LsSelectionOption) {
  if (opt.disabled || props.disabled) return
  const next = checked(opt.value)
    ? props.modelValue.filter(v => v !== opt.value)
    : [...props.modelValue, opt.value]
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <div class="ls-sel" :class="{ 'ls-sel--disabled': disabled }">
    <div
      v-for="opt in options"
      :key="opt.value"
      class="ls-sel__row"
      :class="{ 'ls-sel__row--disabled': opt.disabled }"
      role="checkbox"
      :aria-checked="checked(opt.value)"
      tabindex="0"
      @click="toggle(opt)"
      @keydown.space.prevent="toggle(opt)"
      @keydown.enter.prevent="toggle(opt)"
    >
      <i class="ls-sel__box" :class="{ 'ls-sel__box--on': checked(opt.value) }">✓</i>
      <div class="ls-sel__main">
        <p class="ls-sel__label">{{ opt.label }}</p>
        <p v-if="opt.desc" class="ls-sel__desc">{{ opt.desc }}</p>
      </div>
    </div>
  </div>
</template>

<style scoped>
.ls-sel {
  margin: 10px 0;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 4px;
  overflow: hidden;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}
.ls-sel--disabled { opacity: .55; pointer-events: none; }

.ls-sel__row {
  display: flex;
  align-items: flex-start;
  gap: 11px;
  padding: 12px 16px;
  cursor: pointer;
  user-select: none;
  transition: background .15s ease;
}
.ls-sel__row:hover { background: var(--bg-deep); }
.ls-sel__row + .ls-sel__row { border-top: 1px solid var(--border); }
.ls-sel__row--disabled { opacity: .4; pointer-events: none; }

.ls-sel__box {
  flex-shrink: 0;
  width: 16px; height: 16px;
  margin-top: 2px;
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
.ls-sel__box--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}

.ls-sel__main { flex: 1; min-width: 0; }
.ls-sel__label {
  margin: 0;
  font-size: 13.5px;
  font-weight: 600;
  color: var(--text);
  transition: color .35s ease;
}
.ls-sel__desc {
  margin: 2px 0 0;
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}
</style>
