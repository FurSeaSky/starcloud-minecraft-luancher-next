<script setup lang="ts">
/**
 * LsPulse · 脉冲
 */
</script>

<template>
  <div class="ls-pulse"><slot /></div>
</template>

<style scoped>
.ls-pulse { animation: ls-pulse 1.6s ease-in-out infinite; }
@keyframes ls-pulse { 0%, 100% { transform: scale(1); opacity: 1; } 50% { transform: scale(1.05); opacity: .85; } }
</style>