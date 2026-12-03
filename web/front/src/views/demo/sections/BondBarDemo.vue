<script setup lang="ts">
import { LsBondBar, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">标准关系色带</LsText>
    <LsBondBar />
    <p class="sec-note">「倾诉 → · → 包容」的连续光谱；表面带呼吸动效，暗色下更紧、更浅。</p>

    <LsText variant="h3">变体</LsText>
    <LsBondBar :height="'20px'" :markers="false" />
    <LsBondBar :height="'52px'">
      <template #caption>
        <p class="sec-note">自定义高度 + 自定义刻度槽位：</p>
      </template>
    </LsBondBar>
  </div>
</template>
