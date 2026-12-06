<script setup lang="ts">
import { LsBounce, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">弹跳</LsText>
    <div class="sec-state">
      <LsBounce>
        <div class="box">弹跳中</div>
      </LsBounce>
    </div>

    <p class="sec-note">
      目标期望效果：元素以 0.9s 周期持续上下弹跳（translateY 0 → -8px），用于吸引注意力的装饰；
      验证弹跳循环动画。
    </p>
  </div>
</template>

<style scoped>
.box { display: inline-flex; align-items: center; justify-content: center; padding: 18px 28px; color: #fff; background: var(--side, var(--core)); border-radius: 8px; font-size: 13px; }
</style>