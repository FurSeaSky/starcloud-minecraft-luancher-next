<script setup lang="ts">
import { LsPulse, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">脉冲</LsText>
    <div class="sec-state">
      <LsPulse>
        <div class="box">脉冲呼吸</div>
      </LsPulse>
    </div>

    <p class="sec-note">
      目标期望效果：元素以 1.6s 周期持续「放大-恢复」呼吸（scale 1→1.05 并降低透明度）；
      用于在线状态、加载中的视觉暗示。验证脉冲循环动画。
    </p>
  </div>
</template>

<style scoped>
.box { display: inline-flex; align-items: center; justify-content: center; padding: 18px 28px; color: #fff; background: var(--side, var(--core)); border-radius: 8px; font-size: 13px; }
</style>