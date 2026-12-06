<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsDrag · 拖拽封装
 */
const props = withDefaults(defineProps<{
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'start', pos: { x: number; y: number }): void
  (e: 'move', pos: { x: number; y: number }): void
  (e: 'end', pos: { x: number; y: number }): void
}>()

const dragging = ref(false)
let startX = 0
let startY = 0

function onMove(e: PointerEvent) {
  if (!dragging.value) return
  emit('move', { x: e.clientX - startX, y: e.clientY - startY })
}
function onUp(e: PointerEvent) {
  dragging.value = false
  emit('end', { x: e.clientX - startX, y: e.clientY - startY })
  window.removeEventListener('pointermove', onMove)
  window.removeEventListener('pointerup', onUp)
}
function onDown(e: PointerEvent) {
  if (props.disabled) return
  dragging.value = true
  startX = e.clientX
  startY = e.clientY
  emit('start', { x: 0, y: 0 })
  window.addEventListener('pointermove', onMove)
  window.addEventListener('pointerup', onUp)
}
</script>

<template>
  <div class="ls-drag" @pointerdown="onDown"><slot /></div>
</template>

<style scoped>
.ls-drag { touch-action: none; cursor: grab; }
</style>