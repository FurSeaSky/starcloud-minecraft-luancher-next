<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsSparkline · 迷你趋势图
 * 表格内趋势。
 */
const props = withDefaults(defineProps<{
  values: number[]
  width?: number
  height?: number
  stroke?: string
}>(), { width: 100, height: 32, stroke: '' })

const pts = computed(() => {
  const vs = props.values
  if (!vs.length) return ''
  const min = Math.min(...vs)
  const max = Math.max(...vs)
  const range = max - min || 1
  return vs.map((v, i) => {
    const x = (i / (vs.length - 1)) * props.width
    const y = props.height - ((v - min) / range) * (props.height - 4) - 2
    return `${x},${y}`
  }).join(' ')
})
</script>

<template>
  <svg class="ls-spark" :width="width" :height="height" :viewBox="`0 0 ${width} ${height}`">
    <polyline :points="pts" fill="none" :stroke="stroke || 'var(--side, var(--core))'" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" />
  </svg>
</template>

<style scoped>
.ls-spark { display: inline-block; vertical-align: middle; }
</style>