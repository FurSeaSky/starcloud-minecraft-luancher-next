<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsColorSelect · 预设颜色选择
 * 标签色、看板色。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  colors?: string[]
  disabled?: boolean
}>(), {
  colors: () => [
    '#ef4444', '#f97316', '#f59e0b', '#84cc16', '#22c55e', '#14b8a6',
    '#06b6d4', '#3b82f6', '#6366f1', '#8b5cf6', '#d946ef', '#ec4899',
    '#64748b', '#0f172a',
  ],
  disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

function pick(c: string) {
  if (props.disabled) return
  emit('update:modelValue', c)
  emit('change', c)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-cs">
    <button class="ls-cs__control" type="button" :disabled="disabled" @click="open = !open">
      <span class="ls-cs__swatch" :style="{ background: modelValue || 'transparent' }" />
      <span class="ls-cs__val">{{ modelValue || '选择颜色' }}</span>
    </button>
    <Transition name="ls-cs-drop">
      <div v-if="open" class="ls-cs__panel">
        <button
          v-for="c in colors"
          :key="c"
          class="ls-cs__cell"
          :class="{ 'ls-cs__cell--on': modelValue === c }"
          :style="{ background: c }"
          type="button"
          @click="pick(c)"
        />
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-cs { position: relative; display: inline-block; margin: 10px 0; }
.ls-cs__control {
  display: flex; align-items: center; gap: 8px; padding: 8px 12px; font-size: 13px;
  font-family: inherit; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); cursor: pointer; transition: border-color .2s ease;
}
.ls-cs__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-cs__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-cs__swatch { width: 16px; height: 16px; border-radius: 3px; border: 1px solid var(--border); }
.ls-cs__val { font-weight: 600; }
.ls-cs__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 160px;
  padding: 10px; display: grid; grid-template-columns: repeat(7, 1fr); gap: 8px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-cs__cell {
  width: 20px; height: 20px; border: 1px solid var(--border); border-radius: 3px; cursor: pointer;
  transition: transform .15s ease;
}
.ls-cs__cell:hover { transform: scale(1.15); }
.ls-cs__cell--on { box-shadow: 0 0 0 2px var(--side, var(--core)); }
.ls-cs-drop-enter-active, .ls-cs-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-cs-drop-enter-from, .ls-cs-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>