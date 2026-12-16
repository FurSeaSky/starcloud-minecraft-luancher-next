<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsOtpInput · 分格验证码输入
 * 登录、支付二次验证。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  length?: number
  disabled?: boolean
}>(), { length: 6, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'complete', v: string): void
}>()

const inputs = ref<HTMLInputElement[]>([])

function setInput(el: Element | null, i: number) {
  if (el instanceof HTMLInputElement) inputs.value[i] = el
}

function onInput(i: number, ev: Event) {
  const el = ev.target as HTMLInputElement
  const digit = el.value.replace(/\D/g, '').slice(-1)
  el.value = digit
  const chars = props.modelValue.padEnd(props.length, ' ').split('')
  chars[i] = digit
  let next = chars.join('').trim()
  if (next.length > i) next = next.slice(0, i + 1)
  emit('update:modelValue', next)
  if (digit && i < props.length - 1) inputs.value[i + 1]?.focus()
  if (next.length === props.length) emit('complete', next)
}
function onKey(i: number, ev: KeyboardEvent) {
  if (ev.key === 'Backspace' && !(ev.target as HTMLInputElement).value && i > 0) {
    inputs.value[i - 1]?.focus()
  }
}
function onPaste(ev: ClipboardEvent) {
  ev.preventDefault()
  const text = ev.clipboardData?.getData('text').replace(/\D/g, '').slice(0, props.length) ?? ''
  if (!text) return
  emit('update:modelValue', text)
  if (text.length === props.length) emit('complete', text)
}
</script>

<template>
  <div class="ls-otp" :class="{ 'ls-otp--disabled': disabled }">
    <input
      v-for="i in length"
      :key="i"
      :ref="(el) => setInput(el as Element | null, i - 1)"
      class="ls-otp__cell"
      type="text"
      inputmode="numeric"
      maxlength="2"
      :value="modelValue[i - 1] ?? ''"
      :disabled="disabled"
      @input="onInput(i - 1, $event)"
      @keydown="onKey(i - 1, $event)"
      @paste="onPaste"
    >
  </div>
</template>

<style scoped>
.ls-otp {
  display: flex;
  gap: 8px;
  margin: 12px 0;
}
.ls-otp--disabled { opacity: .5; }

.ls-otp__cell {
  width: 40px;
  height: 46px;
  box-sizing: border-box;
  text-align: center;
  font-size: 18px;
  font-weight: 700;
  font-family: inherit;
  font-variant-numeric: tabular-nums;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  color: var(--heading);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-otp__cell:focus { outline: none; border-color: var(--side, var(--core)); box-shadow: 0 0 0 2px color-mix(in srgb, var(--side, var(--core)) 18%, transparent); }
.ls-otp__cell:disabled { cursor: not-allowed; }
</style>