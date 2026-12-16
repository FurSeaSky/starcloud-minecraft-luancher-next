<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsQrScanInput · 扫码输入
 * 扫码登录、扫码录入；输入扫描内容。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '扫描或粘贴二维码内容', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'scan', v: string): void
}>()

const valid = computed(() => props.modelValue.length > 0)

function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value
  emit('update:modelValue', v)
  if (v) emit('scan', v)
}
</script>

<template>
  <div class="ls-qr" :class="{ 'ls-qr--disabled': disabled }">
    <i class="ls-qr__glyph" :class="{ 'ls-qr__glyph--on': valid }" />
    <input
      class="ls-qr__input"
      type="text"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
    >
    <span v-if="valid" class="ls-qr__ok">✓</span>
  </div>
</template>

<style scoped>
.ls-qr {
  display: flex;
  align-items: center;
  gap: 10px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  padding: 0 12px;
  transition: border-color .2s ease, background .35s ease;
}
.ls-qr:focus-within { border-color: var(--side, var(--core)); }
.ls-qr--disabled { opacity: .5; }

.ls-qr__glyph {
  flex: none;
  width: 16px;
  height: 16px;
  border: 1.5px solid var(--muted);
  border-radius: 2px;
  position: relative;
  transition: border-color .2s ease;
}
.ls-qr__glyph::before,
.ls-qr__glyph::after {
  content: '';
  position: absolute;
  width: 4px;
  height: 4px;
  border: 1.5px solid var(--muted);
}
.ls-qr__glyph::before { top: -1.5px; left: -1.5px; border-right: none; border-bottom: none; }
.ls-qr__glyph::after { bottom: -1.5px; right: -1.5px; border-left: none; border-top: none; }
.ls-qr__glyph--on { border-color: var(--side, var(--core)); }
.ls-qr__glyph--on::before,
.ls-qr__glyph--on::after { border-color: var(--side, var(--core)); }

.ls-qr__input {
  flex: 1;
  min-width: 0;
  padding: 10px 0;
  border: none;
  background: transparent;
  color: var(--text);
  font-size: 13.5px;
  font-family: inherit;
  transition: color .35s ease;
}
.ls-qr__input:focus { outline: none; }
.ls-qr__input::placeholder { color: var(--muted); opacity: .6; }

.ls-qr__ok {
  flex: none;
  font-size: 13px;
  font-weight: 700;
  color: var(--success);
}
</style>