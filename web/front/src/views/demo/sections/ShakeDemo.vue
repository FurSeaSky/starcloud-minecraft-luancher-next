<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsShake, LsText } from '@/components'

const trigger = ref(false)
function shake() {
  trigger.value = false
  requestAnimationFrame(() => { trigger.value = true })
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">抖动</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="shake">触发抖动</LsButton>
    </div>

    <div class="sec-state">
      <LsShake :trigger="trigger">
        <div class="box">抖动元素</div>
      </LsShake>
    </div>

    <p class="sec-note">
      目标期望效果：点击按钮后盒子左右快速抖动约 0.4s（幅度递减），用于错误提示、强调等；
      通过重置 trigger 再置 true 可重复触发。验证抖动动画。
    </p>
  </div>
</template>

<style scoped>
.box { display: inline-flex; align-items: center; justify-content: center; padding: 18px 28px; color: #fff; background: #dc2626; border-radius: 8px; font-size: 13px; }
</style>