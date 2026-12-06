<script setup lang="ts">
/**
 * LsTextarea · 多行文本输入
 * 备注、描述、反馈等长文本。
 */
withDefaults(defineProps<{
  modelValue: string
  label?: string
  placeholder?: string
  rows?: number
  maxlength?: number
  disabled?: boolean
  readonly?: boolean
}>(), { label: '', placeholder: '', rows: 4, maxlength: undefined, disabled: false, readonly: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
}>()

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLTextAreaElement).value)
}
</script>

<template>
  <div class="ls-textarea">
    <label v-if="label" class="ls-textarea__label">{{ label }}</label>
    <textarea
      class="ls-textarea__control"
      :value="modelValue"
      :placeholder="placeholder"
      :rows="rows"
      :maxlength="maxlength"
      :disabled="disabled"
      :readonly="readonly"
      @input="onInput"
    />
  </div>
</template>

<style scoped>
.ls-textarea { margin: 12px 0; }

.ls-textarea__label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  margin-bottom: 5px;
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-textarea__control {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  line-height: 1.6;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  resize: vertical;
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-textarea__control::placeholder { color: var(--muted); opacity: .6; }
.ls-textarea__control:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-textarea__control:disabled { opacity: .5; cursor: not-allowed; }
.ls-textarea__control:read-only { opacity: .85; }
</style>