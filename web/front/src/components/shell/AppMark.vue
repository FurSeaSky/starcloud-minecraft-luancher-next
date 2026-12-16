<script setup lang="ts">
/**
 * AppMark · 品牌图形
 * 与启动闪屏同源的「三空心一实心」标记，这里换成 currentColor，
 * 便于在浅色/深色/侧色语境里复用而不带死颜色。
 */
withDefaults(defineProps<{ size?: string }>(), { size: '1.75rem' })
</script>

<template>
  <svg
    class="app-mark"
    :style="{ width: size, height: size }"
    viewBox="0 0 400 400"
    fill="none"
    xmlns="http://www.w3.org/2000/svg"
    aria-hidden="true"
  >
    <rect x="60" y="60" width="130" height="130" rx="28" stroke="currentColor" stroke-width="14" />
    <rect x="60" y="210" width="130" height="130" rx="28" stroke="currentColor" stroke-width="14" />
    <rect x="210" y="210" width="130" height="130" rx="28" stroke="currentColor" stroke-width="14" />
    <g transform="translate(275 125) rotate(23)">
      <rect x="-65" y="-65" width="130" height="130" rx="28" class="app-mark__accent" />
    </g>
  </svg>
</template>

<style scoped>
.app-mark { display: block; flex: none; }
.app-mark__accent {
  fill: var(--gold-soft);
  transition: fill .35s ease;
}
</style>
