<script setup lang="ts">
/**
 * LsCenter · 居中容器
 */
withDefaults(defineProps<{
  inline?: boolean
}>(), { inline: false })
</script>

<template>
  <div class="ls-center" :class="{ 'ls-center--inline': inline }"><slot /></div>
</template>

<style scoped>
.ls-center { display: flex; align-items: center; justify-content: center; }
.ls-center--inline { display: inline-flex; }
</style>