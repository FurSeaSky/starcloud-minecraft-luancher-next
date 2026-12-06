<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsMarkdownEditor · Markdown 编辑 + 预览
 * 技术文档、Issue 描述。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{ (e: 'update:modelValue', v: string): void }>()

const mode = ref<'write' | 'preview'>('write')

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLTextAreaElement).value)
}

const rendered = computed(() => renderMarkdown(props.modelValue))

function renderMarkdown(src: string): string {
  return src
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/^### (.*)$/gm, '<h4>$1</h4>')
    .replace(/^## (.*)$/gm, '<h3>$1</h3>')
    .replace(/^# (.*)$/gm, '<h2>$1</h2>')
    .replace(/\*\*(.+?)\*\*/g, '<strong>$1</strong>')
    .replace(/\*(.+?)\*/g, '<em>$1</em>')
    .replace(/`([^`]+)`/g, '<code>$1</code>')
    .replace(/^- (.*)$/gm, '<li>$1</li>')
    .replace(/\n/g, '<br/>')
}
</script>

<template>
  <div class="ls-md" :class="{ 'ls-md--disabled': disabled }">
    <div class="ls-md__bar">
      <button class="ls-md__tab" :class="{ 'ls-md__tab--on': mode === 'write' }" type="button" @click="mode = 'write'">编辑</button>
      <button class="ls-md__tab" :class="{ 'ls-md__tab--on': mode === 'preview' }" type="button" @click="mode = 'preview'">预览</button>
    </div>
    <textarea
      v-if="mode === 'write'"
      class="ls-md__area"
      :value="modelValue"
      :disabled="disabled"
      rows="10"
      placeholder="支持 # 标题、**加粗**、*斜体*、`代码`、- 列表"
      @input="onInput"
    />
    <div v-else class="ls-md__preview" v-html="rendered" />
  </div>
</template>

<style scoped>
.ls-md {
  border: 1px solid var(--border);
  border-radius: 4px;
  overflow: hidden;
  margin: 12px 0;
  background: var(--card);
}
.ls-md--disabled { opacity: .6; }

.ls-md__bar {
  display: flex;
  gap: 2px;
  padding: 6px;
  border-bottom: 1px solid var(--border);
  background: var(--bg-deep);
}
.ls-md__tab {
  font-family: inherit;
  font-size: 12px;
  font-weight: 600;
  padding: 5px 14px;
  border: none;
  border-radius: 3px;
  background: transparent;
  color: var(--muted);
  cursor: pointer;
  transition: color .2s ease, background .15s ease;
}
.ls-md__tab--on {
  background: var(--card);
  color: var(--text);
}

.ls-md__area {
  width: 100%;
  box-sizing: border-box;
  padding: 12px 14px;
  border: none;
  background: transparent;
  color: var(--text);
  font-family: 'SFMono-Regular', Consolas, 'Liberation Mono', monospace;
  font-size: 13px;
  line-height: 1.7;
  resize: vertical;
  min-height: 200px;
  transition: color .35s ease;
}
.ls-md__area:focus { outline: none; }

.ls-md__preview {
  padding: 12px 16px;
  font-size: 13.5px;
  line-height: 1.8;
  color: var(--text);
  min-height: 200px;
  transition: color .35s ease;
}
.ls-md__preview :deep(code) {
  font-family: 'SFMono-Regular', Consolas, monospace;
  font-size: 12px;
  background: var(--bg-deep);
  padding: 1px 5px;
  border-radius: 3px;
}
.ls-md__preview :deep(li) { margin-left: 18px; }
</style>