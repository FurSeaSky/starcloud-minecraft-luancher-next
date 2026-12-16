<script setup lang="ts">
/**
 * LsCode · 行内代码
 * 文档行内片段。
 */
withDefaults(defineProps<{
  copyable?: boolean
}>(), { copyable: false })
</script>

<template>
  <code class="ls-code"><slot /></code>
</template>

<style scoped>
.ls-code { padding: 2px 6px; font-size: 12.5px; font-family: 'SFMono-Regular', Consolas, Menlo, monospace; background: var(--bg-deep); border: 1px solid var(--border); border-radius: 3px; color: var(--text); }
</style>