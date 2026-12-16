<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsImageCompare · 前后对比滑块
 * 效果对比。
 */
withDefaults(defineProps<{
  before: string
  after: string
}>(), { before: '', after: '' })

const pos = ref(50)
function onMove(ev: MouseEvent | TouchEvent) {
  const target = ev.currentTarget as HTMLElement
  const rect = target.getBoundingClientRect()
  const x = 'touches' in ev ? ev.touches[0].clientX : (ev as MouseEvent).clientX
  pos.value = Math.max(0, Math.min(100, ((x - rect.left) / rect.width) * 100))
}
</script>

<template>
  <div class="ls-icmp" @mousemove="onMove" @touchmove="onMove">
    <img class="ls-icmp__img" :src="before" alt="">
    <div class="ls-icmp__after" :style="{ width: `${pos}%` }">
      <img class="ls-icmp__img" :src="after" alt="">
    </div>
    <div class="ls-icmp__handle" :style="{ left: `${pos}%` }" />
  </div>
</template>

<style scoped>
.ls-icmp { position: relative; overflow: hidden; border-radius: 4px; user-select: none; }
.ls-icmp__img { width: 100%; display: block; }
.ls-icmp__after { position: absolute; top: 0; left: 0; height: 100%; overflow: hidden; }
.ls-icmp__after .ls-icmp__img { width: auto; max-width: none; height: 100%; object-fit: cover; }
.ls-icmp__handle {
  position: absolute; top: 0; bottom: 0; width: 2px; background: #fff;
  transform: translateX(-50%); box-shadow: 0 0 0 1px rgba(0, 0, 0, .2); pointer-events: none;
}
.ls-icmp__handle::after {
  content: ''; position: absolute; top: 50%; left: 50%; transform: translate(-50%, -50%);
  width: 24px; height: 24px; border-radius: 50%; background: #fff;
  box-shadow: 0 1px 4px rgba(0, 0, 0, .3);
}
</style>