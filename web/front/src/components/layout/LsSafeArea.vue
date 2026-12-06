<script setup lang="ts">
/**
 * LsSafeArea · 安全区适配
 * 刘海/底部适配。
 */
withDefaults(defineProps<{
  top?: boolean
  bottom?: boolean
}>(), { top: false, bottom: false })
</script>

<template>
  <div class="ls-sa" :class="{ 'ls-sa--top': top, 'ls-sa--bottom': bottom }">
    <slot />
  </div>
</template>

<style scoped>
.ls-sa--top { padding-top: env(safe-area-inset-top); }
.ls-sa--bottom { padding-bottom: env(safe-area-inset-bottom); }
</style>