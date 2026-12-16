<script setup lang="ts">
/**
 * LsTag · 状态/分类小标签
 * 列表项分类、筛选 chip。
 */
withDefaults(defineProps<{
  tone?: 'default' | 'accent' | 'success' | 'warning' | 'error' | 'info'
  closable?: boolean
}>(), { tone: 'default', closable: false })

const emit = defineEmits<{ (e: 'close', ev: MouseEvent): void }>()
</script>

<template>
  <span class="ls-tag" :class="`ls-tag--${tone}`">
    <slot />
    <button v-if="closable" class="ls-tag__x" type="button" aria-label="移除" @click.stop="emit('close', $event)">×</button>
  </span>
</template>

<style scoped>
.ls-tag {
  display: inline-flex; align-items: center; gap: 4px; padding: 2px 10px;
  font-size: 12px; font-weight: 600; border-radius: 3px; line-height: 1.6;
}
.ls-tag--default { background: var(--bg-deep); color: var(--muted); }
.ls-tag--accent { background: var(--side-soft, var(--bg-deep)); color: var(--side-text, var(--text)); }
.ls-tag--success { background: rgba(34, 197, 94, .14); color: #16a34a; }
.ls-tag--warning { background: rgba(245, 158, 11, .16); color: #d97706; }
.ls-tag--error { background: rgba(239, 68, 68, .14); color: #dc2626; }
.ls-tag--info { background: rgba(59, 130, 246, .14); color: #2563eb; }
.ls-tag__x {
  border: none; background: transparent; color: currentColor; cursor: pointer;
  font-size: 14px; line-height: 1; padding: 0; opacity: .7;
}
.ls-tag__x:hover { opacity: 1; }
</style>