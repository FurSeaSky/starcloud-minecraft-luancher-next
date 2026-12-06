<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsMultiCascader · 级联多选
 * 多类目、多地区筛选。
 */
export interface LsMultiCascaderOption {
  value: string | number
  label: string
  disabled?: boolean
  children?: LsMultiCascaderOption[]
}

const props = withDefaults(defineProps<{
  modelValue: (string | number)[][]
  options?: LsMultiCascaderOption[]
  placeholder?: string
  disabled?: boolean
}>(), { options: () => [], placeholder: '请选择', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[][]): void
  (e: 'change', v: (string | number)[][]): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const count = computed(() => props.modelValue.length)

function has(path: (string | number)[]): boolean {
  return props.modelValue.some(p => p.length === path.length && p.every((v, i) => v === path[i]))
}
function toggle(path: (string | number)[]) {
  if (has(path)) {
    emit('update:modelValue', props.modelValue.filter(p => !(p.length === path.length && p.every((v, i) => v === path[i]))))
    emit('change', props.modelValue.filter(p => !(p.length === path.length && p.every((v, i) => v === path[i]))))
  } else {
    emit('update:modelValue', [...props.modelValue, path])
    emit('change', [...props.modelValue, path])
  }
}
function onDoc(e: MouseEvent) { if (root.value && !root.value.contains(e.target as Node)) open.value = false }
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-mcasc">
    <button class="ls-mcasc__control" type="button" :disabled="disabled" @click="open = !open">
      <span :class="count ? 'ls-mcasc__text' : 'ls-mcasc__ph'">
        {{ count ? `已选 ${count} 项` : placeholder }}
      </span>
      <i class="ls-mcasc__arrow" :class="{ 'ls-mcasc__arrow--open': open }" />
    </button>
    <Transition name="ls-mcasc-drop">
      <div v-if="open" class="ls-mcasc__panel">
        <ul class="ls-mcasc__tree">
          <li v-for="root in options" :key="root.value">
            <div class="ls-mcasc__node" @click="toggle([root.value])">
              <i class="ls-mcasc__box">{{ has([root.value]) ? '✓' : '' }}</i>{{ root.label }}
            </div>
            <ul v-if="root.children?.length" class="ls-mcasc__sub">
              <li v-for="child in root.children" :key="child.value">
                <div class="ls-mcasc__node" @click="toggle([root.value, child.value])">
                  <i class="ls-mcasc__box">{{ has([root.value, child.value]) ? '✓' : '' }}</i>{{ child.label }}
                </div>
              </li>
            </ul>
          </li>
        </ul>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-mcasc { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-mcasc__control {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 10px 12px; font-size: 13.5px; font-family: inherit; border-radius: 3px;
  border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-mcasc__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-mcasc__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-mcasc__text { font-weight: 600; }
.ls-mcasc__ph { color: var(--muted); opacity: .6; }
.ls-mcasc__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-mcasc__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-mcasc__panel {
  position: absolute; top: calc(100% + 6px); left: 0; z-index: 100; min-width: 100%;
  padding: 6px; background: var(--card); border: 1px solid var(--border);
  border-radius: 4px; box-shadow: 0 8px 28px var(--shadow); max-height: 280px; overflow: auto;
}
.ls-mcasc__tree, .ls-mcasc__sub { margin: 0; padding: 0; list-style: none; }
.ls-mcasc__sub { padding-left: 18px; }
.ls-mcasc__node {
  display: flex; align-items: center; gap: 9px; padding: 7px 10px; border-radius: 3px;
  font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease;
}
.ls-mcasc__node:hover { background: var(--bg-deep); }
.ls-mcasc__box {
  flex: none; width: 15px; height: 15px; border: 1.5px solid var(--border); border-radius: 3px;
  display: flex; align-items: center; justify-content: center; font-size: 10px; font-style: normal;
  font-weight: 700; color: var(--on-side);
}
.ls-mcasc-drop-enter-active, .ls-mcasc-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-mcasc-drop-enter-from, .ls-mcasc-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>