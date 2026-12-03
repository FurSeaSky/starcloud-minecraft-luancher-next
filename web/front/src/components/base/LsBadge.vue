<script setup lang="ts">
/**
 * LsBadge · 徽章
 * 依附于内容、展示状态或计数的小型标记。
 */
withDefaults(defineProps<{
  /** side 跟随状态容器 | gold 金 | ghost 幽灵 | 四态 */
  variant?: 'side' | 'gold' | 'ghost' | 'success' | 'warning' | 'error' | 'info'
  /** 前置圆点 */
  dot?: boolean
}>(), { variant: 'side', dot: false })
</script>

<template>
  <span class="ls-badge" :class="`ls-badge--${variant}`">
    <i v-if="dot" class="ls-badge__dot" />
    <slot />
  </span>
</template>

<style scoped>
.ls-badge {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  font-size: 11.5px;
  font-weight: 600;
  padding: 4px 11px;
  border-radius: 2px;
  letter-spacing: .04em;
  line-height: 1.4;
  transition: background var(--motion-switch-fade, .15s) ease, color .35s ease, border-color .35s ease;
}

.ls-badge--side { background: var(--side, var(--core)); color: var(--on-side); }
.ls-badge--gold { background: var(--gold-text); color: var(--card); }
.ls-badge--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }

.ls-badge--success { background: var(--success); color: var(--card); }
.ls-badge--warning { background: var(--warning); color: var(--card); }
.ls-badge--error   { background: var(--error);   color: var(--card); }
.ls-badge--info    { background: var(--info);    color: var(--card); }

:global(html.dark) .ls-badge--gold,
:global(html.dark) .ls-badge--success,
:global(html.dark) .ls-badge--warning,
:global(html.dark) .ls-badge--error,
:global(html.dark) .ls-badge--info { color: #232730; }

.ls-badge__dot {
  width: 5px; height: 5px;
  border-radius: 50%;
  background: currentColor;
  flex-shrink: 0;
}
</style>
