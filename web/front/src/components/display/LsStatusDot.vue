<script setup lang="ts">
/**
 * LsStatusDot · 状态圆点
 * 在线/离线。
 */
withDefaults(defineProps<{
  status?: 'online' | 'offline' | 'busy' | 'away'
  size?: number
}>(), { status: 'online', size: 10 })
</script>

<template>
  <span
    class="ls-sd"
    :class="`ls-sd--${status}`"
    :style="{ width: `${size}px`, height: `${size}px` }"
  />
</template>

<style scoped>
.ls-sd { display: inline-block; border-radius: 50%; }
.ls-sd--online { background: #22c55e; }
.ls-sd--offline { background: #94a3b8; }
.ls-sd--busy { background: #ef4444; }
.ls-sd--away { background: #f59e0b; }
</style>