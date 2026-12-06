<script setup lang="ts">
/**
 * LsRibbon · 角落丝带标签
 * 促销、推荐。
 */
withDefaults(defineProps<{
  position?: 'top-left' | 'top-right'
  tone?: 'accent' | 'error' | 'success'
}>(), { position: 'top-right', tone: 'accent' })
</script>

<template>
  <span class="ls-ribbon" :class="[`ls-ribbon--${position}`, `ls-ribbon--${tone}`]"><slot /></span>
</template>

<style scoped>
.ls-ribbon {
  position: absolute; top: 10px; z-index: 1; padding: 4px 12px;
  font-size: 11px; font-weight: 700; letter-spacing: .04em; color: #fff;
}
.ls-ribbon--top-right { right: -6px; border-radius: 3px 0 0 3px; }
.ls-ribbon--top-left { left: -6px; border-radius: 0 3px 3px 0; }
.ls-ribbon--accent { background: var(--side, var(--core)); color: var(--on-side); }
.ls-ribbon--error { background: #ef4444; }
.ls-ribbon--success { background: #22c55e; }
</style>