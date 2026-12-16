<script setup lang="ts">
/**
 * LsPanel · 面板容器
 */
withDefaults(defineProps<{
  title?: string
}>(), { title: '' })
</script>

<template>
  <div class="ls-panel">
    <header v-if="title || $slots.header" class="ls-panel__head">
      <slot name="header"><h4 class="ls-panel__title">{{ title }}</h4></slot>
    </header>
    <div class="ls-panel__body"><slot /></div>
  </div>
</template>

<style scoped>
.ls-panel { background: var(--card); border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-panel__head { padding: 12px 16px; border-bottom: 1px solid var(--border); }
.ls-panel__title { margin: 0; font-size: 14px; font-weight: 700; color: var(--heading); }
.ls-panel__body { padding: 16px; }
</style>