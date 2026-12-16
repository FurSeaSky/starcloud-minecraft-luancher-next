<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsHeading · 标题（h1-h6）
 * 页面/区块标题。
 */
const props = withDefaults(defineProps<{
  level?: 1 | 2 | 3 | 4 | 5 | 6
}>(), { level: 2 })

const tag = computed(() => `h${props.level}`)
</script>

<template>
  <component :is="tag" class="ls-heading" :class="`ls-heading--${level}`"><slot /></component>
</template>

<style scoped>
.ls-heading { margin: 0; font-weight: 800; color: var(--heading); line-height: 1.25; }
.ls-heading--1 { font-size: 28px; }
.ls-heading--2 { font-size: 22px; }
.ls-heading--3 { font-size: 18px; }
.ls-heading--4 { font-size: 16px; }
.ls-heading--5 { font-size: 14px; }
.ls-heading--6 { font-size: 13px; }
</style>