<script setup lang="ts">
/**
 * LsBounce · 弹跳
 */
</script>

<template>
  <div class="ls-bounce"><slot /></div>
</template>

<style scoped>
.ls-bounce { animation: ls-bounce .9s ease infinite; }
@keyframes ls-bounce { 0%, 100% { transform: translateY(0); } 50% { transform: translateY(-8px); } }
</style>