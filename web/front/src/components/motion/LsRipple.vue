<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsRipple · 水波纹
 */
interface RippleDot { x: number; y: number; size: number; key: number }

const ripples = ref<RippleDot[]>([])
let seed = 0

function add(e: MouseEvent) {
  const el = e.currentTarget as HTMLElement
  const rect = el.getBoundingClientRect()
  const size = Math.max(rect.width, rect.height)
  const dot: RippleDot = { x: e.clientX - rect.left, y: e.clientY - rect.top, size, key: ++seed }
  ripples.value.push(dot)
  window.setTimeout(() => { ripples.value = ripples.value.filter(r => r.key !== dot.key) }, 500)
}
</script>

<template>
  <div class="ls-ripple" @click="add">
    <span
      v-for="r in ripples"
      :key="r.key"
      class="ls-ripple__dot"
      :style="{ left: `${r.x}px`, top: `${r.y}px`, width: `${r.size}px`, height: `${r.size}px` }"
    />
    <slot />
  </div>
</template>

<style scoped>
.ls-ripple { position: relative; overflow: hidden; }
.ls-ripple__dot { position: absolute; border-radius: 50%; background: currentColor; opacity: .25; transform: translate(-50%, -50%) scale(0); animation: ls-ripple .5s ease-out forwards; pointer-events: none; }
@keyframes ls-ripple { to { transform: translate(-50%, -50%) scale(1); opacity: 0; } }
</style>