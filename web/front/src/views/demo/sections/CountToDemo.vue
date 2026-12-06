<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsCountTo, LsText } from '@/components'

const value = ref(0)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">数字递增</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="value += 1000">+1000</LsButton>
      <LsButton variant="second" @click="value = 0">重置 0</LsButton>
    </div>

    <div class="sec-state">
      <LsText variant="stat">
        <LsCountTo :value="value" :duration="1200" :decimals="2" prefix="¥" suffix="" />
      </LsText>
    </div>

    <p class="sec-note">
      目标期望效果：点击 +1000，数字在 1.2s 内以缓动（先快后慢）从旧值递增到新值，保留两位小数、带 ¥ 前缀；
      重置则从当前值回落到 0。验证数字滚动动画。
    </p>
  </div>
</template>