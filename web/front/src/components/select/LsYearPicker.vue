<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsYearPicker · 年份选择
 * 毕业年份、财年。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
  from?: number
  to?: number
}>(), { placeholder: '选择年份', disabled: false, from: 1950, to: 2100 })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const start = ref(Math.floor(new Date().getFullYear() / 12) * 12)

const years = computed(() => Array.from({ length: 12 }, (_, i) => start.value + i))

function pick(y: number) {
  const iso = String(y)
  emit('update:modelValue', iso)
  emit('change', iso)
  open.value = false
}
function shift(n: number) {
  const next = start.value + n * 12
  if (next >= props.from && next <= props.to) start.value = next
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-yp">
    <button class="ls-yp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-yp__text' : 'ls-yp__ph'">{{ modelValue || placeholder }}</span>
      <i class="ls-yp__icon">▦</i>
    </button>
    <Transition name="ls-yp-drop">
      <div v-if="open" class="ls-yp__panel">
        <div class="ls-yp__head">
          <button class="ls-yp__nav" type="button" @click="shift(-1)">‹</button>
          <span class="ls-yp__label">{{ start }} - {{ start + 11 }}</span>
          <button class="ls-yp__nav" type="button" @click="shift(1)">›</button>
        </div>
        <div class="ls-yp__grid">
          <button
            v-for="y in years"
            :key="y"
            class="ls-yp__cell"
            :class="{ 'ls-yp__cell--on': modelValue === String(y) }"
            type="button"
            @click="pick(y)"
          >{{ y }}</button>
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-yp { position: relative; display: inline-block; min-width: 160px; margin: 10px 0; }
.ls-yp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-yp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-yp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-yp__text { font-weight: 600; }
.ls-yp__ph { color: var(--muted); opacity: .6; }
.ls-yp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-yp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 220px;
  padding: 10px; background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-yp__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.ls-yp__label { font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-yp__nav {
  width: 24px; height: 24px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-yp__nav:hover { border-color: var(--side, var(--core)); }
.ls-yp__grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 4px; }
.ls-yp__cell {
  padding: 8px 0; border: none; border-radius: 3px; background: transparent; color: var(--text);
  font-size: 12.5px; font-family: inherit; cursor: pointer; transition: background .15s ease;
}
.ls-yp__cell:hover { background: var(--bg-deep); }
.ls-yp__cell--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-yp-drop-enter-active, .ls-yp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-yp-drop-enter-from, .ls-yp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>