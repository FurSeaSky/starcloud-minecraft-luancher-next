<script setup lang="ts">
/**
 * LsLiveRegion · 动态播报
 */
withDefaults(defineProps<{
  polite?: boolean
  text?: string
}>(), { polite: true, text: '' })
</script>

<template>
  <span class="ls-lr" :aria-live="polite ? 'polite' : 'assertive'" role="status">{{ text }}<slot /></span>
</template>

<style scoped>
.ls-lr { position: absolute; width: 1px; height: 1px; padding: 0; margin: -1px; overflow: hidden; clip: rect(0, 0, 0, 0); white-space: nowrap; border: 0; }
</style>