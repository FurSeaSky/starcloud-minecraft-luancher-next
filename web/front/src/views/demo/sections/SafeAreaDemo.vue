<script setup lang="ts">
import { LsSafeArea, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">安全区</LsText>
    <div class="sec-state">
      <LsSafeArea top bottom style="border: 1px dashed var(--border); border-radius: 4px;">
        <div class="box">上下安全区内边距自适应刘海/底部指示条</div>
      </LsSafeArea>
    </div>

    <p class="sec-note">
      目标期望效果：使用 env(safe-area-inset-*) 为顶部/底部留白，桌面端通常为 0、全面屏设备自动加内边距；
      top/bottom 可单独开关。验证安全区适配占位。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 12px; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; text-align: center; }
</style>