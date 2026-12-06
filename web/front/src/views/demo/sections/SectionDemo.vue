<script setup lang="ts">
import { LsSection, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">区块容器</LsText>
    <div class="sec-state">
      <LsSection title="设备信息" desc="当前连接的设备概览">
        <div class="box">区块正文内容</div>
      </LsSection>
    </div>

    <p class="sec-note">
      目标期望效果：带标题 + 描述的语义化 section 容器，标题/描述/正文垂直排布；header 插槽可自定义。
      验证区块容器的头部与正文结构。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 12px; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>