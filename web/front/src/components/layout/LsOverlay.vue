<script setup lang="ts">
/**
 * LsOverlay · 遮罩
 */
withDefaults(defineProps<{
  visible?: boolean
  blur?: boolean
  zIndex?: number
}>(), { visible: false, blur: false, zIndex: 1900 })
</script>

<template>
  <div v-if="visible" class="ls-ov" :class="{ 'ls-ov--blur': blur }" :style="{ zIndex }" />
</template>

<style scoped>
.ls-ov { position: fixed; inset: 0; background: rgba(20, 20, 26, .45); }
.ls-ov--blur { backdrop-filter: blur(2px); }
</style>