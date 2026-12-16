<script setup lang="ts">
/**
 * LsScrollbar · 滚动区域
 * 自定义滚动条。
 */
withDefaults(defineProps<{
  maxHeight?: string
}>(), { maxHeight: '240px' })
</script>

<template>
  <div class="ls-scroll" :style="{ maxHeight }"><slot /></div>
</template>

<style scoped>
.ls-scroll { overflow-y: auto; }
.ls-scroll::-webkit-scrollbar { width: 8px; }
.ls-scroll::-webkit-scrollbar-thumb { background: var(--border); border-radius: 4px; }
.ls-scroll::-webkit-scrollbar-thumb:hover { background: var(--muted); }
</style>