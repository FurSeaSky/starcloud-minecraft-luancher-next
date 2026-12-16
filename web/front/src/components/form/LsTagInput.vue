<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsTagInput · 标签输入
 * 回车生成标签的多值输入；关键词、收件人、技能标签。
 */
const props = withDefaults(defineProps<{
  modelValue: string[]
  placeholder?: string
  disabled?: boolean
  max?: number
}>(), { placeholder: '输入后回车', disabled: false, max: undefined })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string[]): void
  (e: 'change', v: string[]): void
}>()

const text = ref('')

function commit() {
  const v = text.value.trim()
  if (!v) return
  if (props.modelValue.includes(v)) { text.value = ''; return }
  if (props.max !== undefined && props.modelValue.length >= props.max) return
  const next = [...props.modelValue, v]
  emit('update:modelValue', next)
  emit('change', next)
  text.value = ''
}
function remove(i: number) {
  const next = props.modelValue.filter((_, idx) => idx !== i)
  emit('update:modelValue', next)
  emit('change', next)
}
function onKey(ev: KeyboardEvent) {
  if (ev.key === 'Enter' || ev.key === ',') {
    ev.preventDefault()
    commit()
  } else if (ev.key === 'Backspace' && !text.value && props.modelValue.length) {
    remove(props.modelValue.length - 1)
  }
}
</script>

<template>
  <div class="ls-tags" :class="{ 'ls-tags--disabled': disabled }">
    <span v-for="(tag, i) in modelValue" :key="tag" class="ls-tags__tag">
      {{ tag }}
      <button class="ls-tags__x" type="button" :disabled="disabled" @click="remove(i)">✕</button>
    </span>
    <input
      v-if="max === undefined || modelValue.length < max"
      v-model="text"
      class="ls-tags__input"
      :placeholder="placeholder"
      :disabled="disabled"
      @keydown="onKey"
      @blur="commit"
    >
  </div>
</template>

<style scoped>
.ls-tags {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 6px;
  padding: 6px 8px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  min-height: 38px;
  box-sizing: border-box;
  transition: border-color .2s ease, background .35s ease;
}
.ls-tags:focus-within { border-color: var(--side, var(--core)); }
.ls-tags--disabled { opacity: .5; }

.ls-tags__tag {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  padding: 3px 8px;
  border-radius: 999px;
  background: var(--side, var(--core));
  color: var(--on-side);
  font-size: 12px;
  font-weight: 600;
  transition: background var(--motion-switch-fade, .15s) ease, color .35s ease;
}
.ls-tags__x {
  border: none;
  background: transparent;
  color: inherit;
  font-size: 10px;
  cursor: pointer;
  padding: 0;
  opacity: .7;
  line-height: 1;
}
.ls-tags__x:hover { opacity: 1; }

.ls-tags__input {
  flex: 1;
  min-width: 80px;
  border: none;
  background: transparent;
  color: var(--text);
  font-size: 13px;
  font-family: inherit;
  padding: 4px 2px;
  transition: color .35s ease;
}
.ls-tags__input:focus { outline: none; }
.ls-tags__input::placeholder { color: var(--muted); opacity: .6; }
</style>