<script setup lang="ts">
/**
 * LsPageFooter · 页脚操作栏
 * 吸底操作。
 */
withDefaults(defineProps<{
  sticky?: boolean
}>(), { sticky: false })
</script>

<template>
  <footer class="ls-pf" :class="{ 'ls-pf--sticky': sticky }"><slot /></footer>
</template>

<style scoped>
.ls-pf { display: flex; align-items: center; justify-content: flex-end; gap: 10px; padding: 12px 16px; border-top: 1px solid var(--border); }
.ls-pf--sticky { position: sticky; bottom: 0; background: var(--card); z-index: 100; }
</style>