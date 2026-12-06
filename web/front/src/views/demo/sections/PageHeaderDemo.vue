<script setup lang="ts">
import { LsButton, LsPageHeader, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">页头</LsText>
    <div class="sec-state">
      <LsPageHeader title="设备管理" subtitle="共 3 台在线设备">
        <template #actions>
          <LsButton variant="second" size="sm">导入</LsButton>
          <LsButton variant="primary" size="sm">添加设备</LsButton>
        </template>
      </LsPageHeader>
    </div>

    <p class="sec-note">
      目标期望效果：左标题 + 右操作区（actions 插槽）的页头，标题大字号、副标题灰色；
      操作按钮水平排列。验证页头结构。
    </p>
  </div>
</template>