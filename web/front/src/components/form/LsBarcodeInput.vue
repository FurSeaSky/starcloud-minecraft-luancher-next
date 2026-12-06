<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsBarcodeInput · 条码输入
 * 库存、物流录入；含条码样式预览。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  disabled?: boolean
}>(), { placeholder: '扫描或输入条码', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const bars = computed(() => {
  const chars = props.modelValue.split('')
  const widths = chars.map(c => 1 + (c.charCodeAt(0) % 4))
  return widths
})

function onInput(ev: Event) {
  const v = (ev.target as HTMLInputElement).value.replace(/[^0-9A-Za-z]/g, '')
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-barcode" :class="{ 'ls-barcode--disabled': disabled }">
    <input
      class="ls-barcode__input"
      type="text"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      @input="onInput"
    >
    <div v-if="modelValue" class="ls-barcode__preview">
      <i
        v-for="(w, i) in bars"
        :key="i"
        class="ls-barcode__bar"
        :style="{ width: `${w}px` }"
      />
    </div>
  </div>
</template>

<style scoped>
.ls-barcode { margin: 10px 0; }

.ls-barcode__input {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  letter-spacing: .06em;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-barcode__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-barcode__input::placeholder { color: var(--muted); opacity: .6; }

.ls-barcode__preview {
  display: flex;
  align-items: stretch;
  height: 46px;
  gap: 2px;
  padding: 10px 8px;
  margin-top: 8px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: #fff;
  overflow: hidden;
}
.ls-barcode__bar {
  flex: none;
  background: #111;
  border-radius: 0;
}
</style>