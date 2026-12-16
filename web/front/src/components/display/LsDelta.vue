<script setup lang="ts">
/**
 * LsDelta · 升降箭头+数值
 * 同比/环比。
 */
withDefaults(defineProps<{
  value: number
  suffix?: string
  up?: boolean
}>(), { suffix: '%', up: true })
</script>

<template>
  <span class="ls-delta" :class="value >= 0 ? 'ls-delta--up' : 'ls-delta--down'">
    <span class="ls-delta__arrow">{{ value >= 0 ? (up ? '↑' : '↓') : (up ? '↓' : '↑') }}</span>
    {{ Math.abs(value) }}{{ suffix }}
  </span>
</template>

<style scoped>
.ls-delta { display: inline-flex; align-items: center; gap: 2px; font-size: 12.5px; font-weight: 700; font-variant-numeric: tabular-nums; }
.ls-delta--up { color: #16a34a; }
.ls-delta--down { color: #dc2626; }
</style>