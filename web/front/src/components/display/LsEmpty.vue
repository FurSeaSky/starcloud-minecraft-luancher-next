<script setup lang="ts">
/**
 * LsEmpty · 无数据占位
 * 列表为空、搜索无结果。
 */
withDefaults(defineProps<{
  title?: string
  description?: string
  icon?: string
}>(), { title: '暂无数据', description: '', icon: '◌' })
</script>

<template>
  <div class="ls-empty">
    <span class="ls-empty__icon">{{ icon }}</span>
    <p class="ls-empty__title">{{ title }}</p>
    <p v-if="description" class="ls-empty__desc">{{ description }}</p>
    <slot />
  </div>
</template>

<style scoped>
.ls-empty { display: flex; flex-direction: column; align-items: center; justify-content: center; padding: 40px 20px; text-align: center; }
.ls-empty__icon { font-size: 40px; color: var(--muted); opacity: .5; }
.ls-empty__title { margin: 14px 0 4px; font-size: 14px; font-weight: 600; color: var(--heading); }
.ls-empty__desc { margin: 0; font-size: 12.5px; color: var(--muted); }
</style>