<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsRelativeTimePicker · 相对时间选择
 * 报表快捷筛选。
 */
export interface LsRelativePreset {
  value: string
  label: string
}

const props = withDefaults(defineProps<{
  modelValue: string
  presets?: LsRelativePreset[]
  placeholder?: string
  disabled?: boolean
}>(), {
  presets: () => [
    { value: 'today', label: '今天' },
    { value: 'yesterday', label: '昨天' },
    { value: '7d', label: '近 7 天' },
    { value: '30d', label: '近 30 天' },
    { value: 'this_month', label: '本月' },
    { value: 'last_month', label: '上月' },
    { value: 'this_quarter', label: '本季度' },
    { value: 'this_year', label: '本年' },
  ],
  placeholder: '快捷筛选', disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const current = () => props.presets.find(p => p.value === props.modelValue)?.label ?? props.placeholder

function pick(v: string) {
  emit('update:modelValue', v)
  emit('change', v)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-rtp">
    <button class="ls-rtp__control" type="button" :disabled="disabled" @click="open = !open">
      <span class="ls-rtp__text">{{ current() }}</span>
      <i class="ls-rtp__arrow" :class="{ 'ls-rtp__arrow--open': open }" />
    </button>
    <Transition name="ls-rtp-drop">
      <ul v-if="open" class="ls-rtp__panel">
        <li
          v-for="p in presets"
          :key="p.value"
          class="ls-rtp__opt"
          :class="{ 'ls-rtp__opt--on': modelValue === p.value }"
          @click="pick(p.value)"
        >{{ p.label }}</li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-rtp { position: relative; display: inline-block; min-width: 160px; margin: 10px 0; }
.ls-rtp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-rtp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-rtp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-rtp__text { font-weight: 600; }
.ls-rtp__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-rtp__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-rtp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
}
.ls-rtp__opt { padding: 8px 12px; border-radius: 3px; font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease; }
.ls-rtp__opt:hover { background: var(--bg-deep); }
.ls-rtp__opt--on { background: var(--side, var(--core)); color: var(--on-side); font-weight: 700; }
.ls-rtp-drop-enter-active, .ls-rtp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-rtp-drop-enter-from, .ls-rtp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>