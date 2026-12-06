<script setup lang="ts">
import { LsInspector, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">属性检查器</LsText>
    <div class="sec-row" style="align-items: stretch;">
      <LsInspector title="设备属性" style="width: 320px; height: 220px;">
        <template #actions>
          <span style="cursor: pointer; font-size: 12px; color: var(--side, var(--core))">编辑</span>
        </template>
        <dl style="margin: 0; display: grid; gap: 8px;">
          <div><dt style="color: var(--muted); font-size: 12px;">名称</dt><dd style="margin: 2px 0 0;">Pixel 8 Pro</dd></div>
          <div><dt style="color: var(--muted); font-size: 12px;">状态</dt><dd style="margin: 2px 0 0;">在线</dd></div>
          <div><dt style="color: var(--muted); font-size: 12px;">存储</dt><dd style="margin: 2px 0 0;">128 GB</dd></div>
        </dl>
      </LsInspector>
    </div>

    <p class="sec-note">
      目标期望效果：带标题栏（可放 actions 插槽）与滚动正文的属性面板，结构为头/体分离的卡片容器；
      用于右侧属性检查、详情只读展示。验证插槽与布局容器。
    </p>
  </div>
</template>