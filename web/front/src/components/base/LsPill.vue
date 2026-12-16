<script setup lang="ts">
/**
 * LsPill · 胶囊
 * 胶囊外形的通用容器，默认插槽可承载任意 HTML 内容；
 * 非交互组件（交互用 LsPillButton，导航用 LsCapsuleNav）。
 */
withDefaults(defineProps<{
  /** side 跟随状态容器 | gold 金 | ghost 幽灵 | 四态 */
  variant?: 'side' | 'gold' | 'ghost' | 'success' | 'warning' | 'error' | 'info'
  size?: 'sm' | 'md' | 'lg'
}>(), { variant: 'side', size: 'md' })
</script>

<template>
  <span class="ls-pill" :class="[`ls-pill--${variant}`, `ls-pill--${size}`]">
    <slot />
  </span>
</template>

<style scoped>
.ls-pill {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  border-radius: 999px;
  line-height: 1.5;
  transition: background var(--motion-switch-fade, .15s) ease, color .35s ease, border-color .35s ease;
}
.ls-pill--sm { padding: 2px 12px; font-size: 11.5px; }
.ls-pill--md { padding: 3px 16px; font-size: 12.5px; }
.ls-pill--lg { padding: 5px 20px; font-size: 14px; }

.ls-pill--side { background: var(--side, var(--core)); color: var(--on-side); }
.ls-pill--gold { background: var(--gold-text); color: var(--card); }
.ls-pill--ghost {
  background: transparent;
  color: var(--side-text, var(--text));
  border: 1px solid var(--border);
}

.ls-pill--success { background: var(--success); color: var(--card); }
.ls-pill--warning { background: var(--warning); color: var(--card); }
.ls-pill--error   { background: var(--error);   color: var(--card); }
.ls-pill--info    { background: var(--info);    color: var(--card); }

:global(html.dark) .ls-pill--gold,
:global(html.dark) .ls-pill--success,
:global(html.dark) .ls-pill--warning,
:global(html.dark) .ls-pill--error,
:global(html.dark) .ls-pill--info { color: #232730; }
</style>
