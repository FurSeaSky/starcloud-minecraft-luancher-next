<script setup lang="ts">
/**
 * LsSuccessCheck · 成功勾选动画
 * 提交成功反馈。
 */
withDefaults(defineProps<{
  size?: number
}>(), { size: 56 })
</script>

<template>
  <svg class="ls-sc" :width="size" :height="size" viewBox="0 0 52 52">
    <circle class="ls-sc__circle" cx="26" cy="26" r="24" fill="none" />
    <path class="ls-sc__check" fill="none" d="M14 27l8 8 16-18" />
  </svg>
</template>

<style scoped>
.ls-sc__circle { stroke: #16a34a; stroke-width: 3; stroke-dasharray: 166; stroke-dashoffset: 166; animation: ls-sc-stroke .5s ease forwards; }
.ls-sc__check { stroke: #16a34a; stroke-width: 3; stroke-linecap: round; stroke-linejoin: round; stroke-dasharray: 48; stroke-dashoffset: 48; animation: ls-sc-stroke .3s ease .5s forwards; }
@keyframes ls-sc-stroke { to { stroke-dashoffset: 0; } }
</style>