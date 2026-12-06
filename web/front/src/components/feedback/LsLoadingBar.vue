<script setup lang="ts">
/**
 * LsLoadingBar · 顶部加载条
 * 路由加载进度。
 */
withDefaults(defineProps<{
  value?: number
  indeterminate?: boolean
}>(), { value: 0, indeterminate: true })
</script>

<template>
  <div class="ls-lb">
    <div
      class="ls-lb__fill"
      :class="{ 'ls-lb__fill--indet': indeterminate }"
      :style="indeterminate ? undefined : { width: `${Math.min(100, Math.max(0, value))}%` }"
    />
  </div>
</template>

<style scoped>
.ls-lb { position: fixed; top: 0; left: 0; right: 0; height: 3px; z-index: 3000; pointer-events: none; }
.ls-lb__fill { height: 100%; background: var(--side, var(--core)); transition: width .2s ease; }
.ls-lb__fill--indet { width: 40%; animation: ls-lb-slide 1s ease-in-out infinite; }
@keyframes ls-lb-slide { 0% { transform: translateX(-100%); } 100% { transform: translateX(350%); } }
</style>