<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsRichTextEditor · 富文本编辑
 * 公告、文章、商品详情；基于 contenteditable。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
}>()

const editor = ref<HTMLElement | null>(null)

function exec(cmd: string, val?: string) {
  document.execCommand(cmd, false, val)
  sync()
}
function sync() {
  if (editor.value) emit('update:modelValue', editor.value.innerHTML)
}
</script>

<template>
  <div class="ls-rte" :class="{ 'ls-rte--disabled': disabled }">
    <div class="ls-rte__bar">
      <button type="button" title="加粗" @mousedown.prevent @click="exec('bold')"><b>B</b></button>
      <button type="button" title="斜体" @mousedown.prevent @click="exec('italic')"><i>I</i></button>
      <button type="button" title="下划线" @mousedown.prevent @click="exec('underline')"><u>U</u></button>
      <button type="button" title="无序列表" @mousedown.prevent @click="exec('insertUnorderedList')">•≡</button>
      <button type="button" title="有序列表" @mousedown.prevent @click="exec('insertOrderedList')">1≡</button>
    </div>
    <div
      ref="editor"
      class="ls-rte__body"
      contenteditable="true"
      :class="{ 'ls-rte__body--disabled': disabled }"
      v-html="modelValue"
      @input="sync"
    />
  </div>
</template>

<style scoped>
.ls-rte {
  border: 1px solid var(--border);
  border-radius: 4px;
  overflow: hidden;
  margin: 12px 0;
  background: var(--card);
}
.ls-rte--disabled { opacity: .6; pointer-events: none; }

.ls-rte__bar {
  display: flex;
  gap: 4px;
  padding: 6px;
  border-bottom: 1px solid var(--border);
  background: var(--bg-deep);
}
.ls-rte__bar button {
  font-family: inherit;
  font-size: 12.5px;
  min-width: 30px;
  padding: 4px 8px;
  border: 1px solid transparent;
  border-radius: 3px;
  background: transparent;
  color: var(--text);
  cursor: pointer;
  transition: all .15s ease;
}
.ls-rte__bar button:hover { background: var(--card); border-color: var(--border); }

.ls-rte__body {
  padding: 12px 16px;
  min-height: 180px;
  font-size: 13.5px;
  line-height: 1.8;
  color: var(--text);
  outline: none;
  transition: color .35s ease;
}
.ls-rte__body--disabled { cursor: not-allowed; }
.ls-rte__body:empty::before {
  content: attr(data-placeholder, '请输入内容…');
  color: var(--muted);
  opacity: .6;
}
.ls-rte__body :deep(ul) { padding-left: 20px; }
.ls-rte__body :deep(ol) { padding-left: 20px; }
</style>