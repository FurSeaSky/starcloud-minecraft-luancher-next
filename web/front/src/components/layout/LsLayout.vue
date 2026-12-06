<script setup lang="ts">
/**
 * LsLayout · 整体布局
 * 头 + 侧 + 主。
 */
withDefaults(defineProps<{
  hasHeader?: boolean
  hasSidebar?: boolean
  sidebarWidth?: string
}>(), { hasHeader: false, hasSidebar: false, sidebarWidth: '240px' })
</script>

<template>
  <div class="ls-layout">
    <header v-if="hasHeader || $slots.header" class="ls-layout__header"><slot name="header" /></header>
    <div class="ls-layout__body">
      <aside v-if="hasSidebar || $slots.sidebar" class="ls-layout__sidebar" :style="{ width: sidebarWidth }">
        <slot name="sidebar" />
      </aside>
      <main class="ls-layout__main"><slot /></main>
    </div>
  </div>
</template>

<style scoped>
.ls-layout { display: flex; flex-direction: column; height: 100%; }
.ls-layout__header { flex: none; border-bottom: 1px solid var(--border); }
.ls-layout__body { display: flex; flex: 1; min-height: 0; }
.ls-layout__sidebar { flex: none; border-right: 1px solid var(--border); overflow-y: auto; }
.ls-layout__main { flex: 1; min-width: 0; overflow-y: auto; }
</style>