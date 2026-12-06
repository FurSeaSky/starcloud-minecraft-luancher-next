<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsTransfer · 左右穿梭选择
 * 权限分配、成员增减。
 */
export interface LsTransferItem {
  value: string | number
  label: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: (string | number)[]
  data?: LsTransferItem[]
  leftTitle?: string
  rightTitle?: string
}>(), { data: () => [], leftTitle: '可选', rightTitle: '已选' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[]): void
  (e: 'change', v: (string | number)[]): void
}>()

const left = computed(() => props.data.filter(d => !props.modelValue.includes(d.value)))
const right = computed(() => props.data.filter(d => props.modelValue.includes(d.value)))
const leftSel = ref<(string | number)[]>([])
const rightSel = ref<(string | number)[]>([])

function toRight() {
  emit('update:modelValue', [...props.modelValue, ...leftSel.value])
  emit('change', [...props.modelValue, ...leftSel.value])
  leftSel.value = []
}
function toLeft() {
  const keep = props.modelValue.filter(v => !rightSel.value.includes(v))
  emit('update:modelValue', keep)
  emit('change', keep)
  rightSel.value = []
}
function toggleLeft(v: string | number) {
  if (leftSel.value.includes(v)) leftSel.value = leftSel.value.filter(x => x !== v)
  else leftSel.value = [...leftSel.value, v]
}
function toggleRight(v: string | number) {
  if (rightSel.value.includes(v)) rightSel.value = rightSel.value.filter(x => x !== v)
  else rightSel.value = [...rightSel.value, v]
}
</script>

<template>
  <div class="ls-tf">
    <div class="ls-tf__box">
      <div class="ls-tf__head">{{ leftTitle }}</div>
      <ul class="ls-tf__list">
        <li
          v-for="d in left"
          :key="d.value"
          class="ls-tf__item"
          :class="{ 'ls-tf__item--on': leftSel.includes(d.value), 'ls-tf__item--disabled': d.disabled }"
          @click="!d.disabled && toggleLeft(d.value)"
        >{{ d.label }}</li>
      </ul>
    </div>
    <div class="ls-tf__ops">
      <button class="ls-tf__btn" type="button" :disabled="!leftSel.length" @click="toRight">›</button>
      <button class="ls-tf__btn" type="button" :disabled="!rightSel.length" @click="toLeft">‹</button>
    </div>
    <div class="ls-tf__box">
      <div class="ls-tf__head">{{ rightTitle }}</div>
      <ul class="ls-tf__list">
        <li
          v-for="d in right"
          :key="d.value"
          class="ls-tf__item"
          :class="{ 'ls-tf__item--on': rightSel.includes(d.value) }"
          @click="toggleRight(d.value)"
        >{{ d.label }}</li>
      </ul>
    </div>
  </div>
</template>

<style scoped>
.ls-tf { display: flex; align-items: stretch; gap: 10px; margin: 12px 0; }
.ls-tf__box {
  flex: 1; min-width: 0; display: flex; flex-direction: column;
  border: 1px solid var(--border); border-radius: 4px; background: var(--card); overflow: hidden;
}
.ls-tf__head { padding: 8px 12px; font-size: 11px; font-weight: 700; letter-spacing: .06em; text-transform: uppercase; color: var(--muted); border-bottom: 1px solid var(--border); }
.ls-tf__list { margin: 0; padding: 6px; list-style: none; max-height: 260px; overflow: auto; }
.ls-tf__item { padding: 8px 12px; border-radius: 3px; font-size: 13px; color: var(--text); cursor: pointer; transition: background .15s ease; }
.ls-tf__item:hover { background: var(--bg-deep); }
.ls-tf__item--on { background: var(--side, var(--core)); color: var(--on-side); }
.ls-tf__item--disabled { opacity: .4; pointer-events: none; }
.ls-tf__ops { display: flex; flex-direction: column; justify-content: center; gap: 8px; }
.ls-tf__btn {
  width: 32px; height: 32px; border-radius: 3px; border: 1px solid var(--border);
  background: var(--card); color: var(--text); font-size: 16px; font-family: inherit; cursor: pointer;
  transition: all .15s ease;
}
.ls-tf__btn:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-tf__btn:disabled { opacity: .35; cursor: not-allowed; }
</style>