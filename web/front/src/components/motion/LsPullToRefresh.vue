<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsPullToRefresh · 下拉刷新
 */
const props = withDefaults(defineProps<{
  loading?: boolean
  threshold?: number
}>(), { loading: false, threshold: 60 })

const emit = defineEmits<{ (e: 'refresh'): void }>()
const distance = ref(0)
let startY = 0
let pulling = false

function onDown(e: PointerEvent) {
  startY = e.clientY
  pulling = true
}
function onMove(e: PointerEvent) {
  if (!pulling) return
  distance.value = Math.max(0, e.clientY - startY)
}
function onUp() {
  if (!pulling) return
  pulling = false
  if (distance.value >= props.threshold) emit('refresh')
  distance.value = 0
}
</script>

<template>
  <div class="ls-ptr" @pointerdown="onDown" @pointermove="onMove" @pointerup="onUp">
    <div class="ls-ptr__indicator" :style="{ height: `${distance}px` }">
      <span class="ls-ptr__spinner" :class="{ 'ls-ptr__spinner--spin': loading }">↻</span>
    </div>
    <slot />
  </div>
</template>

<style scoped>
.ls-ptr { touch-action: pan-y; }
.ls-ptr__indicator { display: flex; align-items: center; justify-content: center; overflow: hidden; color: var(--muted); }
.ls-ptr__spinner--spin { animation: ls-ptr-spin .8s linear infinite; display: inline-block; }
@keyframes ls-ptr-spin { to { transform: rotate(360deg); } }
</style>