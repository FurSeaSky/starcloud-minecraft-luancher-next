<script setup lang="ts">
import { computed, onBeforeUnmount, ref } from 'vue'

/**
 * LsTimer · 计时器（正计时）
 * 通话时长、任务耗时。
 */
const props = withDefaults(defineProps<{
  start?: boolean
  format?: string
}>(), { start: false, format: 'HH:mm:ss' })

const elapsed = ref(0)
let timer: ReturnType<typeof setInterval> | null = null

function run() {
  if (timer) return
  timer = setInterval(() => { elapsed.value += 1000 }, 1000)
}
function pause() {
  if (timer) { clearInterval(timer); timer = null }
}
function reset() {
  pause()
  elapsed.value = 0
}
if (props.start) run()
onBeforeUnmount(pause)

const text = computed(() => {
  const total = Math.floor(elapsed.value / 1000)
  const h = Math.floor(total / 3600)
  const m = Math.floor((total % 3600) / 60)
  const s = total % 60
  const pad = (n: number) => String(n).padStart(2, '0')
  return props.format.replace('HH', pad(h)).replace('mm', pad(m)).replace('ss', pad(s))
})

defineExpose({ start: run, pause, reset })
</script>

<template>
  <span class="ls-timer">{{ text }}</span>
</template>

<style scoped>
.ls-timer { font-variant-numeric: tabular-nums; font-weight: 700; color: var(--heading); font-family: 'SFMono-Regular', Consolas, Menlo, monospace; }
</style>