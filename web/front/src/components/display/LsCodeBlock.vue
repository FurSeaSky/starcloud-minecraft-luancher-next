<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsCodeBlock · 代码块
 * 文档、示例。
 */
withDefaults(defineProps<{
  language?: string
  code: string
  title?: string
}>(), { language: '', title: '' })

const copied = ref(false)
async function copy() {
  try {
    await navigator.clipboard.writeText(document.querySelector('.ls-cb__code')?.textContent ?? '')
    copied.value = true
    setTimeout(() => (copied.value = false), 1500)
  } catch { /* ignore */ }
}
</script>

<template>
  <div class="ls-cb">
    <div class="ls-cb__head">
      <span class="ls-cb__lang">{{ language || title || 'code' }}</span>
      <button class="ls-cb__copy" type="button" @click="copy">{{ copied ? '已复制' : '复制' }}</button>
    </div>
    <pre class="ls-cb__code"><code>{{ code }}</code></pre>
  </div>
</template>

<style scoped>
.ls-cb { border: 1px solid var(--border); border-radius: 4px; overflow: hidden; background: var(--bg-deep); }
.ls-cb__head { display: flex; align-items: center; justify-content: space-between; padding: 6px 12px; border-bottom: 1px solid var(--border); }
.ls-cb__lang { font-size: 12px; font-weight: 700; color: var(--muted); text-transform: uppercase; letter-spacing: .04em; }
.ls-cb__copy { border: 1px solid var(--border); background: transparent; color: var(--muted); font-size: 11px; padding: 3px 10px; border-radius: 3px; cursor: pointer; font-family: inherit; }
.ls-cb__copy:hover { color: var(--text); border-color: var(--side, var(--core)); }
.ls-cb__code { margin: 0; padding: 14px; overflow: auto; font-size: 13px; line-height: 1.6; color: var(--text); font-family: 'SFMono-Regular', Consolas, 'Liberation Mono', Menlo, monospace; }
</style>