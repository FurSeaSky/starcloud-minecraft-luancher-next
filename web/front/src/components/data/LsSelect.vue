<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsSelect · 下拉列表
 * 单选下拉；面板颜色跟随卡片令牌，选中强调继承 --side。
 */
export interface LsSelectOption {
  value: string | number
  label: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  options?: LsSelectOption[]
  placeholder?: string
  disabled?: boolean
}>(), { options: () => [], placeholder: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const current = computed(() =>
  props.options.find(o => o.value === props.modelValue),
)

function toggle() {
  if (!props.disabled) open.value = !open.value
}
function choose(opt: LsSelectOption) {
  if (opt.disabled) return
  emit('update:modelValue', opt.value)
  emit('change', opt.value)
  open.value = false
}
function onDocClick(e: MouseEvent) {
  if (root.value && !root.value.contains(e.target as Node)) open.value = false
}
function onKey(e: KeyboardEvent) {
  if (e.key === 'Escape') open.value = false
}

onMounted(() => {
  document.addEventListener('click', onDocClick)
  document.addEventListener('keydown', onKey)
})
onBeforeUnmount(() => {
  document.removeEventListener('click', onDocClick)
  document.removeEventListener('keydown', onKey)
})
</script>

<template>
  <div ref="root" class="ls-select" :class="{ 'ls-select--open': open }">
    <button
      class="ls-select__control"
      type="button"
      :disabled="disabled"
      @click="toggle"
    >
      <span :class="current ? 'ls-select__text' : 'ls-select__ph'">
        {{ current ? current.label : placeholder }}
      </span>
      <i class="ls-select__arrow" :class="{ 'ls-select__arrow--open': open }" />
    </button>

    <Transition name="ls-select-drop">
      <ul v-if="open" class="ls-select__panel" role="listbox">
        <li
          v-for="opt in options"
          :key="opt.value"
          class="ls-select__opt"
          :class="{
            'ls-select__opt--active': opt.value === modelValue,
            'ls-select__opt--disabled': opt.disabled,
          }"
          role="option"
          :aria-selected="opt.value === modelValue"
          @click="choose(opt)"
        >
          {{ opt.label }}
          <i v-if="opt.value === modelValue" class="ls-select__check">✓</i>
        </li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-select {
  position: relative;
  display: inline-block;
  min-width: 200px;
  margin: 10px 0;
}

.ls-select__control {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  cursor: pointer;
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-select__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-select__control:disabled { opacity: .5; cursor: not-allowed; }

.ls-select__text { font-weight: 600; }
.ls-select__ph { color: var(--muted); opacity: .6; }

.ls-select__arrow {
  width: 7px; height: 7px;
  border-right: 1.5px solid var(--muted);
  border-bottom: 1.5px solid var(--muted);
  transform: rotate(45deg) translateY(-2px);
  transition: transform .2s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-select__arrow--open { transform: rotate(225deg) translateY(-1px); }

.ls-select__panel {
  position: absolute;
  top: calc(100% + 6px);
  left: 0; right: 0;
  z-index: 100;
  margin: 0;
  padding: 6px;
  list-style: none;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
  max-height: 260px;
  overflow-y: auto;
  transition: background var(--motion-switch-fade, .15s) ease;
}

.ls-select__opt {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 8px;
  padding: 9px 12px;
  border-radius: 3px;
  font-size: 13px;
  color: var(--text);
  cursor: pointer;
  transition: background .15s ease, color .2s ease;
}
.ls-select__opt:hover { background: var(--bg-deep); }
.ls-select__opt--active {
  background: var(--side, var(--core));
  color: var(--on-side);
}
.ls-select__opt--disabled { opacity: .4; pointer-events: none; }
.ls-select__check { font-size: 11px; font-style: normal; font-weight: 700; }

.ls-select-drop-enter-active,
.ls-select-drop-leave-active { transition: opacity .18s ease, transform .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1)); }
.ls-select-drop-enter-from,
.ls-select-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>
