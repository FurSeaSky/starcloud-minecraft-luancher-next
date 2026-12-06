<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsTableOfContents · 目录导航
 * 文档目录。
 */
export interface LsTocItem { id: string; label: string; depth?: number }

withDefaults(defineProps<{
  items?: LsTocItem[]
}>(), { items: () => [] })

const active = ref('')
function jump(item: LsTocItem) {
  active.value = item.id
  document.getElementById(item.id)?.scrollIntoView({ behavior: 'smooth', block: 'start' })
}
</script>

<template>
  <nav class="ls-toc">
    <a
      v-for="(it, i) in items"
      :key="i"
      class="ls-toc__item"
      :class="{ 'ls-toc__item--active': active === it.id }"
      :style="{ paddingLeft: `${(it.depth ?? 1) * 12}px` }"
      href="javascript:void(0)"
      @click="jump(it)"
    >{{ it.label }}</a>
  </nav>
</template>

<style scoped>
.ls-toc { display: flex; flex-direction: column; gap: 2px; }
.ls-toc__item {
  font-size: 13px; color: var(--muted); text-decoration: none; padding: 5px 8px; border-radius: 3px;
  transition: color .15s ease, background .15s ease; border-left: 2px solid transparent;
}
.ls-toc__item:hover { color: var(--text); background: var(--bg-deep); }
.ls-toc__item--active { color: var(--side-text, var(--text)); background: var(--side-soft, var(--bg-deep)); border-left-color: var(--side, var(--core)); font-weight: 600; }
</style>