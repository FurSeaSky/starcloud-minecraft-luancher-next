<script setup lang="ts">
/**
 * LsStagger · 依次入场
 */
withDefaults(defineProps<{
  active?: boolean
  gap?: number
}>(), { active: true, gap: 60 })
</script>

<template>
  <div class="ls-stagger" :class="{ 'ls-stagger--on': active }" :style="{ '--gap': `${gap}ms` }">
    <slot />
  </div>
</template>

<style scoped>
.ls-stagger--on > * { animation: ls-stagger-in .4s ease both; }
.ls-stagger--on > *:nth-child(1) { animation-delay: calc(var(--gap) * 0); }
.ls-stagger--on > *:nth-child(2) { animation-delay: calc(var(--gap) * 1); }
.ls-stagger--on > *:nth-child(3) { animation-delay: calc(var(--gap) * 2); }
.ls-stagger--on > *:nth-child(4) { animation-delay: calc(var(--gap) * 3); }
.ls-stagger--on > *:nth-child(5) { animation-delay: calc(var(--gap) * 4); }
.ls-stagger--on > *:nth-child(6) { animation-delay: calc(var(--gap) * 5); }
.ls-stagger--on > *:nth-child(7) { animation-delay: calc(var(--gap) * 6); }
.ls-stagger--on > *:nth-child(8) { animation-delay: calc(var(--gap) * 7); }
.ls-stagger--on > *:nth-child(9) { animation-delay: calc(var(--gap) * 8); }
.ls-stagger--on > *:nth-child(10) { animation-delay: calc(var(--gap) * 9); }
@keyframes ls-stagger-in { from { opacity: 0; transform: translateY(8px); } to { opacity: 1; transform: translateY(0); } }
</style>