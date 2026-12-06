<script setup lang="ts">
/**
 * LsShortcutBar · 快捷工具条
 * 图标快捷栏。
 */
export interface LsShortcutItem { key: string; label: string; icon: string }

withDefaults(defineProps<{
  items?: LsShortcutItem[]
}>(), { items: () => [] })

const emit = defineEmits<{ (e: 'select', item: LsShortcutItem): void }>()
</script>

<template>
  <div class="ls-sb2">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-sb2__item"
      type="button"
      :title="item.label"
      @click="emit('select', item)"
    >{{ item.icon }}</button>
  </div>
</template>

<style scoped>
.ls-sb2 { display: inline-flex; gap: 4px; padding: 6px; background: var(--card); border: 1px solid var(--border); border-radius: 4px; }
.ls-sb2__item { width: 34px; height: 34px; font-size: 16px; border: none; border-radius: 3px; background: transparent; color: var(--muted); cursor: pointer; }
.ls-sb2__item:hover { color: var(--text); background: var(--bg-deep); }
</style>