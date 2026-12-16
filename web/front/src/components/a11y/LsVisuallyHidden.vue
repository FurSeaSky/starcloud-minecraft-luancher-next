<script setup lang="ts">
/**
 * LsVisuallyHidden · 视觉隐藏
 * 仅读屏可见。
 */
withDefaults(defineProps<{
  as?: string
}>(), { as: 'span' })
</script>

<template>
  <component :is="as" class="ls-vh"><slot /></component>
</template>

<style scoped>
.ls-vh { position: absolute; width: 1px; height: 1px; padding: 0; margin: -1px; overflow: hidden; clip: rect(0, 0, 0, 0); white-space: nowrap; border: 0; }
</style>