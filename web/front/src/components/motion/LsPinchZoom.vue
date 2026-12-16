<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsPinchZoom · 双指缩放
 */
const scale = ref(1)
let dist = 0

function onStart(e: TouchEvent) {
  if (e.touches.length === 2) {
    dist = Math.hypot(e.touches[0].clientX - e.touches[1].clientX, e.touches[0].clientY - e.touches[1].clientY)
  }
}
function onMove(e: TouchEvent) {
  if (e.touches.length !== 2) return
  const d = Math.hypot(e.touches[0].clientX - e.touches[1].clientX, e.touches[0].clientY - e.touches[1].clientY)
  if (dist) scale.value = Math.min(4, Math.max(1, scale.value * (d / dist)))
  dist = d
}
</script>

<template>
  <div class="ls-pz" @touchstart="onStart" @touchmove="onMove">
    <div class="ls-pz__inner" :style="{ transform: `scale(${scale})` }"><slot /></div>
  </div>
</template>

<style scoped>
.ls-pz { overflow: hidden; }
.ls-pz__inner { transform-origin: center; transition: transform .05s linear; }
</style>