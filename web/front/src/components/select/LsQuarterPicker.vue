<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsQuarterPicker · 季度选择
 * 财报、季度目标。值格式 YYYY-QN。
 */
const QUARTERS = ['Q1', 'Q2', 'Q3', 'Q4']

const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择季度', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const year = ref(new Date().getFullYear())

const label = computed(() => `${year.value}年`)
function pick(q: string) {
  const iso = `${year.value}-${q}`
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
  <div ref="root" class="ls-qp">
    <button class="ls-qp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-qp__text' : 'ls-qp__ph'">{{ modelValue || placeholder }}</span>
      <i class="ls-qp__icon">▦</i>
    </button>
    <Transition name="ls-qp-drop">
      <div v-if="open" class="ls-qp__panel">
        <div class="ls-qp__head">
          <button class="ls-qp__nav" type="button" @click="shift(-1)">‹</button>
          <span class="ls-qp__label">{{ label }}</span>
          <button class="ls-qp__nav" type="button" @click="shift(1)">›</button>
        </div>
        <div class="ls-qp__grid">
          <button
            v-for="q in QUARTERS"
            :key="q"
            class="ls-qp__cell"
            :class="{ 'ls-qp__cell--on': modelValue === `${year}-${q}` }"
            type="button"
            @click="pick(q)"
          >{{ q }}</button>
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-qp { position: relative; display: inline-block; min-width: 180px; margin: 10px 0; }
.ls-qp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-qp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-qp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-qp__text { font-weight: 600; }
.ls-qp__ph { color: var(--muted); opacity: .6; }
.ls-qp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-qp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 180px;
  padding: 10px; background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-qp__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.ls-qp__label { font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-qp__nav {
  width: 24px; height: 24px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-qp__nav:hover { border-color: var(--side, var(--core)); }
.ls-qp__grid { display: grid; grid-template-columns: repeat(2, 1fr); gap: 6px; }
.ls-qp__cell {
  padding: 12px 0; border: 1px solid var(--border); border-radius: 3px; background: transparent;
  color: var(--text); font-size: 13px; font-family: inherit; cursor: pointer; transition: all .15s ease;
}
.ls-qp__cell:hover { border-color: var(--side, var(--core)); }
.ls-qp__cell--on { background: var(--side, var(--core)); border-color: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-qp-drop-enter-active, .ls-qp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-qp-drop-enter-from, .ls-qp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>