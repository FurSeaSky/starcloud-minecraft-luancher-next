<script setup lang="ts">
import { LsLayout, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">整体布局</LsText>
    <div class="sec-state" style="height: 260px;">
      <LsLayout has-header has-sidebar sidebar-width="180px">
        <template #header>
          <div style="padding: 12px 16px; font-size: 13px; color: var(--heading);">顶栏</div>
        </template>
        <template #sidebar>
          <div style="padding: 12px; font-size: 12.5px; color: var(--muted)">侧栏 180px</div>
        </template>
        <div style="padding: 16px; font-size: 13px; color: var(--text)">主内容区（自动撑满剩余空间）</div>
      </LsLayout>
    </div>

    <p class="sec-note">
      目标期望效果：头 + 侧栏 + 主内容三段式布局，侧栏固定宽度、主区 flex:1 自适应；
      用于应用整体框架。验证三段布局。
    </p>
  </div>
</template>