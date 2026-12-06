<script setup lang="ts">
import { LsButton, LsEmptyState, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">空状态</LsText>
    <div class="sec-state">
      <LsEmptyState icon="📭" title="暂无设备" desc="连接一台设备后，此处将显示其分区信息。">
        <LsButton size="sm">去连接设备</LsButton>
      </LsEmptyState>
    </div>

    <p class="sec-note">
      目标期望效果：居中的空态插画（emoji）+ 标题 + 描述 + 行动按钮（默认插槽）。
      用于列表/页面无数据时的引导，CTA 按钮可点击但无实际跳转。
    </p>
  </div>
</template>