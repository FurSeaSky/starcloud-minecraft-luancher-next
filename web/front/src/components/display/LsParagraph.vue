<script setup lang="ts">
/**
 * LsParagraph · 段落
 * 正文。
 */
withDefaults(defineProps<{
  text?: string
  muted?: boolean
}>(), { text: '', muted: false })
</script>

<template>
  <p class="ls-p" :class="{ 'ls-p--muted': muted }"><slot>{{ text }}</slot></p>
</template>

<style scoped>
.ls-p { margin: 0 0 12px; font-size: 14px; line-height: 1.75; color: var(--text); }
.ls-p--muted { color: var(--muted); }
</style>