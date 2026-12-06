<script setup lang="ts">
import { LsMotion, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">动效编排</LsText>
    <div class="sec-state">
      <div class="grid">
        <LsMotion preset="scale"><div class="box">scale（悬停放大）</div></LsMotion>
        <LsMotion preset="slide"><div class="box">slide（悬停右移）</div></LsMotion>
        <LsMotion preset="spring"><div class="box">spring（弹性放大）</div></LsMotion>
        <LsMotion preset="fade"><div class="box">fade（无位移）</div></LsMotion>
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：四种预设过渡，将鼠标悬停在卡片上分别观察 scale 放大、slide 右移、spring 弹性放大、fade 无位移；
      spring 使用弹性缓动曲线（cubic-bezier .34/1.56）。验证动效编排预设。
    </p>
  </div>
</template>

<style scoped>
.grid { display: grid; grid-template-columns: repeat(2, 1fr); gap: 12px; }
.box { padding: 18px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 8px; font-size: 13px; }
</style>