<script setup lang="ts">
/**
 * LsToolbar · 工具栏
 * 工具分组。
 */
withDefaults(defineProps<{
  sticky?: boolean
}>(), { sticky: false })
</script>

<template>
  <div class="ls-tb" :class="{ 'ls-tb--sticky': sticky }">
    <slot name="start" />
    <div class="ls-tb__spacer" />
    <slot name="end" />
    <slot />
  </div>
</template>

<style scoped>
.ls-tb { display: flex; align-items: center; gap: 8px; padding: 10px 12px; background: var(--card); border: 1px solid var(--border); border-radius: 4px; }
.ls-tb--sticky { position: sticky; top: 0; z-index: 40; }
.ls-tb__spacer { flex: 1; }
</style>