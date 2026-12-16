<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsResizable · 可拖拽调整尺寸
 */
const props = withDefaults(defineProps<{
  width?: number
  height?: number
  minWidth?: number
  minHeight?: number
}>(), { width: 240, height: 160, minWidth: 120, minHeight: 80 })

const w = ref(props.width)
const h = ref(props.height)
let startX = 0
let startY = 0
let dragging = false

function start(e: MouseEvent) {
  dragging = true
  startX = e.clientX
  startY = e.clientY
  document.body.style.userSelect = 'none'
}
function move(e: MouseEvent) {
  if (!dragging) return
  w.value = Math.max(props.minWidth, props.width + e.clientX - startX)
  h.value = Math.max(props.minHeight, props.height + e.clientY - startY)
}
function end() {
  dragging = false
  document.body.style.userSelect = ''
}
onMounted(() => {
  document.addEventListener('mousemove', move)
  document.addEventListener('mouseup', end)
})
onBeforeUnmount(() => {
  document.body.style.userSelect = ''
  document.removeEventListener('mousemove', move)
  document.removeEventListener('mouseup', end)
})
</script>

<template>
  <div class="ls-rsz" :style="{ width: `${w}px`, height: `${h}px` }">
    <slot />
    <span class="ls-rsz__handle" @mousedown="start" />
  </div>
</template>

<style scoped>
.ls-rsz { position: relative; box-sizing: border-box; overflow: hidden; }
.ls-rsz__handle { position: absolute; right: 0; bottom: 0; width: 14px; height: 14px; cursor: nwse-resize; }
.ls-rsz__handle::after { content: ''; position: absolute; right: 3px; bottom: 3px; width: 8px; height: 8px; border-right: 2px solid var(--muted); border-bottom: 2px solid var(--muted); }
</style>