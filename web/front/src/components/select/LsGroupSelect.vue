<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsGroupSelect · 分组下拉
 * 选项多且天然分组（optgroup）。
 */
export interface LsGroupOption {
  value: string | number
  label: string
  disabled?: boolean
}
export interface LsOptionGroup {
  label: string
  options: LsGroupOption[]
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  groups?: LsOptionGroup[]
  placeholder?: string
  disabled?: boolean
}>(), { groups: () => [], placeholder: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const current = computed(() => {
  for (const g of props.groups) {
    const hit = g.options.find(o => o.value === props.modelValue)
    if (hit) return hit
  }
  return undefined
})

function toggle() { if (!props.disabled) open.value = !open.value }
function choose(o: LsGroupOption) {
  if (o.disabled) return
  emit('update:modelValue', o.value)
  emit('change', o.value)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-gs">
    <button class="ls-gs__control" type="button" :disabled="disabled" @click="toggle">
      <span :class="current ? 'ls-gs__text' : 'ls-gs__ph'">{{ current ? current.label : placeholder }}</span>
      <i class="ls-gs__arrow" :class="{ 'ls-gs__arrow--open': open }" />
    </button>
    <Transition name="ls-gs-drop">
      <ul v-if="open" class="ls-gs__panel" role="listbox">
        <template v-for="(g, gi) in groups" :key="gi">
          <li class="ls-gs__group">{{ g.label }}</li>
          <li
            v-for="o in g.options"
            :key="o.value"
            class="ls-gs__opt"
            :class="{ 'ls-gs__opt--on': o.value === modelValue, 'ls-gs__opt--disabled': o.disabled }"
            role="option"
            :aria-selected="o.value === modelValue"
            @click="choose(o)"
          >
            {{ o.label }}
            <i v-if="o.value === modelValue" class="ls-gs__check">✓</i>
          </li>
        </template>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-gs { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-gs__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-gs__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-gs__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-gs__text { font-weight: 600; }
.ls-gs__ph { color: var(--muted); opacity: .6; }
.ls-gs__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-gs__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-gs__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
  max-height: 280px; overflow-y: auto;
}
.ls-gs__group {
  padding: 7px 12px 3px; font-size: 10.5px; font-weight: 700; letter-spacing: .08em;
  text-transform: uppercase; color: var(--muted);
}
.ls-gs__opt {
  display: flex; align-items: center; justify-content: space-between; gap: 8px;
  padding: 9px 12px; border-radius: 3px; font-size: 13px; color: var(--text);
  cursor: pointer; transition: background .15s ease;
}
.ls-gs__opt:hover { background: var(--bg-deep); }
.ls-gs__opt--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-gs__opt--disabled { opacity: .4; pointer-events: none; }
.ls-gs__check { font-size: 11px; font-style: normal; font-weight: 700; }
.ls-gs-drop-enter-active, .ls-gs-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-gs-drop-enter-from, .ls-gs-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>