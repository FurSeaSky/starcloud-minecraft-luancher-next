<script setup lang="ts">
/**
 * LsNoResult · 搜索无结果
 * 筛选无结果。
 */
withDefaults(defineProps<{
  keyword?: string
  description?: string
}>(), { keyword: '', description: '换个关键词试试，或调整筛选条件' })
</script>

<template>
  <div class="ls-nr">
    <span class="ls-nr__icon">⌕</span>
    <p class="ls-nr__title">未找到相关结果</p>
    <p v-if="keyword" class="ls-nr__kw">“{{ keyword }}”</p>
    <p class="ls-nr__desc">{{ description }}</p>
    <slot />
  </div>
</template>

<style scoped>
.ls-nr { display: flex; flex-direction: column; align-items: center; justify-content: center; padding: 40px 20px; text-align: center; }
.ls-nr__icon { font-size: 34px; color: var(--muted); opacity: .5; }
.ls-nr__title { margin: 12px 0 4px; font-size: 14px; font-weight: 600; color: var(--heading); }
.ls-nr__kw { margin: 0 0 4px; font-size: 13px; color: var(--side-text, var(--text)); font-weight: 600; }
.ls-nr__desc { margin: 0; font-size: 12.5px; color: var(--muted); }
</style>