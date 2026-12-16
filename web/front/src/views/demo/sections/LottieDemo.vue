<script setup lang="ts">
import { LsLottie, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">Lottie 动画</LsText>
    <div class="sec-row">
      <LsLottie :width="80" :height="80" />
      <LsLottie :width="120" :height="120">
        <div class="custom">自定义插槽内容</div>
      </LsLottie>
    </div>

    <p class="sec-note">
      目标期望效果：无第三方依赖的轻量动画容器，默认渲染旋转圆环（主题色描边）；
      传入插槽可替换默认动画。验证动画容器与插槽。
    </p>
  </div>
</template>

<style scoped>
.custom { display: flex; align-items: center; justify-content: center; width: 100%; height: 100%; color: #fff; background: var(--side, var(--core)); border-radius: 50%; font-size: 12px; text-align: center; }
</style>