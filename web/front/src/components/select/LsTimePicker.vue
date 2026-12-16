<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsTimePicker · 单时间选择
 * 营业时间、预约时段。值格式 HH:mm。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '选择时间', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const hour = ref(9)
const minute = ref(0)

const label = computed(() => `${String(hour.value).padStart(2, '0')}:${String(minute.value).padStart(2, '0')}`)

function confirm() {
  emit('update:modelValue', label.value)
  emit('change', label.value)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-tp">
    <button class="ls-tp__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="modelValue ? 'ls-tp__text' : 'ls-tp__ph'">{{ modelValue || placeholder }}</span>
      <i class="ls-tp__icon">◷</i>
    </button>
    <Transition name="ls-tp-drop">
      <div v-if="open" class="ls-tp__panel">
        <select class="ls-tp__sel" :value="hour" @change="hour = Number(($event.target as HTMLSelectElement).value)">
          <option v-for="h in 24" :key="h" :value="h - 1">{{ String(h - 1).padStart(2, '0') }}</option>
        </select>
        <span class="ls-tp__colon">:</span>
        <select class="ls-tp__sel" :value="minute" @change="minute = Number(($event.target as HTMLSelectElement).value)">
          <option v-for="m in 12" :key="m" :value="(m - 1) * 5">{{ String((m - 1) * 5).padStart(2, '0') }}</option>
        </select>
        <button class="ls-tp__ok" type="button" @click="confirm">确定</button>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-tp { position: relative; display: inline-block; min-width: 160px; margin: 10px 0; }
.ls-tp__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-tp__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-tp__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-tp__text { font-weight: 600; }
.ls-tp__ph { color: var(--muted); opacity: .6; }
.ls-tp__icon { font-style: normal; font-size: 13px; color: var(--muted); }
.ls-tp__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100;
  display: flex; align-items: center; gap: 8px; padding: 12px; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
}
.ls-tp__sel {
  padding: 7px 8px; font-size: 13px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
}
.ls-tp__colon { font-size: 14px; font-weight: 700; color: var(--muted); }
.ls-tp__ok {
  padding: 7px 14px; font-size: 12.5px; font-weight: 600; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--side, var(--core)); background: var(--side, var(--core)); color: var(--on-side); cursor: pointer;
}
.ls-tp__ok:hover { opacity: .88; }
.ls-tp-drop-enter-active, .ls-tp-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-tp-drop-enter-from, .ls-tp-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>