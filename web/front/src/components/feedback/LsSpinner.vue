<script setup lang="ts">
/**
 * LsSpinner · 加载指示器
 * 旋转加载。
 */
withDefaults(defineProps<{
  size?: number
  label?: string
}>(), { size: 24, label: '' })
</script>

<template>
  <div class="ls-spin">
    <span class="ls-spin__ring" :style="{ width: `${size}px`, height: `${size}px`, borderWidth: `${Math.max(2, size / 8)}px` }" />
    <span v-if="label" class="ls-spin__label">{{ label }}</span>
  </div>
</template>

<style scoped>
.ls-spin { display: inline-flex; align-items: center; gap: 8px; }
.ls-spin__ring { display: inline-block; border-radius: 50%; border-style: solid; border-color: var(--border); border-top-color: var(--side, var(--core)); animation: ls-spin-rotate .8s linear infinite; }
.ls-spin__label { font-size: 13px; color: var(--muted); }
@keyframes ls-spin-rotate { to { transform: rotate(360deg); } }
</style>