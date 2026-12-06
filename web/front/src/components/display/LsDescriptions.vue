<script setup lang="ts">
/**
 * LsDescriptions · 键值对信息展示
 * 详情页字段罗列。
 */
export interface LsDescriptionItem { label: string; value?: string }

withDefaults(defineProps<{
  items?: LsDescriptionItem[]
  columns?: number
  bordered?: boolean
}>(), { items: () => [], columns: 2, bordered: false })
</script>

<template>
  <dl class="ls-desc" :class="{ 'ls-desc--bordered': bordered }" :style="{ gridTemplateColumns: `repeat(${columns}, 1fr)` }">
    <template v-for="(it, i) in items" :key="i">
      <dt class="ls-desc__label">{{ it.label }}</dt>
      <dd class="ls-desc__value">{{ it.value ?? '—' }}</dd>
    </template>
  </dl>
</template>

<style scoped>
.ls-desc { display: grid; gap: 0; margin: 12px 0; }
.ls-desc--bordered { border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-desc__label, .ls-desc__value { margin: 0; padding: 10px 14px; font-size: 13px; }
.ls-desc__label { color: var(--muted); background: var(--bg-deep); }
.ls-desc__value { color: var(--text); border-bottom: 1px solid var(--border); }
</style>