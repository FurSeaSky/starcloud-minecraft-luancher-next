<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsAutoComplete · 输入联想补全
 * 搜索、地址、标签联想。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  options?: string[]
  placeholder?: string
  disabled?: boolean
  minChars?: number
}>(), { options: () => [], placeholder: '', disabled: false, minChars: 1 })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const filtered = computed(() => {
  const q = props.modelValue.trim().toLowerCase()
  if (q.length < props.minChars) return []
  return props.options.filter(o => o.toLowerCase().includes(q)).slice(0, 8)
})

function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value
  emit('update:modelValue', v)
  emit('change', v)
  open.value = true
}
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
  <div ref="root" class="ls-ac">
    <input
      class="ls-ac__input"
      type="text"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
      @focus="open = true"
    >
    <Transition name="ls-ac-drop">
      <ul v-if="open && filtered.length" class="ls-ac__panel" role="listbox">
        <li
          v-for="o in filtered"
          :key="o"
          class="ls-ac__opt"
          @mousedown.prevent="pick(o)"
        >{{ o }}</li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-ac { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-ac__input {
  width: 100%; box-sizing: border-box; padding: 10px 12px; font-size: 13.5px; font-family: inherit;
  border-radius: 3px; border: 1px solid var(--border); background: var(--card); color: var(--text);
  transition: border-color .2s ease, background .35s ease;
}
.ls-ac__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ac__input:disabled { opacity: .5; cursor: not-allowed; }
.ls-ac__input::placeholder { color: var(--muted); opacity: .6; }
.ls-ac__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
  max-height: 240px; overflow-y: auto;
}
.ls-ac__opt { padding: 9px 12px; border-radius: 3px; font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease; }
.ls-ac__opt:hover { background: var(--bg-deep); }
.ls-ac-drop-enter-active, .ls-ac-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-ac-drop-enter-from, .ls-ac-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>