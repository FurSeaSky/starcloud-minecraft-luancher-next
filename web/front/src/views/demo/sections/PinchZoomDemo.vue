<script setup lang="ts">
import { LsPinchZoom, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">双指缩放</LsText>
    <div class="sec-state">
      <LsPinchZoom>
        <div class="box">
          <p style="margin: 0 0 6px; font-size: 15px; font-weight: 700">可缩放内容</p>
          <p style="margin: 0; font-size: 12.5px">在触屏设备上双指捏合放大（1x–4x）</p>
        </div>
      </LsPinchZoom>
    </div>

    <p class="sec-note">
      目标期望效果：触屏双指捏合缩放内容（scale 限制在 1–4 倍），基于两指距离比例实时计算；
      桌面端鼠标无法触发，需触屏/设备模拟器验证。验证捏合缩放。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 8px; }
</style>