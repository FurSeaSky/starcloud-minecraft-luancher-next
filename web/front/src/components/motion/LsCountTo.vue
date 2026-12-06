<script setup lang="ts">
import { ref, watch, onMounted } from 'vue'

/**
 * LsCountTo · 数字递增
 */
const props = withDefaults(defineProps<{
  value?: number
  duration?: number
  decimals?: number
  prefix?: string
  suffix?: string
}>(), { value: 0, duration: 1000, decimals: 0, prefix: '', suffix: '' })

const display = ref(0)

function animate(from: number, to: number) {
  const start = performance.now()
  const step = (now: number) => {
    const t = Math.min(1, (now - start) / props.duration)
    const eased = 1 - Math.pow(1 - t, 3)
    display.value = from + (to - from) * eased
    if (t < 1) requestAnimationFrame(step)
  }
  requestAnimationFrame(step)
}

onMounted(() => { display.value = props.value })
watch(() => props.value, (nv, ov) => animate(ov ?? 0, nv))
</script>

<template>
  <span class="ls-count">{{ prefix }}{{ display.toFixed(decimals) }}{{ suffix }}</span>
</template>

<style scoped>
.ls-count { font-variant-numeric: tabular-nums; }
</style>