<script setup lang="ts">
/**
 * LsStickyHeader · 吸顶头部
 */
withDefaults(defineProps<{
  top?: number
}>(), { top: 0 })
</script>

<template>
  <div class="ls-sh" :style="{ top: `${top}px` }"><slot /></div>
</template>

<style scoped>
.ls-sh { position: sticky; z-index: 100; background: var(--card); }
</style>