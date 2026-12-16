<script setup lang="ts">
import { LsSpinner, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">加载动画</LsText>
    <div class="sec-row">
      <LsSpinner :size="16" />
      <LsSpinner :size="24" />
      <LsSpinner :size="32" label="加载中…" />
      <LsSpinner :size="40" label="正在连接设备" />
    </div>

    <p class="sec-note">
      目标期望效果：一圈旋转的圆环，尺寸随 size 递增，环粗细自动适配；label 为可选的右侧文字。
      圆环颜色跟随「倾诉/包容」状态主题。所有尺寸同时旋转即为预期。
    </p>
  </div>
</template>