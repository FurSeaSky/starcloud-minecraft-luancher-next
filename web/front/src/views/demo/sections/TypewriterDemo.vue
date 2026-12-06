<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsText, LsTypewriter } from '@/components'

const text = ref('正在刷入固件，请勿断开设备连接…')
const loop = ref(false)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">打字机</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="text = '重新输入新文案的演示效果'">换文案重播</LsButton>
      <LsButton size="sm" variant="second" @click="loop = !loop">循环：{{ loop ? '开' : '关' }}</LsButton>
    </div>

    <div class="sec-state">
      <LsText variant="h2"><LsTypewriter :text="text" :speed="80" :loop="loop" /></LsText>
    </div>

    <p class="sec-note">
      目标期望效果：文字以光标逐字打出（约 80ms/字，光标闪烁），打完后循环模式下停顿 1.2s 重新开始；
      换文案会立即重播。验证打字机动画。
    </p>
  </div>
</template>