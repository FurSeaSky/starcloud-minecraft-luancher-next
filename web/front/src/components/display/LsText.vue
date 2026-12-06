<script setup lang="ts">
/**
 * LsText · 语义化文本
 * 字号/字重/颜色控制。
 */
withDefaults(defineProps<{
  size?: 'xs' | 'sm' | 'md' | 'lg' | 'xl'
  weight?: 'normal' | 'medium' | 'semibold' | 'bold'
  tone?: 'default' | 'muted' | 'accent' | 'success' | 'warning' | 'error'
  as?: string
}>(), { size: 'md', weight: 'normal', tone: 'default', as: 'span' })
</script>

<template>
  <component :is="as" class="ls-text" :class="[`ls-text--${size}`, `ls-text--${weight}`, `ls-text--${tone}`]">
    <slot />
  </component>
</template>

<style scoped>
.ls-text { line-height: 1.6; }
.ls-text--xs { font-size: 11px; }
.ls-text--sm { font-size: 12.5px; }
.ls-text--md { font-size: 14px; }
.ls-text--lg { font-size: 16px; }
.ls-text--xl { font-size: 20px; }
.ls-text--normal { font-weight: 400; }
.ls-text--medium { font-weight: 500; }
.ls-text--semibold { font-weight: 600; }
.ls-text--bold { font-weight: 700; }
.ls-text--default { color: var(--text); }
.ls-text--muted { color: var(--muted); }
.ls-text--accent { color: var(--side-text, var(--text)); }
.ls-text--success { color: #16a34a; }
.ls-text--warning { color: #d97706; }
.ls-text--error { color: #dc2626; }
</style>