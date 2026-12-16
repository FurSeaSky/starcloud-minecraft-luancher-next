<script setup lang="ts">
/**
 * LsContainer · 内容容器
 * 最大宽度容器。
 */
withDefaults(defineProps<{
  maxWidth?: string
  center?: boolean
}>(), { maxWidth: '1200px', center: true })
</script>

<template>
  <div class="ls-container" :style="{ maxWidth, margin: center ? '0 auto' : undefined }">
    <slot />
  </div>
</template>

<style scoped>
.ls-container { width: 100%; box-sizing: border-box; padding-left: 16px; padding-right: 16px; }
</style>