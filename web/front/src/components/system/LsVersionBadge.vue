<script setup lang="ts">
/**
 * LsVersionBadge · 版本标记
 */
withDefaults(defineProps<{
  version?: string
  label?: string
}>(), { version: 'v1.0.0', label: '' })
</script>

<template>
  <span class="ls-vb">{{ label }}<span class="ls-vb__ver">{{ version }}</span></span>
</template>

<style scoped>
.ls-vb { display: inline-flex; align-items: center; gap: 6px; font-size: 12px; color: var(--muted); }
.ls-vb__ver { padding: 2px 7px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; font-family: monospace; }
</style>