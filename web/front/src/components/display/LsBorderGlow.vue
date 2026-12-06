<script setup lang="ts">
/**
 * LsBorderGlow · 发光边框容器
 * 重点强调、激活态。
 */
withDefaults(defineProps<{
  active?: boolean
}>(), { active: true })
</script>

<template>
  <div class="ls-bg" :class="{ 'ls-bg--off': !active }">
    <slot />
  </div>
</template>

<style scoped>
.ls-bg {
  position: relative; border-radius: 4px; padding: 1px;
  background: linear-gradient(120deg, var(--side, var(--core)), transparent 40%, transparent 60%, var(--side, var(--core)));
  animation: ls-bg-rotate 4s linear infinite;
}
.ls-bg--off { background: var(--border); animation: none; }
.ls-bg > :deep(*) { border-radius: 3px; }
@keyframes ls-bg-rotate {
  to { filter: hue-rotate(360deg); }
}
</style>