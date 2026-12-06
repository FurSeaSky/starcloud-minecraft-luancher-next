<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsSplitPane, LsText } from '@/components'

const direction = ref<'horizontal' | 'vertical'>('horizontal')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">可拖拽分栏</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="direction = 'horizontal'">水平分栏</LsButton>
      <LsButton size="sm" variant="second" @click="direction = 'vertical'">垂直分栏</LsButton>
    </div>

    <div class="sec-state" style="height: 220px;">
      <LsSplitPane :direction="direction" :initial="50" :min="15">
        <template #first><div class="pane">第一栏</div></template>
        <template #second><div class="pane pane--alt">第二栏</div></template>
      </LsSplitPane>
    </div>

    <p class="sec-note">
      目标期望效果：拖动中间分隔条调整两栏比例（受 min 约束），水平为左右、垂直为上下；
      切换方向后分隔条光标相应变化。验证拖拽分栏。
    </p>
  </div>
</template>

<style scoped>
.pane { height: 100%; display: flex; align-items: center; justify-content: center; color: #fff; background: var(--side, var(--core)); font-size: 13px; }
.pane--alt { background: var(--muted); }
</style>