<script setup lang="ts">
import { LsText } from '@/components'
</script>

<template>
  <div class="sec sec-col" style="align-items: stretch">
    <div class="sec-mt">
      <LsText variant="label">Label · 眉标</LsText>
      <LsText variant="h1">标题一 H1 · 荧石</LsText>
      <LsText variant="h2">标题二 H2 · 双侧状态模型</LsText>
      <LsText variant="h3">H3 · 小节眉题</LsText>
      <LsText variant="body">
        正文 Body：荧石提供透明、轻量、可靠的工具包。文字组件把设计系统的排版层级组件化，文案由使用方注入。
      </LsText>
    </div>

    <LsText variant="h3">数字</LsText>
    <div class="sec-row" style="gap: 44px">
      <div>
        <LsText variant="stat-gold">1,024</LsText>
        <LsText variant="label">stat-gold</LsText>
      </div>
      <div>
        <LsText variant="stat">256</LsText>
        <LsText variant="label">stat</LsText>
      </div>
    </div>
  </div>
</template>
