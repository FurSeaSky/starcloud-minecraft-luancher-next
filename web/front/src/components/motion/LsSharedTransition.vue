<script setup lang="ts">
/**
 * LsSharedTransition · 共享元素过渡
 * 提供命名容器供页面转场。
 */
withDefaults(defineProps<{
  id?: string
}>(), { id: '' })
</script>

<template>
  <div class="ls-st" :data-shared-id="id"><slot /></div>
</template>

<style scoped>
.ls-st { display: contents; }
</style>