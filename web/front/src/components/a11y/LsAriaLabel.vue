<script setup lang="ts">
/**
 * LsAriaLabel · 语义标签封装
 */
withDefaults(defineProps<{
  label?: string
  role?: string
}>(), { label: '', role: '' })
</script>

<template>
  <span class="ls-al" :aria-label="label" :role="role"><slot /></span>
</template>

<style scoped>
.ls-al { display: inline-block; }
</style>