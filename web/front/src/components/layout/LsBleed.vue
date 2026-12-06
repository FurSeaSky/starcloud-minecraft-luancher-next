<script setup lang="ts">
/**
 * LsBleed · 出血容器
 * 全宽突破。
 */
withDefaults(defineProps<{
  amount?: number
}>(), { amount: 16 })
</script>

<template>
  <div class="ls-bleed" :style="{ marginLeft: `${-amount}px`, marginRight: `${-amount}px` }">
    <slot />
  </div>
</template>

<style scoped>
.ls-bleed { display: block; }
</style>