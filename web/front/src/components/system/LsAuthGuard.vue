<script setup lang="ts">
/**
 * LsAuthGuard · 登录守卫
 */
withDefaults(defineProps<{
  authed?: boolean
}>(), { authed: true })

const emit = defineEmits<{ (e: 'denied'): void }>()
</script>

<template>
  <slot v-if="authed" />
  <slot v-else name="unauthenticated" :login="() => emit('denied')" />
</template>