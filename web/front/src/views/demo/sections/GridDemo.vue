<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsGrid, LsText } from '@/components'

const columns = ref<number | string>(3)
const gap = ref(12)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">网格容器</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="columns = 2">2 列</LsButton>
      <LsButton size="sm" variant="second" @click="columns = 3">3 列</LsButton>
      <LsButton size="sm" variant="second" @click="columns = 4">4 列</LsButton>
      <LsButton size="sm" variant="second" @click="gap = gap === 12 ? 24 : 12">切换间距</LsButton>
    </div>

    <div class="sec-state">
      <LsGrid :columns="columns" :gap="gap">
        <div v-for="i in 6" :key="i" class="cell">{{ i }}</div>
      </LsGrid>
    </div>

    <p class="sec-note">
      目标期望效果：CSS Grid 容器，columns 决定列数（数字自动 repeat(n,1fr)），gap 控制间距；
      点击按钮切换 2/3/4 列与 12/24 间距，格子自动重排。验证网格列数与间距。
    </p>
  </div>
</template>

<style scoped>
.cell { height: 44px; display: flex; align-items: center; justify-content: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
</style>