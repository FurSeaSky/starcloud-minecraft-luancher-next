<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsFiscalYearPicker · 财年选择
 * 财务系统。值格式 YYYY。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择财年', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const start = ref(new Date().getFullYear() - 5)

const years = computed(() => Array.from({ length: 12 }, (_, i) => start.value + i))
function pick(y: number) {
  const iso = String(y)
  emit('update:modelValue', iso)
  emit('change', iso)
  open.value = false
}
function shift(n: number) { start.value += n * 12 }
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-fyp">
    <button class="ls-fyp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-fyp__text' : 'ls-fyp__ph'">
        {{ modelValue ? `FY${modelValue}` : placeholder }}
      </span>
      <i class="ls-fyp__icon">▦</i>
    </button>
    <Transition name="ls-fyp-drop">
      <div v-if="open" class="ls-fyp__panel">
        <div class="ls-fyp__head">
          <button class="ls-fyp__nav" type="button" @click="shift(-1)">‹</button>
          <span class="ls-fyp__label">{{ start }} - {{ start + 11 }}</span>
          <button class="ls-fyp__nav" type="button" @click="shift(1)">›</button>
        </div>
        <div class="ls-fyp__grid">
          <button
            v-for="y in years"
            :key="y"
            class="ls-fyp__cell"
            :class="{ 'ls-fyp__cell--on': modelValue === String(y) }"
            type="button"
            @click="pick(y)"
          >FY{{ y }}</button>
        </div>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-fyp { position: relative; display: inline-block; min-width: 180px; margin: 10px 0; }
.ls-fyp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-fyp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-fyp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-fyp__text { font-weight: 600; }
.ls-fyp__ph { color: var(--muted); opacity: .6; }
.ls-fyp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-fyp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 220px;
  padding: 10px; background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-fyp__head { display: flex; align-items: center; justify-content: space-between; margin-bottom: 8px; }
.ls-fyp__label { font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-fyp__nav {
  width: 24px; height: 24px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--text); cursor: pointer; font-family: inherit; font-size: 14px;
  transition: border-color .15s ease;
}
.ls-fyp__nav:hover { border-color: var(--side, var(--core)); }
.ls-fyp__grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 4px; }
.ls-fyp__cell {
  padding: 8px 0; border: none; border-radius: 3px; background: transparent; color: var(--text);
  font-size: 12.5px; font-family: inherit; cursor: pointer; transition: background .15s ease;
}
.ls-fyp__cell:hover { background: var(--bg-deep); }
.ls-fyp__cell--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-fyp-drop-enter-active, .ls-fyp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-fyp-drop-enter-from, .ls-fyp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>