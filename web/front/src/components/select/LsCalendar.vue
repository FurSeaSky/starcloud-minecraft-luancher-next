<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsCalendar · 完整月历
 * 日程管理、排班。
 */
export interface LsCalendarEvent {
  date: string
  label: string
}

const props = withDefaults(defineProps<{
  modelValue: string
  events?: LsCalendarEvent[]
  disabled?: boolean
}>(), { events: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'select', v: string): void
  (e: 'month', v: string): void
}>()

const WEEK = ['日', '一', '二', '三', '四', '五', '六']
const view = ref(new Date())

function pad(n: number): string { return String(n).padStart(2, '0') }
const now = new Date()
const today = computed(() => `${now.getFullYear()}-${pad(now.getMonth() + 1)}-${pad(now.getDate())}`)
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

function iso(d: number): string {
  return `${view.value.getFullYear()}-${pad(view.value.getMonth() + 1)}-${pad(d)}`
}
function eventsOn(d: number): LsCalendarEvent[] {
  return props.events.filter(e => e.date === iso(d))
}
function pick(d: number) {
  if (props.disabled) return
  const v = iso(d)
  emit('update:modelValue', v)
  emit('select', v)
}
function shift(n: number) {
  const v = new Date(view.value)
  v.setMonth(v.getMonth() + n)
  view.value = v
  emit('month', `${v.getFullYear()}-${pad(v.getMonth() + 1)}`)
}
</script>

<template>
  <div class="ls-cal">
    <div class="ls-cal__head">
      <button class="ls-cal__nav" type="button" :disabled="disabled" @click="shift(-1)">‹</button>
      <span class="ls-cal__label">{{ label }}</span>
      <button class="ls-cal__nav" type="button" :disabled="disabled" @click="shift(1)">›</button>
    </div>
    <div class="ls-cal__grid">
      <span v-for="w in WEEK" :key="w" class="ls-cal__wd">{{ w }}</span>
      <template v-for="(d, i) in days" :key="i">
        <span v-if="d === null" class="ls-cal__cell ls-cal__cell--blank" />
        <button
          v-else
          class="ls-cal__cell"
          :class="{ 'ls-cal__cell--on': modelValue === iso(d), 'ls-cal__cell--today': iso(d) === today }"
          type="button"
          :disabled="disabled"
          @click="pick(d)"
        >
          <span class="ls-cal__num">{{ d }}</span>
          <span v-if="eventsOn(d).length" class="ls-cal__ev">{{ eventsOn(d)[0].label }}</span>
        </button>
      </template>
    </div>
  </div>
</template>

<style scoped>
.ls-cal {
  width: 100%; max-width: 360px; margin: 12px 0; padding: 12px;
  border: 1px solid var(--border); border-radius: 4px; background: var(--card);
}
.ls-cal__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 10px; }
.ls-cal__label { font-size: 14px; font-weight: 700; color: var(--heading); }
.ls-cal__nav {
  width: 26px; height: 26px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-cal__nav:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-cal__nav:disabled { opacity: .5; cursor: not-allowed; }
.ls-cal__grid { display: grid; grid-template-columns: repeat(7, 1fr); gap: 2px; }
.ls-cal__wd { text-align: center; font-size: 11px; font-weight: 700; color: var(--muted); padding: 4px 0; }
.ls-cal__cell {
  min-height: 44px; display: flex; flex-direction: column; align-items: center; justify-content: flex-start;
  gap: 2px; padding: 4px 2px; border: none; border-radius: 3px; background: transparent;
  color: var(--text); font-family: inherit; cursor: pointer; transition: background .15s ease;
}
.ls-cal__cell:hover:not(:disabled) { background: var(--bg-deep); }
.ls-cal__cell--blank { pointer-events: none; }
.ls-cal__cell--today { box-shadow: inset 0 0 0 1px var(--side, var(--core)); }
.ls-cal__cell--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-cal__num { font-size: 12.5px; }
.ls-cal__ev { font-size: 9.5px; width: 100%; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; color: var(--side-text, var(--text)); }
.ls-cal__cell--on .ls-cal__ev { color: var(--on-side); }
</style>