<script setup lang="ts">
/**
 * LsErrorCross · 错误叉号动画
 * 失败反馈。
 */
withDefaults(defineProps<{
  size?: number
}>(), { size: 56 })
</script>

<template>
  <svg class="ls-ec" :width="size" :height="size" viewBox="0 0 52 52">
    <circle class="ls-ec__circle" cx="26" cy="26" r="24" fill="none" />
    <path class="ls-ec__x1" fill="none" d="M18 18l16 16" />
    <path class="ls-ec__x2" fill="none" d="M34 18L18 34" />
  </svg>
</template>

<style scoped>
.ls-ec__circle { stroke: #dc2626; stroke-width: 3; stroke-dasharray: 166; stroke-dashoffset: 166; animation: ls-ec-stroke .5s ease forwards; }
.ls-ec__x1, .ls-ec__x2 { stroke: #dc2626; stroke-width: 3; stroke-linecap: round; stroke-dasharray: 24; stroke-dashoffset: 24; animation: ls-ec-stroke .3s ease .5s forwards; }
@keyframes ls-ec-stroke { to { stroke-dashoffset: 0; } }
</style>