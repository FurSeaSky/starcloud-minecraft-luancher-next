<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsRingProgress · 环形进度
 * 上传、任务完成度。
 */
const props = withDefaults(defineProps<{
  value: number
  size?: number
  stroke?: number
  showValue?: boolean
}>(), { size: 72, stroke: 6, showValue: true })

const R = computed(() => (props.size - props.stroke) / 2)
const C = computed(() => 2 * Math.PI * R.value)
const dash = computed(() => {
  const v = Math.max(0, Math.min(100, props.value))
  return `${(v / 100) * C.value} ${C.value}`
})
</script>

<template>
  <div class="ls-ring" :style="{ width: `${size}px`, height: `${size}px` }">
    <svg :width="size" :height="size">
      <circle :cx="size / 2" :cy="size / 2" :r="R" fill="none" stroke="var(--bg-deep)" :stroke-width="stroke" />
      <circle
        :cx="size / 2" :cy="size / 2" :r="R" fill="none" stroke="var(--side, var(--core))"
        :stroke-width="stroke" stroke-linecap="round" :stroke-dasharray="dash"
        :transform="`rotate(-90 ${size / 2} ${size / 2})`"
      />
    </svg>
    <span v-if="showValue" class="ls-ring__val">{{ Math.round(Math.min(100, Math.max(0, value))) }}%</span>
  </div>
</template>

<style scoped>
.ls-ring { position: relative; display: inline-flex; align-items: center; justify-content: center; }
.ls-ring__val { position: absolute; inset: 0; display: flex; align-items: center; justify-content: center; font-size: 13px; font-weight: 700; color: var(--heading); font-variant-numeric: tabular-nums; }
</style>