<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsMonthPicker · 月份选择
 * 账单周期、报表月份。值格式 YYYY-MM。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择月份', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const year = ref(new Date().getFullYear())

const label = computed(() => `${year.value}年`)
function pick(m: number) {
  const iso = `${year.value}-${String(m).padStart(2, '0')}`
  emit('update:modelValue', iso)
  emit('change', iso)
  open.value = false
}
function shift(n: number) { year.value += n }
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-mp">
    <button class="ls-mp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-mp__text' : 'ls-mp__ph'">{{ modelValue || placeholder }}</span>
      <i class="ls-mp__icon">▦</i>
    </button>
    <Transition name="ls-mp-drop">
      <div v-if="open" class="ls-mp__panel">
        <div class="ls-mp__head">
          <button class="ls-mp__nav" type="button" @click="shift(-1)">‹</button>
          <span class="ls-mp__label">{{ label }}</span>
          <button class="ls-mp__nav" type="button" @click="shift(1)">›</button>
        </div>
        <div class="ls-mp__grid">
          <button
            v-for="m in 12"
            :key="m"
            class="ls-mp__cell"
            :class="{ 'ls-mp__cell--on': modelValue === `${year}-${String(m).padStart(2, '0')}` }"
            type="button"
            @click="pick(m)"
          >{{ m }}月</button>
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-mp { position: relative; display: inline-block; min-width: 200px; margin: 10px 0; }
.ls-mp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-mp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-mp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-mp__text { font-weight: 600; }
.ls-mp__ph { color: var(--muted); opacity: .6; }
.ls-mp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-mp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 220px;
  padding: 10px; background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-mp__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.ls-mp__label { font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-mp__nav {
  width: 24px; height: 24px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-mp__nav:hover { border-color: var(--side, var(--core)); }
.ls-mp__grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 4px; }
.ls-mp__cell {
  padding: 8px 0; border: none; border-radius: 3px; background: transparent; color: var(--text);
  font-size: 12.5px; font-family: inherit; cursor: pointer; transition: background .15s ease;
}
.ls-mp__cell:hover { background: var(--bg-deep); }
.ls-mp__cell--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-mp-drop-enter-active, .ls-mp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-mp-drop-enter-from, .ls-mp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>