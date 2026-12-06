<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsOverlay, LsText } from '@/components'

const visible = ref(false)
const blur = ref(false)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">遮罩层</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="visible = !visible">切换遮罩</LsButton>
      <LsButton variant="second" size="sm" @click="blur = !blur">blur：{{ blur ? '开' : '关' }}</LsButton>
    </div>

    <div class="sec-state" style="position: relative;">
      <div class="box">被遮罩的内容（遮罩开启时上方变暗）</div>
      <LsOverlay :visible="visible" :blur="blur" :z-index="10" style="position: absolute;" />
    </div>

    <p class="sec-note">
      目标期望效果：全屏半透明遮罩覆盖页面；blur 开启时对底层加毛玻璃模糊；
      这里将遮罩定位到容器内演示。验证遮罩显隐与模糊。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>