<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsSuccessCheck, LsText } from '@/components'

const key = ref(0)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">成功勾选</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="key++">重播动画</LsButton>
    </div>

    <div class="sec-state">
      <LsSuccessCheck :key="key" :size="72" />
    </div>

    <p class="sec-note">
      目标期望效果：绿色圆环先顺时针描边（约 0.5s），随后对勾以笔划动画勾出（延迟 0.5s 起）。
      点击「重播动画」通过 key 重挂载即可从头播放，验证两段式成功反馈动效。
    </p>
  </div>
</template>