<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsFontPicker · 字体选择器
 * 编辑器、模板配置。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  fonts?: { value: string; label: string }[]
  disabled?: boolean
}>(), {
  fonts: () => [
    { value: 'system-ui', label: '系统默认' },
    { value: 'Georgia, serif', label: '衬线 Georgia' },
    { value: "'Times New Roman', serif", label: 'Times New Roman' },
    { value: 'Arial, sans-serif', label: '无衬线 Arial' },
    { value: "'Courier New', monospace", label: '等宽 Courier' },
    { value: "'Microsoft YaHei', sans-serif", label: '微软雅黑' },
    { value: "'SimSun', serif", label: '宋体' },
  ],
  disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const current = () => props.fonts.find(f => f.value === props.modelValue)?.label ?? '选择字体'

function pick(f: { value: string; label: string }) {
  if (props.disabled) return
  emit('update:modelValue', f.value)
  emit('change', f.value)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-fp">
    <button class="ls-fp__control" type="button" :disabled="disabled" @click="open = !open">
      <span class="ls-fp__val" :style="{ fontFamily: modelValue || 'inherit' }">{{ current() }}</span>
      <i class="ls-fp__arrow" :class="{ 'ls-fp__arrow--open': open }" />
    </button>
    <Transition name="ls-fp-drop">
      <ul v-if="open" class="ls-fp__panel">
        <li
          v-for="f in fonts"
          :key="f.value"
          class="ls-fp__opt"
          :class="{ 'ls-fp__opt--on': modelValue === f.value }"
          :style="{ fontFamily: f.value }"
          @click="pick(f)"
        >{{ f.label }}</li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-fp { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-fp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 14px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease;
}
.ls-fp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-fp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-fp__val { font-weight: 600; }
.ls-fp__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-fp__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-fp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
}
.ls-fp__opt { padding: 9px 12px; border-radius: 3px; font-size: 14px; color: var(--text); cursor: pointer; transition: background .15s ease; }
.ls-fp__opt:hover { background: var(--bg-deep); }
.ls-fp__opt--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-fp-drop-enter-active, .ls-fp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-fp-drop-enter-from, .ls-fp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>