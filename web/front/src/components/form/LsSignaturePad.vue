<script setup lang="ts">
import { onMounted, ref } from 'vue'

/**
 * LsSignaturePad · 手写签名板
 * 合同签署、签收。
 */
const props = withDefaults(defineProps<{
  height?: number
  disabled?: boolean
  color?: string
}>(), { height: 160, disabled: false, color: 'currentColor' })

const emit = defineEmits<{
  (e: 'change', dataUrl: string | null): void
}>()

const canvas = ref<HTMLCanvasElement | null>(null)
let ctx: CanvasRenderingContext2D | null = null
let drawing = false

onMounted(() => {
  if (canvas.value) {
    ctx = canvas.value.getContext('2d')
    ctx!.lineWidth = 2.5
    ctx!.lineCap = 'round'
    ctx!.lineJoin = 'round'
  }
})

function pos(ev: PointerEvent): { x: number; y: number } {
  const rect = canvas.value!.getBoundingClientRect()
  return { x: ev.clientX - rect.left, y: ev.clientY - rect.top }
}
function down(ev: PointerEvent) {
  if (props.disabled) return
  drawing = true
  canvas.value?.setPointerCapture(ev.pointerId)
  const p = pos(ev)
  ctx?.beginPath()
  ctx?.moveTo(p.x, p.y)
}
function move(ev: PointerEvent) {
  if (!drawing || props.disabled) return
  const p = pos(ev)
  ctx?.lineTo(p.x, p.y)
  ctx?.stroke()
}
function up() {
  if (!drawing) return
  drawing = false
  emit('change', canvas.value?.toDataURL() ?? null)
}
function clear() {
  const c = canvas.value
  if (!c || !ctx) return
  ctx.clearRect(0, 0, c.width, c.height)
  emit('change', null)
}
</script>

<template>
  <div class="ls-sig" :class="{ 'ls-sig--disabled': disabled }">
    <canvas
      ref="canvas"
      class="ls-sig__canvas"
      :height="height"
      :style="{ color }"
      @pointerdown="down"
      @pointermove="move"
      @pointerup="up"
      @pointerleave="up"
    />
    <button class="ls-sig__clear" type="button" :disabled="disabled" @click="clear">清除</button>
  </div>
</template>

<style scoped>
.ls-sig {
  position: relative;
  margin: 12px 0;
}
.ls-sig--disabled { opacity: .5; pointer-events: none; }

.ls-sig__canvas {
  display: block;
  width: 100%;
  border: 1px solid var(--border);
  border-radius: 4px;
  background: var(--card);
  color: var(--text);
  touch-action: none;
  cursor: crosshair;
}

.ls-sig__clear {
  position: absolute;
  right: 8px;
  bottom: 8px;
  font-family: inherit;
  font-size: 11.5px;
  font-weight: 600;
  padding: 4px 12px;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--muted);
  cursor: pointer;
  transition: all .15s ease;
}
.ls-sig__clear:hover:not(:disabled) { border-color: var(--side, var(--core)); color: var(--text); }
</style>