<script setup lang="ts">
/**
 * LsSpacer · 弹性占位
 * Flex 撑开。
 */
withDefaults(defineProps<{
  grow?: number
}>(), { grow: 1 })
</script>

<template>
  <span class="ls-spacer" :style="{ flexGrow: grow }" />
</template>

<style scoped>
.ls-spacer { display: block; }
</style>