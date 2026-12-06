<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsCascader · 级联选择
 * 省市区、类目树逐级下钻。
 */
export interface LsCascaderOption {
  value: string | number
  label: string
  disabled?: boolean
  children?: LsCascaderOption[]
}

const props = withDefaults(defineProps<{
  modelValue: (string | number)[]
  options?: LsCascaderOption[]
  placeholder?: string
  disabled?: boolean
}>(), { options: () => [], placeholder: '请选择', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[]): void
  (e: 'change', v: (string | number)[]): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const columns = ref<LsCascaderOption[][]>([])

const display = computed(() => {
  const labels: string[] = []
  let opts = props.options
  for (const v of props.modelValue) {
    const hit = opts.find(o => o.value === v)
    if (!hit) break
    labels.push(hit.label)
    opts = hit.children ?? []
  }
  return labels.join(' / ')
})

function initColumns() {
  columns.value = [props.options]
  let opts = props.options
  for (const v of props.modelValue) {
    const hit = opts.find(o => o.value === v)
    if (!hit) break
    if (hit.children?.length) columns.value.push(hit.children)
    opts = hit.children ?? []
  }
}
function toggle() {
  if (props.disabled) return
  if (!open.value) initColumns()
  open.value = !open.value
}
function enter(level: number, opt: LsCascaderOption) {
  if (opt.disabled) return
  const path = props.modelValue.slice(0, level).concat(opt.value)
  if (opt.children?.length) {
    columns.value = columns.value.slice(0, level + 1).concat([opt.children])
    emit('update:modelValue', path)
    emit('change', path)
  } else {
    emit('update:modelValue', path)
    emit('change', path)
    open.value = false
  }
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-casc">
    <button class="ls-casc__control" type="button" :disabled="disabled" @click="toggle">
      <span :class="display ? 'ls-casc__text' : 'ls-casc__ph'">{{ display || placeholder }}</span>
      <i class="ls-casc__arrow" :class="{ 'ls-casc__arrow--open': open }" />
    </button>
    <Transition name="ls-casc-drop">
      <div v-if="open" class="ls-casc__panel">
        <ul v-for="(col, ci) in columns" :key="ci" class="ls-casc__col">
          <li
            v-for="o in col"
            :key="o.value"
            class="ls-casc__opt"
            :class="{ 'ls-casc__opt--on': modelValue[ci] === o.value, 'ls-casc__opt--disabled': o.disabled }"
            @click="enter(ci, o)"
          >
            {{ o.label }}
            <i v-if="o.children?.length" class="ls-casc__next">›</i>
          </li>
        </ul>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-casc { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-casc__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-casc__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-casc__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-casc__text { font-weight: 600; }
.ls-casc__ph { color: var(--muted); opacity: .6; }
.ls-casc__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-casc__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-casc__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100;
  display: flex; padding: 6px; background: var(--card); border: 1px solid var(--border);
  border-radius: 4px; box-shadow: 0 8px 28px var(--shadow); max-height: 280px; overflow: auto;
}
.ls-casc__col { margin: 0; padding: 0; list-style: none; min-width: 140px; border-right: 1px solid var(--border); }
.ls-casc__col:last-child { border-right: none; }
.ls-casc__opt {
  display: flex; align-items: center; justify-content: space-between; gap: 8px;
  padding: 8px 12px; font-size: 13px; color: var(--text); cursor: pointer;
  white-space: nowrap; transition: background .15s ease;
}
.ls-casc__opt:hover { background: var(--bg-deep); }
.ls-casc__opt--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-casc__opt--disabled { opacity: .4; pointer-events: none; }
.ls-casc__next { font-style: normal; font-size: 13px; }
.ls-casc-drop-enter-active, .ls-casc-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-casc-drop-enter-from, .ls-casc-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>