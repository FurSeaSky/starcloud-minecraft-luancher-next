<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsConfetti, LsText } from '@/components'

const active = ref(false)
function fire() {
  active.value = true
  window.setTimeout(() => { active.value = false }, 2600)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">撒花</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="fire">触发撒花</LsButton>
    </div>

    <LsConfetti :active="active" :pieces="40" />

    <p class="sec-note">
      目标期望效果：点击按钮后全屏飘落 40 片彩色纸屑（随机色、随机水平位置、错峰下落旋转），约 2.4s 后结束；
      验证撒花庆祝动效。
    </p>
  </div>
</template>