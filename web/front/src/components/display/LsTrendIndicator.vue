<script setup lang="ts">
/**
 * LsTrendIndicator · 趋势指示（↑↓→）
 * 指标变化。
 */
withDefaults(defineProps<{
  trend?: 'up' | 'down' | 'flat'
  label?: string
}>(), { trend: 'flat', label: '' })

const GLYPH: Record<string, string> = { up: '↑', down: '↓', flat: '→' }
</script>

<template>
  <span class="ls-ti" :class="`ls-ti--${trend}`">
    <span class="ls-ti__glyph">{{ GLYPH[trend] }}</span>
    <span v-if="label">{{ label }}</span>
  </span>
</template>

<style scoped>
.ls-ti { display: inline-flex; align-items: center; gap: 4px; font-size: 12.5px; font-weight: 700; }
.ls-ti--up { color: #16a34a; }
.ls-ti--down { color: #dc2626; }
.ls-ti--flat { color: var(--muted); }
</style>