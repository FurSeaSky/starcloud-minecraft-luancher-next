<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsEmailInput · 邮箱输入
 * 带邮箱格式校验；注册、通知设置。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  label?: string
  placeholder?: string
  disabled?: boolean
}>(), { label: '', placeholder: 'name@example.com', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'blur', v: string): void
}>()

const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]+$/

const status = computed<'default' | 'error' | 'success'>(() => {
  if (!props.modelValue) return 'default'
  return EMAIL_RE.test(props.modelValue) ? 'success' : 'error'
})

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLInputElement).value)
}
</script>

<template>
  <div class="ls-email" :class="`ls-email--${status}`">
    <label v-if="label" class="ls-email__label">{{ label }}</label>
    <input
      class="ls-email__input"
      type="email"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
      @blur="emit('blur', modelValue)"
    >
    <p v-if="status !== 'default'" class="ls-email__msg">
      {{ status === 'error' ? '邮箱格式不正确' : '邮箱格式正确' }}
    </p>
  </div>
</template>

<style scoped>
.ls-email { margin: 12px 0; }

.ls-email__label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  margin-bottom: 5px;
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-email__input {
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
.ls-email__input::placeholder { color: var(--muted); opacity: .6; }
.ls-email__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-email__input:disabled { opacity: .5; cursor: not-allowed; }

.ls-email--error .ls-email__input { border-color: var(--error); }
.ls-email--success .ls-email__input { border-color: var(--success); }

.ls-email__msg {
  font-size: 11.5px;
  margin: 5px 0 0;
  font-weight: 600;
}
.ls-email--error .ls-email__msg { color: var(--error); }
.ls-email--success .ls-email__msg { color: var(--success); }
</style>