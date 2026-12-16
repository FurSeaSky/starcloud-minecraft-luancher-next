<script setup lang="ts">
import { LsButton, LsState, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">变体</LsText>
    <div class="sec-row">
      <LsButton variant="primary">主要按钮</LsButton>
      <LsButton variant="second">次要按钮</LsButton>
      <LsButton variant="ghost">幽灵按钮</LsButton>
      <LsButton variant="primary" disabled>禁用</LsButton>
    </div>

    <LsText variant="h3">尺寸</LsText>
    <div class="sec-row">
      <LsButton size="sm">小号 sm</LsButton>
      <LsButton size="md">中号 md</LsButton>
      <LsButton size="md" block style="max-width: 320px">通栏 block</LsButton>
    </div>

    <LsText variant="h3">双侧对照</LsText>
    <div class="sec-duo">
      <LsState side="speak" class="sec-state">
        <LsText variant="label">倾诉 · speak</LsText>
        <div class="sec-row">
          <LsButton variant="primary">主要</LsButton>
          <LsButton variant="second">次要</LsButton>
        </div>
      </LsState>
      <LsState side="hold" class="sec-state">
        <LsText variant="label">包容 · hold</LsText>
        <div class="sec-row">
          <LsButton variant="primary">主要</LsButton>
          <LsButton variant="second">次要</LsButton>
        </div>
      </LsState>
    </div>
  </div>
</template>
