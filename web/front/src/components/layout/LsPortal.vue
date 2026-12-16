<script setup lang="ts">
/**
 * LsPortal · 传送门
 * 挂载到指定层。
 */
withDefaults(defineProps<{
  to?: string
  disabled?: boolean
}>(), { to: 'body', disabled: false })
</script>

<template>
  <Teleport :to="to" :disabled="disabled"><slot /></Teleport>
</template>