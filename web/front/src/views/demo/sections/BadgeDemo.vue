<script setup lang="ts">
import { LsBadge, LsState, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">四态与侧别</LsText>
    <div class="sec-row">
      <LsBadge variant="success" dot>成功</LsBadge>
      <LsBadge variant="warning" dot>警告</LsBadge>
      <LsBadge variant="error" dot>错误</LsBadge>
      <LsBadge variant="info" dot>信息</LsBadge>
      <LsBadge variant="gold">金色</LsBadge>
      <LsBadge variant="ghost">幽灵</LsBadge>
    </div>

    <LsText variant="h3">双侧对照（side 徽章）</LsText>
    <div class="sec-duo">
      <LsState side="speak" class="sec-state">
        <LsText variant="label">倾诉 · speak</LsText>
        <div class="sec-row">
          <LsBadge variant="side">side</LsBadge>
          <LsBadge variant="ghost">ghost</LsBadge>
        </div>
      </LsState>
      <LsState side="hold" class="sec-state">
        <LsText variant="label">包容 · hold</LsText>
        <div class="sec-row">
          <LsBadge variant="side">side</LsBadge>
          <LsBadge variant="ghost">ghost</LsBadge>
        </div>
      </LsState>
    </div>
  </div>
</template>
