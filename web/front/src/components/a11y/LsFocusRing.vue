<script setup lang="ts">
/**
 * LsFocusRing · 焦点环
 */
</script>

<template>
  <span class="ls-fr" tabindex="0"><slot /></span>
</template>

<style scoped>
.ls-fr { outline: none; border-radius: 4px; }
.ls-fr:focus-visible { box-shadow: 0 0 0 2px var(--side, var(--core)); }
</style>