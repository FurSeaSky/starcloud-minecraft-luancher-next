<script setup lang="ts">
/**
 * LsSkeleton · 骨架屏
 * 加载占位。
 */
withDefaults(defineProps<{
  width?: string
  height?: string
  circle?: boolean
  rows?: number
}>(), { width: '100%', height: '16px', circle: false, rows: 0 })
</script>

<template>
  <div class="ls-skel-wrap">
    <div
      class="ls-skel"
      :class="{ 'ls-skel--circle': circle }"
      :style="{ width, height }"
    />
    <template v-if="rows > 0">
      <div v-for="i in rows" :key="i" class="ls-skel ls-skel--row" :style="{ width: i === rows ? '60%' : '100%' }" />
    </template>
  </div>
</template>

<style scoped>
.ls-skel-wrap { width: 100%; }
.ls-skel { border-radius: 3px; background: linear-gradient(90deg, var(--bg-deep) 25%, var(--card) 37%, var(--bg-deep) 63%); background-size: 400% 100%; animation: ls-skel 1.4s ease infinite; }
.ls-skel--circle { border-radius: 50%; }
.ls-skel--row { height: 14px; margin-top: 10px; }
@keyframes ls-skel { 0% { background-position: 100% 50%; } 100% { background-position: 0 50%; } }
</style>