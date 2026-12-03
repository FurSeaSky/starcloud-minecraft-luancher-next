<script setup lang="ts">
/**
 * LsInput · 输入框
 * 标签 + 输入 + 状态提示信息（error / success）。
 */
withDefaults(defineProps<{
  modelValue: string | number
  label?: string
  /** 校验状态：default 无强调 | error 错误 | success 成功 */
  status?: 'default' | 'error' | 'success'
  /** 状态说明文字（由使用方注入） */
  message?: string
  type?: string
  placeholder?: string
  disabled?: boolean
}>(), {
  label: '', status: 'default', message: '',
  type: 'text', placeholder: '', disabled: false,
})

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'enter', v: string): void
}>()

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLInputElement).value)
}
function onKeydown(ev: KeyboardEvent) {
  if (ev.key === 'Enter') emit('enter', (ev.target as HTMLInputElement).value)
}
</script>

<template>
  <div class="ls-field" :class="status !== 'default' ? `ls-field--${status}` : ''">
    <label v-if="label" class="ls-field__label">{{ label }}</label>
    <input
      class="ls-field__input"
      :type="type"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
      @keydown="onKeydown"
    >
    <p v-if="message" class="ls-field__msg">{{ message }}</p>
  </div>
</template>

<style scoped>
.ls-field { margin: 12px 0; }

.ls-field__label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  margin-bottom: 5px;
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-field__input {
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
.ls-field__input::placeholder { color: var(--muted); opacity: .6; }
.ls-field__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-field__input:disabled { opacity: .5; cursor: not-allowed; }

.ls-field--error .ls-field__input {
  border-color: var(--error);
  border-width: 2px;
  padding: 9px 11px;
}
.ls-field--success .ls-field__input {
  border-color: var(--success);
  border-width: 2px;
  padding: 9px 11px;
}

.ls-field__msg {
  font-size: 11.5px;
  margin: 5px 0 0;
  font-weight: 600;
}
.ls-field--error .ls-field__msg { color: var(--error); }
.ls-field--success .ls-field__msg { color: var(--success); }
</style>
