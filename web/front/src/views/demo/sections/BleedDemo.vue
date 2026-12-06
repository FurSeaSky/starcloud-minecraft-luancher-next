<script setup lang="ts">
import { LsBleed, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">出血容器</LsText>
    <div class="sec-state">
      <div style="padding: 0 16px; background: var(--bg-deep); border-radius: 4px; overflow: hidden;">
        <p style="margin: 8px 0; font-size: 12px; color: var(--muted)">父容器有 16px 内边距</p>
        <LsBleed :amount="16">
          <div class="box">出血到父容器边缘</div>
        </LsBleed>
        <p style="margin: 8px 0; font-size: 12px; color: var(--muted)">下方内容仍受内边距约束</p>
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：以负外边距突破父容器内边距，让内容「出血」到边缘全宽；amount 控制突破量。
      常用于全宽图、分隔条。验证负 margin 出血。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 12px; text-align: center; color: #fff; background: var(--side, var(--core)); font-size: 13px; }
</style>