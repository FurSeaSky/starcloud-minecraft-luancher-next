<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsCodeEditor · 代码编辑
 * 配置、脚本、JSON；等宽字体 + 行号 + Tab 缩进。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  language?: string
  rows?: number
  readonly?: boolean
  disabled?: boolean
}>(), { language: 'text', rows: 12, readonly: false, disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
}>()

const lineCount = computed(() => props.modelValue.split('\n').length)

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLTextAreaElement).value)
}
function onKey(ev: KeyboardEvent) {
  if (ev.key !== 'Tab') return
  ev.preventDefault()
  const el = ev.target as HTMLTextAreaElement
  const start = el.selectionStart
  const end = el.selectionEnd
  const next = props.modelValue.slice(0, start) + '  ' + props.modelValue.slice(end)
  emit('update:modelValue', next)
  requestAnimationFrame(() => {
    el.selectionStart = el.selectionEnd = start + 2
  })
}
</script>

<template>
  <div class="ls-code" :class="{ 'ls-code--disabled': disabled }">
    <div class="ls-code__gutter">
      <span v-for="n in lineCount" :key="n">{{ n }}</span>
    </div>
    <textarea
      class="ls-code__area"
      :value="modelValue"
      :rows="rows"
      :readonly="readonly || disabled"
      :spellcheck="false"
      :aria-label="language"
      wrap="off"
      @input="onInput"
      @keydown="onKey"
    />
  </div>
</template>

<style scoped>
.ls-code {
  display: flex;
  border: 1px solid var(--border);
  border-radius: 4px;
  background: var(--bg-deep);
  overflow: hidden;
  margin: 12px 0;
}
.ls-code--disabled { opacity: .6; }

.ls-code__gutter {
  flex: none;
  display: flex;
  flex-direction: column;
  align-items: flex-end;
  padding: 12px 10px;
  font-family: 'SFMono-Regular', Consolas, 'Liberation Mono', monospace;
  font-size: 12.5px;
  line-height: 1.7;
  color: var(--muted);
  background: var(--card);
  border-right: 1px solid var(--border);
  user-select: none;
  min-width: 28px;
  text-align: right;
}

.ls-code__area {
  flex: 1;
  min-width: 0;
  box-sizing: border-box;
  padding: 12px 14px;
  border: none;
  background: transparent;
  color: var(--text);
  font-family: 'SFMono-Regular', Consolas, 'Liberation Mono', monospace;
  font-size: 12.5px;
  line-height: 1.7;
  resize: vertical;
  white-space: pre;
  overflow: auto;
  transition: color .35s ease;
}
.ls-code__area:focus { outline: none; }
</style>