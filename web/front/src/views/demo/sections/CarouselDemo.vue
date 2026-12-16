<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsCarousel, LsText } from '@/components'

const make = (color: string, label: string) =>
  `data:image/svg+xml;utf8,${encodeURIComponent(`<svg xmlns="http://www.w3.org/2000/svg" width="400" height="220"><rect width="400" height="220" fill="${color}"/><text x="200" y="115" fill="#fff" font-size="26" text-anchor="middle">${label}</text></svg>`)}`

const items = [
  make('#5c8dff', 'Slide 1'),
  make('#22c55e', 'Slide 2'),
  make('#f59e0b', 'Slide 3'),
]
const autoplay = ref(false)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">轮播</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="autoplay = !autoplay">自动播放：{{ autoplay ? '开' : '关' }}</LsButton>
    </div>

    <div class="sec-state" style="max-width: 420px;">
      <LsCarousel :items="items" :autoplay="autoplay" :interval="2000" show-dots />
    </div>

    <p class="sec-note">
      目标期望效果：三张幻灯片，点击左右箭头或底部圆点切换（track 横向滑动）；开启自动播放后每 2s 自动轮播。
      验证轮播切换与自动播放。
    </p>
  </div>
</template>