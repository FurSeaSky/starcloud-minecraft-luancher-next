<script setup lang="ts">
import { LsParallax, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">视差滚动</LsText>
    <div class="sec-state" style="height: 240px; overflow: hidden; background: var(--bg-deep); border-radius: 4px;">
      <div style="display: flex; gap: 20px; align-items: center; justify-content: center; height: 100%;">
        <LsParallax :speed="0.3">
          <div class="box box--a">速度 0.3</div>
        </LsParallax>
        <LsParallax :speed="-0.3">
          <div class="box box--b">速度 -0.3</div>
        </LsParallax>
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：滚动整个页面时，两块内容以不同速度/方向相对位移（speed 正负相反），产生视差层次感；
      在长页面中上下滚动即可观察。验证视差滚动。
    </p>
  </div>
</template>

<style scoped>
.box { display: flex; align-items: center; justify-content: center; width: 120px; height: 80px; color: #fff; border-radius: 8px; font-size: 13px; }
.box--a { background: var(--side, var(--core)); }
.box--b { background: #f59e0b; }
</style>