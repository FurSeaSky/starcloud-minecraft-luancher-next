<script setup lang="ts">
import { onMounted, ref, watch } from 'vue'

/**
 * LsTextareaAutoSize · 随内容自动增高的多行输入
 * 评论框、备注。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  placeholder?: string
  minRows?: number
  maxRows?: number
  disabled?: boolean
}>(), { placeholder: '', minRows: 2, maxRows: 10, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
}>()

const area = ref<HTMLTextAreaElement | null>(null)

function resize() {
  const el = area.value
  if (!el) return
  el.style.height = 'auto'
  const lineHeight = 1.6 * 13.5
  const padding = 20
  const min = props.minRows * lineHeight + padding
  const max = props.maxRows * lineHeight + padding
  el.style.height = `${Math.min(max, Math.max(min, el.scrollHeight))}px`
}

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLTextAreaElement).value)
}

watch(() => props.modelValue, resize)
onMounted(resize)
</script>

<template>
  <textarea
    ref="area"
    class="ls-ta-auto"
    :value="modelValue"
    :placeholder="placeholder"
    :disabled="disabled"
    rows="1"
    @input="onInput"
  />
</template>

<style scoped>
.ls-ta-auto {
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
  resize: none;
  overflow: hidden;
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-ta-auto::placeholder { color: var(--muted); opacity: .6; }
.ls-ta-auto:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ta-auto:disabled { opacity: .5; cursor: not-allowed; }
</style>