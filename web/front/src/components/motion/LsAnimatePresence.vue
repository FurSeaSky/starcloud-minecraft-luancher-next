<script setup lang="ts">
/**
 * LsAnimatePresence · 存在动画
 * 条件渲染进出场。
 */
withDefaults(defineProps<{
  name?: string
}>(), { name: 'fade' })
</script>

<template>
  <Transition :name="name" appear><slot /></Transition>
</template>