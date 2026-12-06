<script setup lang="ts">
/**
 * LsStatusTag · 状态标签
 * 列表状态。
 */
withDefaults(defineProps<{
  tone?: 'success' | 'warning' | 'error' | 'info' | 'muted' | 'accent'
  dot?: boolean
}>(), { tone: 'info', dot: true })
</script>

<template>
  <span class="ls-st" :class="`ls-st--${tone}`">
    <i v-if="dot" class="ls-st__dot" />
    <slot />
  </span>
</template>

<style scoped>
.ls-st { display: inline-flex; align-items: center; gap: 6px; padding: 3px 10px; font-size: 12px; font-weight: 600; border-radius: 999px; line-height: 1.5; }
.ls-st__dot { width: 6px; height: 6px; border-radius: 50%; background: currentColor; }
.ls-st--success { background: rgba(34, 197, 94, .14); color: #16a34a; }
.ls-st--warning { background: rgba(245, 158, 11, .16); color: #d97706; }
.ls-st--error { background: rgba(239, 68, 68, .14); color: #dc2626; }
.ls-st--info { background: rgba(59, 130, 246, .14); color: #2563eb; }
.ls-st--muted { background: var(--bg-deep); color: var(--muted); }
.ls-st--accent { background: var(--side-soft, var(--bg-deep)); color: var(--side-text, var(--text)); }
</style>