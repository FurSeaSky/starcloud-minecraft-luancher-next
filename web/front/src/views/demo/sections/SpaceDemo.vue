<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsSpace, LsText } from '@/components'

const direction = ref<'horizontal' | 'vertical'>('horizontal')
const size = ref(8)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">间距容器</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="direction = 'horizontal'">水平</LsButton>
      <LsButton size="sm" variant="second" @click="direction = 'vertical'">垂直</LsButton>
      <LsButton size="sm" variant="second" @click="size = size === 8 ? 20 : 8">切换间距 8/20</LsButton>
    </div>

    <div class="sec-state">
      <LsSpace :direction="direction" :size="size">
        <span class="chip">A</span>
        <span class="chip">B</span>
        <span class="chip">C</span>
      </LsSpace>
    </div>

    <p class="sec-note">
      目标期望效果：统一子元素间距的 Flex 容器，direction 决定横排/竖排，size 统一 gap；
      切换方向与间距可观察子元素均匀排布。验证间距容器。
    </p>
  </div>
</template>

<style scoped>
.chip { padding: 8px 16px; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
</style>