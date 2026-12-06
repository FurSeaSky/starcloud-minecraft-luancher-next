<script setup lang="ts">
import { computed, onBeforeUnmount, onMounted, ref, watch } from 'vue'

/**
 * LsCountdown · 倒计时
 * 秒杀、活动截止。
 */
const props = withDefaults(defineProps<{
  target: number | string
  format?: string
}>(), { format: 'HH:mm:ss' })

const emit = defineEmits<{ (e: 'finish'): void }>()

const now = ref(Date.now())
let timer: ReturnType<typeof setInterval> | null = null

onMounted(() => {
  timer = setInterval(() => { now.value = Date.now() }, 1000)
})
onBeforeUnmount(() => { if (timer) clearInterval(timer) })

const remain = computed(() => {
  const t = typeof props.target === 'number' ? props.target : new Date(props.target).getTime()
  return Math.max(0, t - now.value)
})

watch(remain, (v) => { if (v <= 0) emit('finish') })

const text = computed(() => {
  const total = Math.floor(remain.value / 1000)
  const h = Math.floor(total / 3600)
  const m = Math.floor((total % 3600) / 60)
  const s = total % 60
  const pad = (n: number) => String(n).padStart(2, '0')
  return props.format
    .replace('HH', pad(h))
    .replace('mm', pad(m))
    .replace('ss', pad(s))
})
</script>

<template>
  <span class="ls-cd">{{ text }}</span>
</template>

<style scoped>
.ls-cd { font-variant-numeric: tabular-nums; font-weight: 700; color: var(--heading); font-family: 'SFMono-Regular', Consolas, Menlo, monospace; }
</style>