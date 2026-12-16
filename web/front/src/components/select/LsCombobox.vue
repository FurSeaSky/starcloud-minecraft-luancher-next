<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsCombobox · 可输入 + 可选下拉
 * 搜索式单选。
 */
export interface LsComboOption {
  value: string | number
  label: string
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  options?: LsComboOption[]
  placeholder?: string
  disabled?: boolean
}>(), { options: () => [], placeholder: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

const open = ref(false)
const query = ref('')
const root = ref<HTMLElement | null>(null)

const current = computed(() => props.options.find(o => o.value === props.modelValue))
const filtered = computed(() => {
  const q = query.value.trim().toLowerCase()
  if (!q) return props.options
  return props.options.filter(o => o.label.toLowerCase().includes(q))
})

function toggle() { if (!props.disabled) open.value = !open.value }
function choose(o: LsComboOption) {
  emit('update:modelValue', o.value)
  emit('change', o.value)
  query.value = o.label
  open.value = false
}
function onInput(ev: Event) {
  query.value = (ev.target as HTMLInputElement).value
  open.value = true
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-cb">
    <input
      class="ls-cb__input"
      type="text"
      :value="query || (current ? current.label : '')"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
      @focus="open = true"
    >
    <i class="ls-cb__arrow" :class="{ 'ls-cb__arrow--open': open }" @click="toggle" />
    <Transition name="ls-cb-drop">
      <ul v-if="open" class="ls-cb__panel" role="listbox">
        <li
          v-for="o in filtered"
          :key="o.value"
          class="ls-cb__opt"
          :class="{ 'ls-cb__opt--on': o.value === modelValue }"
          @click="choose(o)"
        >{{ o.label }}</li>
        <li v-if="!filtered.length" class="ls-cb__empty">无匹配项</li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-cb { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-cb__input {
  width: 100%; box-sizing: border-box; padding: 10px 34px 10px 12px; font-size: 13.5px;
  font-family: inherit; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); transition: border-color .2s ease, background .35s ease;
}
.ls-cb__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-cb__input:disabled { opacity: .5; cursor: not-allowed; }
.ls-cb__input::placeholder { color: var(--muted); opacity: .6; }
.ls-cb__arrow {
  position: absolute; right: 12px; top: 50%; width: 7px; height: 7px; cursor: pointer;
  border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted);
  transform: rotate(45deg) translateY(-70%); transition: transform .2s ease;
}
.ls-cb__arrow--open { transform: rotate(225deg) translateY(-30%); }
.ls-cb__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
  max-height: 240px; overflow-y: auto;
}
.ls-cb__opt { padding: 9px 12px; border-radius: 3px; font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease; }
.ls-cb__opt:hover { background: var(--bg-deep); }
.ls-cb__opt--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-cb__empty { padding: 10px 12px; font-size: 12px; color: var(--muted); text-align: center; }
.ls-cb-drop-enter-active, .ls-cb-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-cb-drop-enter-from, .ls-cb-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>