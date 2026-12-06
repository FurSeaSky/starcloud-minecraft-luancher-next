<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsCaptcha · 滑块验证码
 * 登录、防刷提交；拖动滑块到最右侧完成校验。
 */
const props = withDefaults(defineProps<{
  width?: number
  disabled?: boolean
}>(), { width: 280, disabled: false })

const emit = defineEmits<{
  (e: 'success'): void
  (e: 'reset'): void
}>()

const state = ref<'idle' | 'dragging' | 'done'>('idle')
const offset = ref(0)
const trackRef = ref<HTMLElement | null>(null)

const maxOffset = computed(() => {
  const track = trackRef.value
  if (!track) return props.width - 40
  return track.clientWidth - 40
})

function onPointerDown(ev: PointerEvent) {
  if (props.disabled || state.value === 'done') return
  state.value = 'dragging'
  ;(ev.target as HTMLElement).setPointerCapture?.(ev.pointerId)
}
function onPointerMove(ev: PointerEvent) {
  if (state.value !== 'dragging') return
  const track = trackRef.value
  if (!track) return
  const rect = track.getBoundingClientRect()
  const x = ev.clientX - rect.left - 20
  offset.value = Math.max(0, Math.min(maxOffset.value, x))
}
function onPointerUp() {
  if (state.value !== 'dragging') return
  if (offset.value >= maxOffset.value - 2) {
    state.value = 'done'
    offset.value = maxOffset.value
    emit('success')
  } else {
    offset.value = 0
    state.value = 'idle'
    emit('reset')
  }
}
</script>

<template>
  <div
    ref="trackRef"
    class="ls-captcha"
    :class="[`ls-captcha--${state}`, { 'ls-captcha--disabled': disabled }]"
    :style="{ width: `${width}px` }"
  >
    <div class="ls-captcha__track" :style="{ width: `${offset}px` }" />
    <span class="ls-captcha__label">
      {{ state === 'done' ? '验证通过' : '拖动滑块完成验证' }}
    </span>
    <div
      class="ls-captcha__thumb"
      :style="{ transform: `translateX(${offset}px)` }"
      @pointerdown="onPointerDown"
      @pointermove="onPointerMove"
      @pointerup="onPointerUp"
      @pointercancel="onPointerUp"
    >{{ state === 'done' ? '✓' : '→' }}</div>
  </div>
</template>

<style scoped>
.ls-captcha {
  position: relative;
  height: 40px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--bg-deep);
  overflow: hidden;
  user-select: none;
  touch-action: none;
  margin: 12px 0;
}
.ls-captcha--disabled { opacity: .5; pointer-events: none; }

.ls-captcha__track {
  position: absolute;
  left: 0;
  top: 0;
  bottom: 0;
  background: var(--success);
  transition: width .15s ease;
}

.ls-captcha__label {
  position: absolute;
  inset: 0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  transition: color .35s ease;
}
.ls-captcha--done .ls-captcha__label { color: var(--on-side); }

.ls-captcha__thumb {
  position: absolute;
  left: 0;
  top: 0;
  width: 40px;
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  font-weight: 700;
  background: var(--card);
  border-right: 1px solid var(--border);
  color: var(--side-text, var(--text));
  cursor: grab;
  transition: transform .12s ease, background .35s ease, color .35s ease;
}
.ls-captcha__thumb:active { cursor: grabbing; }
.ls-captcha--done .ls-captcha__thumb {
  background: var(--success);
  color: var(--on-side);
  border-right-color: var(--success);
}
</style>