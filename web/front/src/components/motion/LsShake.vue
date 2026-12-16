<script setup lang="ts">
/**
 * LsShake · 抖动
 */
withDefaults(defineProps<{
  trigger?: boolean
}>(), { trigger: true })
</script>

<template>
  <div class="ls-shake" :class="{ 'ls-shake--on': trigger }"><slot /></div>
</template>

<style scoped>
.ls-shake--on { animation: ls-shake .4s ease; }
@keyframes ls-shake {
  0%, 100% { transform: translateX(0); }
  20% { transform: translateX(-6px); }
  40% { transform: translateX(6px); }
  60% { transform: translateX(-4px); }
  80% { transform: translateX(4px); }
}
</style>