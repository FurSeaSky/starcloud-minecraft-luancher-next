<script setup lang="ts">
/**
 * LsSidePanel · 侧边面板
 * 详情/设置侧栏。
 */
withDefaults(defineProps<{
  title?: string
  width?: string
}>(), { title: '', width: '300px' })
</script>

<template>
  <aside class="ls-sp" :style="{ width }">
    <header v-if="title || $slots.title" class="ls-sp__head">
      <slot name="title"><h4 class="ls-sp__title">{{ title }}</h4></slot>
    </header>
    <div class="ls-sp__body"><slot /></div>
  </aside>
</template>

<style scoped>
.ls-sp { display: flex; flex-direction: column; height: 100%; background: var(--card); border-right: 1px solid var(--border); }
.ls-sp__head { padding: 14px 16px; border-bottom: 1px solid var(--border); }
.ls-sp__title { margin: 0; font-size: 14px; font-weight: 700; color: var(--heading); }
.ls-sp__body { flex: 1; padding: 16px; overflow-y: auto; }
</style>