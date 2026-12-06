<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsUrlInput · URL 输入
 * 带 URL 格式校验；链接配置、回调地址。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  label?: string
  placeholder?: string
  disabled?: boolean
}>(), { label: '', placeholder: 'https://example.com', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
}>()

const valid = computed(() => {
  if (!props.modelValue) return null
  try {
    new URL(props.modelValue)
    return true
  } catch {
    return false
  }
})

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLInputElement).value)
}
</script>

<template>
  <div class="ls-url" :class="valid === null ? '' : valid ? 'ls-url--ok' : 'ls-url--bad'">
    <label v-if="label" class="ls-url__label">{{ label }}</label>
    <input
      class="ls-url__input"
      type="url"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
    >
  </div>
</template>

<style scoped>
.ls-url { margin: 12px 0; }

.ls-url__label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  margin-bottom: 5px;
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-url__input {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-url__input::placeholder { color: var(--muted); opacity: .6; }
.ls-url__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-url__input:disabled { opacity: .5; cursor: not-allowed; }

.ls-url--bad .ls-url__input { border-color: var(--error); }
.ls-url--ok .ls-url__input { border-color: var(--success); }
</style>