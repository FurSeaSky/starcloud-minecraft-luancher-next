<script setup lang="ts">
import { onBeforeUnmount, ref } from 'vue'

/**
 * LsCopyText · 可复制文本（含反馈）
 * 密钥、链接、ID。
 */
const props = withDefaults(defineProps<{
  text: string
  disabled?: boolean
  /** 成功提示文案 */
  doneText?: string
}>(), { disabled: false, doneText: '已复制' })

const copied = ref(false)
let timer: ReturnType<typeof setTimeout> | null = null

async function copy() {
  if (props.disabled) return
  try {
    await navigator.clipboard.writeText(props.text)
  } catch {
    const ta = document.createElement('textarea')
    ta.value = props.text
    document.body.appendChild(ta)
    ta.select()
    document.execCommand('copy')
    ta.remove()
  }
  copied.value = true
  if (timer) clearTimeout(timer)
  timer = setTimeout(() => { copied.value = false }, 1800)
}

onBeforeUnmount(() => {
  if (timer) clearTimeout(timer)
})
</script>

<template>
  <div class="ls-copy" :class="{ 'ls-copy--disabled': disabled }">
    <code class="ls-copy__text">{{ text }}</code>
    <button
      class="ls-copy__btn"
      :class="{ 'ls-copy__btn--done': copied }"
      type="button"
      :disabled="disabled"
      @click="copy"
    >
      {{ copied ? doneText : '复制' }}
    </button>
  </div>
</template>

<style scoped>
.ls-copy {
  display: inline-flex;
  align-items: center;
  gap: 10px;
  padding: 8px 10px 8px 12px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--bg-deep);
  max-width: 100%;
  transition: background .35s ease, border-color .35s ease;
}
.ls-copy--disabled { opacity: .55; }

.ls-copy__text {
  font-size: 12.5px;
  color: var(--text);
  font-variant-numeric: tabular-nums;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  transition: color .35s ease;
}

.ls-copy__btn {
  flex: none;
  font-family: inherit;
  font-size: 12px;
  font-weight: 600;
  padding: 5px 12px;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--side-text, var(--text));
  cursor: pointer;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-copy__btn:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-copy__btn--done {
  background: var(--success);
  border-color: var(--success);
  color: var(--on-side);
}
</style>