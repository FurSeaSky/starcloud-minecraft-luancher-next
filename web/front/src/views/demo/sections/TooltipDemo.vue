<script setup lang="ts">
import { LsText, LsTooltip } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">文字提示</LsText>
    <div class="sec-row">
      <LsTooltip content="上方提示" placement="top"><span>悬停：top</span></LsTooltip>
      <LsTooltip content="下方提示" placement="bottom"><span>悬停：bottom</span></LsTooltip>
      <LsTooltip content="左侧提示" placement="left"><span>悬停：left</span></LsTooltip>
      <LsTooltip content="右侧提示" placement="right"><span>悬停：right</span></LsTooltip>
    </div>

    <p class="sec-note">
      目标期望效果：将鼠标悬停在文字上，四个方位分别浮现深色小气泡提示，移出即隐藏（纯 CSS hover，无 JS）。
      气泡颜色为深底浅字，与当前亮暗主题自动对比。
    </p>
  </div>
</template>