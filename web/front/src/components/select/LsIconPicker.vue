<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsIconPicker · 图标选择器
 * 菜单图标、分类图标。内置一套 Unicode 字形，也可传入自定义 icons。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  icons?: string[]
  disabled?: boolean
}>(), {
  icons: () => [
    '★', '☆', '♥', '♠', '♣', '♦', '☀', '☁', '☂', '☃',
    '♫', '♪', '⚑', '⚙', '✎', '✂', '✓', '✗', '↻', '↺',
    '→', '←', '↑', '↓', '⟳', '⚡', '☰', '✉', '☎', '⚿',
  ],
  disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

function pick(icon: string) {
  if (props.disabled) return
  emit('update:modelValue', icon)
  emit('change', icon)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-ip">
    <button class="ls-ip__control" type="button" :disabled="disabled" @click="open = !open">
      <span class="ls-ip__preview">{{ modelValue || '?' }}</span>
      <span class="ls-ip__val">{{ modelValue || '选择图标' }}</span>
    </button>
    <Transition name="ls-ip-drop">
      <div v-if="open" class="ls-ip__panel">
        <button
          v-for="ic in icons"
          :key="ic"
          class="ls-ip__cell"
          :class="{ 'ls-ip__cell--on': modelValue === ic }"
          type="button"
          @click="pick(ic)"
        >{{ ic }}</button>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-ip { position: relative; display: inline-block; margin: 10px 0; }
.ls-ip__control {
  display: flex; align-items: center; gap: 8px; padding: 8px 12px; font-size: 13px;
  font-family: inherit; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); cursor: pointer; transition: border-color .2s ease;
}
.ls-ip__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ip__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-ip__preview { width: 22px; height: 22px; display: inline-flex; align-items: center; justify-content: center; border: 1px solid var(--border); border-radius: 3px; font-size: 14px; }
.ls-ip__val { font-weight: 600; }
.ls-ip__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; width: 232px;
  padding: 10px; display: grid; grid-template-columns: repeat(6, 1fr); gap: 6px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  box-shadow: 0 8px 28px var(--shadow);
}
.ls-ip__cell {
  width: 32px; height: 32px; display: flex; align-items: center; justify-content: center;
  border: 1px solid var(--border); border-radius: 3px; background: transparent; color: var(--text);
  font-size: 15px; cursor: pointer; transition: all .15s ease;
}
.ls-ip__cell:hover { border-color: var(--side, var(--core)); }
.ls-ip__cell--on { background: var(--side, var(--core)); border-color: var(--side, var(--core)); color: var(--on-side); }
.ls-ip-drop-enter-active, .ls-ip-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-ip-drop-enter-from, .ls-ip-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>