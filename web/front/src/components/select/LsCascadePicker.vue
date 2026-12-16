<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsCascadePicker · 移动端级联选择
 * 移动端省市区。
 */
export interface LsCascadeNode {
  value: string | number
  label: string
  children?: LsCascadeNode[]
}

const props = withDefaults(defineProps<{
  modelValue: (string | number)[]
  options?: LsCascadeNode[]
  disabled?: boolean
}>(), { options: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[]): void
  (e: 'change', v: (string | number)[]): void
}>()

const stack = ref<LsCascadeNode[]>([{ value: 'root', label: '全部', children: props.options }])

function push(n: LsCascadeNode) {
  if (props.disabled) return
  if (n.children?.length) {
    stack.value.push(n)
    emit('update:modelValue', stack.value.slice(1).map(s => s.value))
    emit('change', stack.value.slice(1).map(s => s.value))
  } else {
    const path = stack.value.slice(1).map(s => s.value).concat(n.value)
    emit('update:modelValue', path)
    emit('change', path)
  }
}
function back() {
  if (stack.value.length > 1) stack.value.pop()
}
</script>

<template>
  <div class="ls-cpk" :class="{ 'ls-cpk--disabled': disabled }">
    <div class="ls-cpk__list">
      <button
        v-for="n in stack[stack.length - 1].children"
        :key="n.value"
        class="ls-cpk__item"
        type="button"
        @click="push(n)"
      >
        <span>{{ n.label }}</span>
        <i v-if="n.children?.length" class="ls-cpk__next">›</i>
      </button>
    </div>
    <button v-if="stack.length > 1" class="ls-cpk__back" type="button" @click="back">‹ 返回上一级</button>
  </div>
</template>

<style scoped>
.ls-cpk { margin: 12px 0; }
.ls-cpk--disabled { opacity: .5; pointer-events: none; }
.ls-cpk__list {
  border: 1px solid var(--border); border-radius: 4px; background: var(--card);
  max-height: 320px; overflow: auto; padding: 6px;
}
.ls-cpk__item {
  width: 100%; display: flex; align-items: center; justify-content: space-between; gap: 10px;
  padding: 12px; border: none; border-radius: 3px; background: transparent; color: var(--text);
  font-size: 14px; font-family: inherit; cursor: pointer; text-align: left; transition: background .15s ease;
}
.ls-cpk__item:hover { background: var(--bg-deep); }
.ls-cpk__next { font-style: normal; color: var(--muted); font-size: 16px; }
.ls-cpk__back {
  margin-top: 8px; padding: 8px 14px; border: 1px solid var(--border); border-radius: 3px;
  background: transparent; color: var(--muted); font-size: 12.5px; font-family: inherit; cursor: pointer;
  transition: all .15s ease;
}
.ls-cpk__back:hover { border-color: var(--side, var(--core)); color: var(--text); }
</style>