<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsTreeSelect · 树形下拉选择
 * 组织架构、类目选择。
 */
export interface LsTreeSelectNode {
  value: string | number
  label: string
  disabled?: boolean
  children?: LsTreeSelectNode[]
}

const props = withDefaults(defineProps<{
  modelValue: string | number | null
  options?: LsTreeSelectNode[]
  placeholder?: string
  disabled?: boolean
}>(), { options: () => [], placeholder: '请选择', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string | number): void
  (e: 'change', v: string | number): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)
const expanded = ref<Set<string | number>>(new Set())

function findLabel(nodes: LsTreeSelectNode[], target: string | number): string | undefined {
  for (const n of nodes) {
    if (n.value === target) return n.label
    if (n.children) {
      const r = findLabel(n.children, target)
      if (r) return r
    }
  }
  return undefined
}
const display = computed(() => findLabel(props.options, props.modelValue as string | number) ?? '')

function toggleExpand(v: string | number) {
  const next = new Set(expanded.value)
  if (next.has(v)) next.delete(v)
  else next.add(v)
  expanded.value = next
}
function choose(n: LsTreeSelectNode) {
  if (n.disabled) return
  emit('update:modelValue', n.value)
  emit('change', n.value)
  open.value = false
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-ts">
    <button class="ls-ts__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="display ? 'ls-ts__text' : 'ls-ts__ph'">{{ display || placeholder }}</span>
      <i class="ls-ts__arrow" :class="{ 'ls-ts__arrow--open': open }" />
    </button>
    <Transition name="ls-ts-drop">
      <ul v-if="open" class="ls-ts__panel">
        <template v-for="n in options" :key="n.value">
          <li class="ls-ts__row">
            <div class="ls-ts__opt" :class="{ 'ls-ts__opt--on': n.value === modelValue }">
              <i
                v-if="n.children?.length"
                class="ls-ts__exp"
                :class="{ 'ls-ts__exp--open': expanded.has(n.value) }"
                @click="toggleExpand(n.value)"
              >›</i>
              <span v-else class="ls-ts__spacer" />
              <span class="ls-ts__label" @click="choose(n)">{{ n.label }}</span>
            </div>
            <ul v-if="n.children?.length && expanded.has(n.value)" class="ls-ts__sub">
              <li v-for="c in n.children" :key="c.value" class="ls-ts__opt" :class="{ 'ls-ts__opt--on': c.value === modelValue }">
                <span class="ls-ts__spacer" />
                <span class="ls-ts__label" @click="choose(c)">{{ c.label }}</span>
              </li>
            </ul>
          </li>
        </template>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-ts { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-ts__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-ts__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ts__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-ts__text { font-weight: 600; }
.ls-ts__ph { color: var(--muted); opacity: .6; }
.ls-ts__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-ts__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-ts__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
  max-height: 280px; overflow: auto;
}
.ls-ts__sub { margin: 0; padding: 0 0 0 16px; list-style: none; }
.ls-ts__opt { display: flex; align-items: center; gap: 6px; padding: 7px 10px; border-radius: 3px; color: var(--text); transition: background .15s ease; }
.ls-ts__opt:hover { background: var(--bg-deep); }
.ls-ts__opt--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-ts__exp { font-style: normal; font-size: 13px; cursor: pointer; width: 16px; text-align: center; transition: transform .15s ease; }
.ls-ts__exp--open { transform: rotate(90deg); }
.ls-ts__spacer { width: 16px; flex: none; }
.ls-ts__label { flex: 1; font-size: 13px; cursor: pointer; }
.ls-ts-drop-enter-active, .ls-ts-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-ts-drop-enter-from, .ls-ts-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>