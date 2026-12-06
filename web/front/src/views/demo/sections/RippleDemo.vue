<script setup lang="ts">
import { LsRipple, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">水波纹</LsText>
    <div class="sec-state">
      <LsRipple>
        <div class="box">点我产生水波纹</div>
      </LsRipple>
    </div>

    <p class="sec-note">
      目标期望效果：在盒子上任意位置点击，以点击点为圆心扩散一个圆形波纹（约 0.5s 扩散并淡出）；
      连续点击可叠加多个波纹。验证水波纹涟漪效果。
    </p>
  </div>
</template>

<style scoped>
.box { display: flex; align-items: center; justify-content: center; height: 120px; color: #fff; background: var(--side, var(--core)); border-radius: 8px; cursor: pointer; user-select: none; font-size: 14px; }
</style>