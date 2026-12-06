<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsGauge · 仪表盘
 * 健康度、完成度。
 */
const props = withDefaults(defineProps<{
  value: number
  min?: number
  max?: number
  label?: string
  size?: number
}>(), { min: 0, max: 100, label: '', size: 120 })

const pct = computed(() => Math.max(0, Math.min(1, (props.value - props.min) / (props.max - props.min))))
const R = 45
const C = 2 * Math.PI * R
const dash = computed(() => `${pct.value * C} ${C}`)
</script>

<template>
  <div class="ls-gauge" :style="{ width: `${size}px`, height: `${size}px` }">
    <svg class="ls-gauge__svg" :viewBox="'0 0 120 120'" :width="size" :height="size">
      <circle cx="60" cy="60" :r="R" fill="none" stroke="var(--bg-deep)" stroke-width="10" />
      <circle
        cx="60" cy="60" :r="R" fill="none" stroke="var(--side, var(--core))" stroke-width="10"
        stroke-linecap="round" :stroke-dasharray="dash" transform="rotate(-90 60 60)"
      />
    </svg>
    <div class="ls-gauge__value">
      <span class="ls-gauge__num">{{ Math.round(pct * 100) }}%</span>
      <span v-if="label" class="ls-gauge__label">{{ label }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-gauge { position: relative; display: inline-flex; align-items: center; justify-content: center; }
.ls-gauge__svg { transform: rotate(0deg); }
.ls-gauge__value { position: absolute; inset: 0; display: flex; flex-direction: column; align-items: center; justify-content: center; }
.ls-gauge__num { font-size: 22px; font-weight: 800; color: var(--heading); font-variant-numeric: tabular-nums; }
.ls-gauge__label { font-size: 11px; color: var(--muted); }
</style>