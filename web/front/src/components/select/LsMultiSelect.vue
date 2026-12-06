<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsMultiSelect · 多选下拉
 * 标签、权限、多分类筛选。
 */
export interface LsMultiOption {
  value: string | number
  label: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: (string | number)[]
  options?: LsMultiOption[]
  placeholder?: string
  disabled?: boolean
}>(), { options: () => [], placeholder: '请选择', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[]): void
  (e: 'change', v: (string | number)[]): void
}>()

const open = ref(false)
const root = ref<HTMLElement | null>(null)

const selected = computed(() =>
  props.options.filter(o => props.modelValue.includes(o.value)),
)

function toggle() { if (!props.disabled) open.value = !open.value }
function choose(v: string | number) {
  const next = props.modelValue.includes(v)
    ? props.modelValue.filter(x => x !== v)
    : [...props.modelValue, v]
  emit('update:modelValue', next)
  emit('change', next)
}
function onDoc(e: MouseEvent) {
  if (root.value && !root.value.contains(e.target as Node)) open.value = false
}
function onKey(e: KeyboardEvent) { if (e.key === 'Escape') open.value = false }
onMounted(() => { document.addEventListener('click', onDoc); document.addEventListener('keydown', onKey) })
onBeforeUnmount(() => { document.removeEventListener('click', onDoc); document.removeEventListener('keydown', onKey) })
</script>

<template>
  <div ref="root" class="ls-ms" :class="{ 'ls-ms--open': open }">
    <button class="ls-ms__control" type="button" :disabled="disabled" @click="toggle">
      <span v-if="selected.length" class="ls-ms__tags">
        <span v-for="o in selected" :key="o.value" class="ls-ms__tag">{{ o.label }}</span>
      </span>
      <span v-else class="ls-ms__ph">{{ placeholder }}</span>
      <i class="ls-ms__arrow" :class="{ 'ls-ms__arrow--open': open }" />
    </button>
    <Transition name="ls-ms-drop">
      <ul v-if="open" class="ls-ms__panel" role="listbox">
        <li
          v-for="o in options"
          :key="o.value"
          class="ls-ms__opt"
          :class="{ 'ls-ms__opt--on': modelValue.includes(o.value), 'ls-ms__opt--disabled': o.disabled }"
          @click="choose(o.value)"
        >
          <i class="ls-ms__box">{{ modelValue.includes(o.value) ? '✓' : '' }}</i>
          {{ o.label }}
        </li>
      </ul>
    </Transition>
  </div>
</template>

<style scoped>
.ls-ms { position: relative; display: inline-block; min-width: 220px; margin: 10px 0; }
.ls-ms__control {
  width: 100%; min-height: 40px; box-sizing: border-box;
  display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 6px 12px; font-size: 13px; font-family: inherit;
  border-radius: 3px; border: 1px solid var(--border); background: var(--card); color: var(--text);
  cursor: pointer; transition: border-color .2s ease, background .35s ease;
}
.ls-ms__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ms__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-ms__tags { display: flex; flex-wrap: wrap; gap: 4px; }
.ls-ms__tag {
  font-size: 11px; font-weight: 600; padding: 2px 8px; border-radius: 999px;
  background: var(--side, var(--core)); color: var(--on-side);
}
.ls-ms__ph { color: var(--muted); opacity: .6; }
.ls-ms__arrow { width: 7px; height: 7px; border-right: 1.5px solid var(--muted); border-bottom: 1.5px solid var(--muted); transform: rotate(45deg) translateY(-2px); transition: transform .2s ease; }
.ls-ms__arrow--open { transform: rotate(225deg) translateY(-1px); }
.ls-ms__panel {
  position: absolute; top: calc(100% + 6px); left: 0; right: 0; z-index: 100;
  margin: 0; padding: 6px; list-style: none; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px; box-shadow: 0 8px 28px var(--shadow);
  max-height: 240px; overflow-y: auto;
}
.ls-ms__opt {
  display: flex; align-items: center; gap: 9px; padding: 8px 12px; border-radius: 3px;
  font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease;
}
.ls-ms__opt:hover { background: var(--bg-deep); }
.ls-ms__opt--disabled { opacity: .4; pointer-events: none; }
.ls-ms__box {
  flex: none; width: 15px; height: 15px; border: 1.5px solid var(--border); border-radius: 3px;
  display: flex; align-items: center; justify-content: center; font-size: 10px; font-style: normal;
  font-weight: 700; color: var(--on-side);
}
.ls-ms__opt--on .ls-ms__box { background: var(--side, var(--core)); border-color: var(--side, var(--core)); }
.ls-ms-drop-enter-active, .ls-ms-drop-leave-active { transition: opacity .18s ease, transform .18s ease; }
.ls-ms-drop-enter-from, .ls-ms-drop-leave-to { opacity: 0; transform: translateY(-6px); }
</style>