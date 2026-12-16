<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsWeekPicker · 周选择
 * 周报、排班周。值格式 YYYY-Www（ISO 周）。
 */
const WEEK = ['日', '一', '二', '三', '四', '五', '六']

const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择周', disabled: false })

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

function isoWeek(d: Date): string {
  const date = new Date(d)
  date.setHours(0, 0, 0, 0)
  date.setDate(date.getDate() + 3 - ((date.getDay() + 6) % 7))
  const week1 = new Date(date.getFullYear(), 0, 4)
  const week = 1 + Math.round(((date.getTime() - week1.getTime()) / 86400000 - 3 + ((week1.getDay() + 6) % 7)) / 7)
  return `${date.getFullYear()}-W${pad(week)}`
}

function pick(d: number) {
  const y = view.value.getFullYear()
  const m = view.value.getMonth()
  const iso = isoWeek(new Date(y, m, d))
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
  <div ref="root" class="ls-wp">
    <button class="ls-wp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-wp__text' : 'ls-wp__ph'">{{ modelValue || placeholder }}</span>
      <i class="ls-wp__icon">▦</i>
    </button>
    <Transition name="ls-wp-drop">
      <div v-if="open" class="ls-wp__panel">
        <div class="ls-wp__head">
          <button class="ls-wp__nav" type="button" @click="shift(-1)">‹</button>
          <span class="ls-wp__label">{{ label }}</span>
          <button class="ls-wp__nav" type="button" @click="shift(1)">›</button>
        </div>
        <div class="ls-wp__grid">
          <span v-for="w in WEEK" :key="w" class="ls-wp__wd">{{ w }}</span>
          <template v-for="(d, i) in days" :key="i">
            <span v-if="d === null" class="ls-wp__cell ls-wp__cell--blank" />
            <button v-else class="ls-wp__cell" type="button" @click="pick(d)">{{ d }}</button>
          </template>
        </div>
        <p class="ls-wp__hint">点击任意日期，选中该日期所在周</p>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-wp { position: relative; display: inline-block; min-width: 200px; margin: 10px 0; }
.ls-wp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-wp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-wp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-wp__text { font-weight: 600; }
.ls-wp__ph { color: var(--muted); opacity: .6; }
.ls-wp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-wp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 252px;
  padding: 10px; background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-wp__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.ls-wp__label { font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-wp__nav {
  width: 24px; height: 24px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-wp__nav:hover { border-color: var(--side, var(--core)); }
.ls-wp__grid { display: grid; grid-template-columns: repeat(7, 1fr); gap: 2px; }
.ls-wp__wd { text-align: center; font-size: 11px; font-weight: 700; color: var(--muted); padding: 4px 0; }
.ls-wp__cell {
  height: 30px; border: none; border-radius: 3px; background: transparent; color: var(--text);
  font-size: 12.5px; font-family: inherit; cursor: pointer; transition: background .15s ease;
}
.ls-wp__cell:hover { background: var(--bg-deep); }
.ls-wp__cell--blank { pointer-events: none; }
.ls-wp__hint { margin: 8px 0 0; font-size: 11px; color: var(--muted); text-align: center; }
.ls-wp-drop-enter-active, .ls-wp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-wp-drop-enter-from, .ls-wp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>