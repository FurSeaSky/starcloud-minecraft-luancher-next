<script setup lang="ts">
/**
 * LsDotBadge · 红点徽标
 * 新消息提醒。
 */
withDefaults(defineProps<{
  visible?: boolean
  tone?: 'default' | 'error' | 'success' | 'warning'
  pulse?: boolean
}>(), { visible: true, tone: 'default', pulse: false })
</script>

<template>
  <span v-if="visible" class="ls-db" :class="[`ls-db--${tone}`, { 'ls-db--pulse': pulse }]" />
</template>

<style scoped>
.ls-db { display: inline-block; width: 8px; height: 8px; border-radius: 50%; }
.ls-db--default { background: var(--side, var(--core)); }
.ls-db--error { background: #ef4444; }
.ls-db--success { background: #22c55e; }
.ls-db--warning { background: #f59e0b; }
.ls-db--pulse { animation: ls-db-pulse 1.6s ease infinite; }
@keyframes ls-db-pulse {
  0%, 100% { box-shadow: 0 0 0 0 rgba(239, 68, 68, .5); }
  50% { box-shadow: 0 0 0 4px rgba(239, 68, 68, 0); }
}
</style>