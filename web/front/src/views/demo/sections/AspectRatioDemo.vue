<script setup lang="ts">
import { ref } from 'vue'
import { LsAspectRatio, LsButton, LsText } from '@/components'

const ratio = ref(1)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">宽高比容器</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="ratio = 1">1:1</LsButton>
      <LsButton size="sm" variant="second" @click="ratio = 16 / 9">16:9</LsButton>
      <LsButton size="sm" variant="second" @click="ratio = 4 / 3">4:3</LsButton>
    </div>

    <div class="sec-state" style="max-width: 320px;">
      <LsAspectRatio :ratio="ratio">
        <div class="box">当前宽高比 {{ ratio }}</div>
      </LsAspectRatio>
    </div>

    <p class="sec-note">
      目标期望效果：容器宽度 100%，高度按 ratio 自动计算（CSS aspect-ratio），内容绝对填充；
      切换 1:1 / 16:9 / 4:3 可看到高度随之变化。验证宽高比约束。
    </p>
  </div>
</template>

<style scoped>
.box { position: absolute; inset: 0; display: flex; align-items: center; justify-content: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
</style>