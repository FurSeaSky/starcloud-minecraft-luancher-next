<script setup lang="ts">
import { LsFullscreen, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">全屏</LsText>
    <div class="sec-state">
      <LsFullscreen>
        <template #default="{ isFullscreen, toggle }">
          <div class="box">
            <p style="margin: 0 0 10px; font-size: 14px; font-weight: 700">当前：{{ isFullscreen ? '全屏中' : '非全屏' }}</p>
            <button class="btn" type="button" @click="toggle">{{ isFullscreen ? '退出全屏' : '进入全屏' }}</button>
          </div>
        </template>
      </LsFullscreen>
    </div>

    <p class="sec-note">
      目标期望效果：点击按钮调用浏览器 Fullscreen API 让容器占满屏幕（:fullscreen 铺满并允许滚动）；
      按 Esc 或再次点击退出，isFullscreen 实时反映状态。验证全屏容器。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 20px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; }
.btn { padding: 8px 14px; font-family: inherit; font-size: 13px; color: var(--side, var(--core)); background: #fff; border: none; border-radius: 4px; cursor: pointer; }
</style>