<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsDatePicker · 单日期选择
 * 生日、单日排期。值格式 YYYY-MM-DD。
 */
const WEEK = ['日', '一', '二', '三', '四', '五', '六']

const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
  min?: string
  max?: string
}>(), { placeholder: '选择日期', disabled: false, min: '', max: '' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const view = ref(new Date())

function pad(n: number): string { return String(n).padStart(2, '0') }

const label = computed(() => `${view.value.getFullYear()}年${view.value.getMonth() + 1}月`)
const days = computed(() => {
  const y = view.value.getFullYear()
  const m = view.value.getMonth()
  const first = new Date(y, m, 1).getDay()
  const total = new Date(y, m + 1, 0).getDate()
  const cells: (number | null)[] = []
  for (let i = 0; i < first; i++) cells.push(null)
  for (let d = 1; d <= total; d++) cells.push(d)
  return cells
})

function disabledDay(d: number): boolean {
  const y = view.value.getFullYear()
  const m = view.value.getMonth()
  const iso = `${y}-${pad(m + 1)}-${pad(d)}`
  if (props.min && iso < props.min) return true
  if (props.max && iso > props.max) return true
  return false
}
function pick(d: number) {
  if (disabledDay(d)) return
  const y = view.value.getFullYear()
  const m = view.value.getMonth()
  const iso = `${y}-${pad(m + 1)}-${pad(d)}`
  emit('update:modelValue', iso)
  emit('change', iso)
  open.value = false
}
function shift(n: number) {
  const v = new Date(view.value)
  v.setMonth(v.getMonth() + n)
  view.value = v
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-dp">
    <button class="ls-dp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-dp__text' : 'ls-dp__ph'">{{ modelValue || placeholder }}</span>
      <i class="ls-dp__icon">▦</i>
    </button>
    <Transition name="ls-dp-drop">
      <div v-if="open" class="ls-dp__panel">
        <div class="ls-dp__head">
          <button class="ls-dp__nav" type="button" @click="shift(-1)">‹</button>
          <span class="ls-dp__label">{{ label }}</span>
          <button class="ls-dp__nav" type="button" @click="shift(1)">›</button>
        </div>
        <div class="ls-dp__grid">
          <span v-for="w in WEEK" :key="w" class="ls-dp__wd">{{ w }}</span>
          <template v-for="(d, i) in days" :key="i">
            <span v-if="d === null" class="ls-dp__cell ls-dp__cell--blank" />
            <button
              v-else
              class="ls-dp__cell"
              :class="{ 'ls-dp__cell--on': modelValue === `${view.getFullYear()}-${String(view.getMonth() + 1).padStart(2, '0')}-${String(d).padStart(2, '0')}`, 'ls-dp__cell--dis': disabledDay(d) }"
              type="button"
              :disabled="disabledDay(d)"
              @click="pick(d)"
            >{{ d }}</button>
          </template>
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-dp { position: relative; display: inline-block; min-width: 210px; margin: 10px 0; }
.ls-dp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-dp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-dp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-dp__text { font-weight: 600; }
.ls-dp__ph { color: var(--muted); opacity: .6; }
.ls-dp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-dp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 252px;
  padding: 10px; background: var(--card); border: 1px solid var(--border);
  border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
}
.ls-dp__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.ls-dp__label { font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-dp__nav {
  width: 24px; height: 24px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-dp__nav:hover { border-color: var(--side, var(--core)); }
.ls-dp__grid { display: grid; grid-template-columns: repeat(7, 1fr); gap: 2px; }
.ls-dp__wd { text-align: center; font-size: 11px; font-weight: 700; color: var(--muted); padding: 4px 0; }
.ls-dp__cell {
  height: 30px; border: none; border-radius: 3px; background: transparent; color: var(--text);
  font-size: 12.5px; font-family: inherit; cursor: pointer; transition: background .15s ease;
}
.ls-dp__cell:hover:not(:disabled) { background: var(--bg-deep); }
.ls-dp__cell--blank { pointer-events: none; }
.ls-dp__cell--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-dp__cell--dis { opacity: .3; cursor: not-allowed; }
.ls-dp-drop-enter-active, .ls-dp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-dp-drop-enter-from, .ls-dp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>