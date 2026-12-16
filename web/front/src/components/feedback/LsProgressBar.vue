<script setup lang="ts">
import { computed, ref, watch, onBeforeUnmount } from 'vue'

/**
 * LsProgressBar · 线性进度条
 * mode normal 平滑推进 | stutter 滞涩推进（分段 + 段间停顿，暗色更慢）。
 */
const props = withDefaults(defineProps<{
  /** 0 - 100 */
  modelValue?: number
  mode?: 'normal' | 'stutter'
  /** 不定态：往复滑动，忽略 modelValue */
  indeterminate?: boolean
  /** 数值（由使用方注入文案） */
  showValue?: boolean
  height?: string
}>(), { modelValue: 0, mode: 'normal', indeterminate: false, showValue: false, height: '6px' })

/** 实际渲染的宽度（滞涩模式由分步动画驱动） */
const display = ref(props.modelValue)

let timers: number[] = []
function clearTimers() {
  timers.forEach(t => window.clearTimeout(t))
  timers = []
}

function animateTo(target: number) {
  clearTimers()
  const from = display.value
  if (props.mode !== 'stutter') {
    display.value = target
    return
  }
  const dark = document.documentElement.classList.contains('dark')
  const move = dark ? 400 : 300
  const pause = dark ? 120 : 60
  const seg = 4
  for (let i = 1; i <= seg; i++) {
    const t = from + ((target - from) * i) / seg
    timers.push(window.setTimeout(() => { display.value = t }, i * (move + pause)))
  }
}

watch(() => props.modelValue, v => animateTo(Math.min(100, Math.max(0, v))), { immediate: true })
onBeforeUnmount(clearTimers)

const width = computed(() => `${Math.min(100, Math.max(0, display.value))}%`)
</script>

<template>
  <div class="ls-progress">
    <div
      class="ls-progress__track"
      :class="{ 'ls-progress__track--indet': indeterminate }"
      :style="{ height }"
    >
      <div v-if="indeterminate" class="ls-progress__slider" />
      <div v-else class="ls-progress__fill" :style="{ width }" />
    </div>
    <span v-if="showValue && !indeterminate" class="ls-progress__value">{{ Math.round(display) }}%</span>
  </div>
</template>

<style scoped>
.ls-progress {
  display: flex;
  align-items: center;
  gap: 10px;
  margin: 10px 0;
}
.ls-progress__track {
  flex: 1;
  border-radius: 3px;
  overflow: hidden;
  position: relative;
  background: var(--border);
  transition: background var(--motion-switch-fade, .15s) ease;
}
.ls-progress__fill {
  height: 100%;
  border-radius: 3px;
  background: var(--side, var(--core));
  transition:
    width var(--motion-prog-move, 300ms) var(--motion-ease, cubic-bezier(.4, 0, .2, 1)),
    background var(--motion-switch-fade, .15s) ease;
}

/* 不定态：往复滑动 */
.ls-progress__slider {
  position: absolute;
  top: 0; bottom: 0;
  width: 36%;
  border-radius: 3px;
  background: var(--side, var(--core));
  animation: ls-progress-slide 1.4s var(--motion-ease, cubic-bezier(.4, 0, .2, 1)) infinite;
}
:global(html.dark) .ls-progress__slider {
  animation-duration: 1.9s;
}
@keyframes ls-progress-slide {
  0%   { left: -36%; }
  100% { left: 100%; }
}

.ls-progress__value {
  font-size: 11.5px;
  font-weight: 600;
  color: var(--muted);
  min-width: 36px;
  text-align: right;
  transition: color .35s ease;
}
</style>
