<script setup lang="ts">
import { LsPanel, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">面板容器</LsText>
    <div class="sec-state">
      <LsPanel title="面板标题">
        <template #header>
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <h4 style="margin: 0; font-size: 14px; color: var(--heading)">自定义头部</h4>
            <span style="font-size: 12px; color: var(--muted)">操作区</span>
          </div>
        </template>
        <p style="margin: 0; font-size: 13px; color: var(--text)">面板正文内容，带边框与圆角。</p>
      </LsPanel>
    </div>

    <p class="sec-note">
      目标期望效果：带标题栏（可 header 插槽自定义）与正文的卡片式面板，头/体由分隔线分开；
      验证面板容器结构与插槽。
    </p>
  </div>
</template>