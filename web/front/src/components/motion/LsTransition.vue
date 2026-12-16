<script setup lang="ts">
/**
 * LsTransition · 过渡封装
 * 进出场过渡。
 */
withDefaults(defineProps<{
  name?: string
  mode?: 'out-in' | 'in-out' | 'default'
  appear?: boolean
}>(), { name: 'fade', mode: 'default', appear: false })
</script>

<template>
  <Transition :name="name" :mode="mode" :appear="appear"><slot /></Transition>
</template>