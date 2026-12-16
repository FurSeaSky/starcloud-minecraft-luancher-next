<script setup lang="ts">
/**
 * LsHighlight · 高亮文本（标记）
 * 搜索关键词高亮。
 */
withDefaults(defineProps<{
  text: string
  keyword?: string
}>(), { keyword: '' })
</script>

<template>
  <span v-if="!keyword" class="ls-hl">{{ text }}</span>
  <span v-else>
    <template v-for="(part, i) in text.split(new RegExp(`(${keyword.replace(/[.*+?^${}()|[\]\\]/g, '\\$&')})`, 'gi'))" :key="i">
      <mark v-if="part.toLowerCase() === keyword.toLowerCase()" class="ls-hl__mark">{{ part }}</mark>
      <template v-else>{{ part }}</template>
    </template>
  </span>
</template>

<style scoped>
.ls-hl__mark { background: rgba(245, 158, 11, .3); color: inherit; border-radius: 2px; padding: 0 1px; }
</style>