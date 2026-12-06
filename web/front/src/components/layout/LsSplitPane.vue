<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsSplitPane · 可拖拽分栏
 */
const props = withDefaults(defineProps<{
  direction?: 'horizontal' | 'vertical'
  initial?: number
  min?: number
}>(), { direction: 'horizontal', initial: 50, min: 15 })

const ratio = ref(props.initial)
const root = ref<HTMLElement | null>(null)
let dragging = false

function start() {
  dragging = true
  document.body.style.userSelect = 'none'
}
function move(e: MouseEvent) {
  if (!dragging || !root.value) return
  const rect = root.value.getBoundingClientRect()
  const total = props.direction === 'horizontal' ? rect.width : rect.height
  const pos = props.direction === 'horizontal' ? e.clientX - rect.left : e.clientY - rect.top
  ratio.value = Math.min(100 - props.min, Math.max(props.min, (pos / total) * 100))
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
  <div ref="root" class="ls-split" :class="{ 'ls-split--v': direction === 'vertical' }">
    <div class="ls-split__pane" :style="direction === 'vertical' ? { height: `${ratio}%` } : { width: `${ratio}%` }">
      <slot name="first" />
    </div>
    <div class="ls-split__divider" @mousedown="start" />
    <div class="ls-split__pane ls-split__pane--fill">
      <slot name="second" />
    </div>
  </div>
</template>

<style scoped>
.ls-split { display: flex; height: 100%; }
.ls-split--v { flex-direction: column; }
.ls-split__pane { overflow: auto; min-width: 0; min-height: 0; }
.ls-split__pane--fill { flex: 1; }
.ls-split__divider { flex: none; width: 4px; cursor: col-resize; background: var(--border); }
.ls-split--v .ls-split__divider { width: auto; height: 4px; cursor: row-resize; }
</style>