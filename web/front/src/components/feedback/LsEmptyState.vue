<script setup lang="ts">
/**
 * LsEmptyState · 空状态（含行动）
 * 空列表 + CTA。
 */
withDefaults(defineProps<{
  icon?: string
  title?: string
  desc?: string
}>(), { icon: '📭', title: '暂无内容', desc: '' })
</script>

<template>
  <div class="ls-es">
    <span class="ls-es__icon">{{ icon }}</span>
    <h4 class="ls-es__title">{{ title }}</h4>
    <p v-if="desc" class="ls-es__desc">{{ desc }}</p>
    <div v-if="$slots.default" class="ls-es__action"><slot /></div>
  </div>
</template>

<style scoped>
.ls-es { display: flex; flex-direction: column; align-items: center; gap: 8px; padding: 40px 20px; text-align: center; }
.ls-es__icon { font-size: 40px; }
.ls-es__title { margin: 0; font-size: 15px; color: var(--heading); }
.ls-es__desc { margin: 0; font-size: 13px; color: var(--muted); }
.ls-es__action { margin-top: 8px; }
</style>