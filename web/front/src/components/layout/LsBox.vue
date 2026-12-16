<script setup lang="ts">
/**
 * LsBox · 通用盒子
 * 布局基元。
 */
withDefaults(defineProps<{
  padding?: number | string
  margin?: number | string
  radius?: number | string
  background?: string
}>(), { padding: 0, margin: 0, radius: 0, background: 'transparent' })

const val = (v: number | string) => (typeof v === 'number' ? `${v}px` : v)
</script>

<template>
  <div class="ls-box" :style="{ padding: val(padding), margin: val(margin), borderRadius: val(radius), background }">
    <slot />
  </div>
</template>

<style scoped>
.ls-box { box-sizing: border-box; }
</style>