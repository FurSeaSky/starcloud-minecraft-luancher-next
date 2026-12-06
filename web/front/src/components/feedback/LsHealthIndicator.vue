<script setup lang="ts">
/**
 * LsHealthIndicator · 健康状态
 * 服务/系统健康度。
 */
withDefaults(defineProps<{
  status?: 'healthy' | 'degraded' | 'down' | 'unknown'
  label?: string
}>(), { status: 'healthy', label: '' })
</script>

<template>
  <div class="ls-hi" :class="`ls-hi--${status}`">
    <span class="ls-hi__dot" />
    <span v-if="label">{{ label }}</span>
    <slot />
  </div>
</template>

<style scoped>
.ls-hi { display: inline-flex; align-items: center; gap: 7px; font-size: 13px; color: var(--text); }
.ls-hi__dot { width: 9px; height: 9px; border-radius: 50%; background: currentColor; }
.ls-hi--healthy { color: #16a34a; }
.ls-hi--degraded { color: #d97706; }
.ls-hi--down { color: #dc2626; }
.ls-hi--unknown { color: var(--muted); }
</style>