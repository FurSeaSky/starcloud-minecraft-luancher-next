<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsListbox · 可键盘导航的选项列表
 * 自定义下拉、命令面板。
 */
export interface LsListboxOption {
  value: string | number
  label: string
  desc?: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  options?: LsListboxOption[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

const active = ref(0)

function onKey(e: KeyboardEvent) {
  if (props.disabled) return
  if (e.key === 'ArrowDown') {
    e.preventDefault()
    active.value = Math.min(props.options.length - 1, active.value + 1)
  } else if (e.key === 'ArrowUp') {
    e.preventDefault()
    active.value = Math.max(0, active.value - 1)
  } else if (e.key === 'Enter' || e.key === ' ') {
    const o = props.options[active.value]
    if (o && !o.disabled) {
      emit('update:modelValue', o.value)
      emit('change', o.value)
    }
  }
}
function pick(o: LsListboxOption) {
  if (o.disabled) return
  emit('update:modelValue', o.value)
  emit('change', o.value)
}
</script>

<template>
  <ul class="ls-lb" role="listbox" tabindex="0" @keydown="onKey">
    <li
      v-for="(o, i) in options"
      :key="o.value"
      class="ls-lb__opt"
      :class="{
        'ls-lb__opt--on': o.value === modelValue,
        'ls-lb__opt--active': i === active,
        'ls-lb__opt--disabled': o.disabled,
      }"
      role="option"
      :aria-selected="o.value === modelValue"
      @mouseenter="active = i"
      @click="pick(o)"
    >
      <span class="ls-lb__label">{{ o.label }}</span>
      <span v-if="o.desc" class="ls-lb__desc">{{ o.desc }}</span>
      <i v-if="o.value === modelValue" class="ls-lb__check">✓</i>
    </li>
  </ul>
</template>

<style scoped>
.ls-lb {
  margin: 10px 0; padding: 6px; list-style: none; max-width: 340px;
  border: 1px solid var(--border); border-radius: 4px; background: var(--card);
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-lb:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-lb__opt {
  display: flex; align-items: center; gap: 10px; padding: 9px 12px; border-radius: 3px;
  font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease;
}
.ls-lb__opt--active, .ls-lb__opt:hover { background: var(--bg-deep); }
.ls-lb__opt--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-lb__opt--disabled { opacity: .4; pointer-events: none; }
.ls-lb__label { flex: 1; font-weight: 600; }
.ls-lb__desc { font-size: 11.5px; color: var(--muted); }
.ls-lb__opt--on .ls-lb__desc { color: var(--on-side); opacity: .8; }
.ls-lb__check { font-size: 11px; font-style: normal; font-weight: 700; }
</style>