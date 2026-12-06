<script setup lang="ts">
/**
 * LsStatusBadge · 状态徽标（带文字）
 * 订单状态。
 */
withDefaults(defineProps<{
  tone?: 'default' | 'success' | 'warning' | 'error' | 'info'
  dot?: boolean
}>(), { tone: 'default', dot: true })
</script>

<template>
  <span class="ls-sb" :class="`ls-sb--${tone}`">
    <span v-if="dot" class="ls-sb__dot" />
    <slot />
  </span>
</template>

<style scoped>
.ls-sb {
  display: inline-flex; align-items: center; gap: 6px; padding: 3px 10px;
  font-size: 12px; font-weight: 600; border-radius: 999px; line-height: 1.4;
}
.ls-sb__dot { width: 6px; height: 6px; border-radius: 50%; background: currentColor; }
.ls-sb--default { background: var(--side-soft, var(--bg-deep)); color: var(--side-text, var(--text)); }
.ls-sb--success { background: rgba(34, 197, 94, .14); color: #16a34a; }
.ls-sb--warning { background: rgba(245, 158, 11, .16); color: #d97706; }
.ls-sb--error { background: rgba(239, 68, 68, .14); color: #dc2626; }
.ls-sb--info { background: rgba(59, 130, 246, .14); color: #2563eb; }
</style>