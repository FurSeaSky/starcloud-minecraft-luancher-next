<script setup lang="ts">
/**
 * LsSuspense · 异步加载占位
 * 包裹异步组件，提供 fallback。
 */
</script>

<template>
  <Suspense>
    <template #default><slot /></template>
    <template #fallback><slot name="fallback">加载中…</slot></template>
  </Suspense>
</template>