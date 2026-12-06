<script setup lang="ts">
import { LsScrollProgress, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">滚动进度</LsText>
    <div class="sec-state">
      <div class="box">滚动整个页面，顶部细进度条实时反映阅读进度</div>
    </div>

    <LsScrollProgress />

    <p class="sec-note">
      目标期望效果：固定在视口顶部的 3px 进度条，随页面滚动从 0% 增长到 100%（主题色填充）；
      滚动本页面即可在顶部看到。验证滚动进度条。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>