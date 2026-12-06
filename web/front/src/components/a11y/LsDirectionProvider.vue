<script setup lang="ts">
/**
 * LsDirectionProvider · 方向上下文
 */
withDefaults(defineProps<{
  dir?: 'ltr' | 'rtl'
}>(), { dir: 'ltr' })
</script>

<template>
  <div :dir="dir"><slot /></div>
</template>