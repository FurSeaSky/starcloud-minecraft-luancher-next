<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsErrorCross, LsText } from '@/components'

const key = ref(0)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">失败叉号</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="key++">重播动画</LsButton>
    </div>

    <div class="sec-state">
      <LsErrorCross :key="key" :size="72" />
    </div>

    <p class="sec-note">
      目标期望效果：红色圆环描边后，两条斜线依次画出形成「✕」。与「成功勾选」同构、仅语义色与笔画不同。
      点击「重播动画」重新播放，验证失败反馈动效。
    </p>
  </div>
</template>