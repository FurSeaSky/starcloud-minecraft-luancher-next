<script setup lang="ts">
import { ref } from 'vue'
import { LsBox, LsButton, LsText } from '@/components'

const padding = ref(16)
const radius = ref(8)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">通用盒子</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="padding = padding === 16 ? 32 : 16">切换 padding 16/32</LsButton>
      <LsButton size="sm" variant="second" @click="radius = radius === 8 ? 0 : 8">切换圆角 8/0</LsButton>
    </div>

    <div class="sec-state">
      <LsBox :padding="padding" :radius="radius" background="var(--side, var(--core))">
        <span style="color: #fff">布局基元盒子</span>
      </LsBox>
    </div>

    <p class="sec-note">
      目标期望效果：最基础的布局盒子，padding/margin/radius/background 均可传入（数字自动转 px）；
      切换按钮观察内边距与圆角变化。验证布局基元。
    </p>
  </div>
</template>