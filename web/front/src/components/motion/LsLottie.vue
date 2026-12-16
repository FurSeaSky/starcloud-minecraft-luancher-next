<script setup lang="ts">
/**
 * LsLottie · 动画播放占位
 * 无第三方依赖的轻量动画容器。
 */
withDefaults(defineProps<{
  width?: number
  height?: number
}>(), { width: 120, height: 120 })
</script>

<template>
  <div class="ls-lottie" :style="{ width: `${width}px`, height: `${height}px` }">
    <slot>
      <div class="ls-lottie__ring" />
    </slot>
  </div>
</template>

<style scoped>
.ls-lottie { display: flex; align-items: center; justify-content: center; }
.ls-lottie__ring { width: 60%; height: 60%; border: 4px solid var(--border); border-top-color: var(--side, var(--core)); border-radius: 50%; animation: ls-lottie-spin 1s linear infinite; }
@keyframes ls-lottie-spin { to { transform: rotate(360deg); } }
</style>