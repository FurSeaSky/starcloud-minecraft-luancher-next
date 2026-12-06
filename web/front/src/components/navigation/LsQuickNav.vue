<script setup lang="ts">
/**
 * LsQuickNav · 快捷导航
 * 快捷入口。
 */
export interface LsQuickNavItem { key: string; label: string; icon?: string }

withDefaults(defineProps<{
  items?: LsQuickNavItem[]
  active?: string | null
}>(), { items: () => [], active: null })

const emit = defineEmits<{ (e: 'update:active', v: string): void }>()
</script>

<template>
  <nav class="ls-qn">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-qn__item"
      :class="{ 'ls-qn__item--active': item.key === active }"
      type="button"
      @click="emit('update:active', item.key)"
    >
      <span v-if="item.icon" class="ls-qn__icon">{{ item.icon }}</span>
      <span>{{ item.label }}</span>
    </button>
  </nav>
</template>

<style scoped>
.ls-qn { display: flex; gap: 6px; flex-wrap: wrap; }
.ls-qn__item {
  display: inline-flex; align-items: center; gap: 6px; padding: 7px 14px; font-family: inherit; font-size: 12.5px;
  font-weight: 600; border-radius: 999px; cursor: pointer; background: var(--bg-deep); color: var(--muted); border: 1px solid var(--border);
  transition: color .15s ease, border-color .15s ease;
}
.ls-qn__item:hover { color: var(--text); }
.ls-qn__item--active { color: var(--side-text, var(--text)); border-color: var(--side, var(--core)); background: var(--side-soft, var(--bg-deep)); }
</style>