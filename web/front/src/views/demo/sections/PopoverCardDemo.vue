<script setup lang="ts">
import { LsText, LsPopoverCard } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">浮层卡片</LsText>
    <div class="sec-row">
      <LsPopoverCard title="v2.4.1 更新说明" width="280px">
        <template #trigger>
          <span style="text-decoration: underline; cursor: pointer">悬停查看更新说明</span>
        </template>
        <div>本次更新包含：安全补丁、分区管理优化、多设备连接支持，以及若干稳定性修复。</div>
      </LsPopoverCard>
    </div>

    <p class="sec-note">
      目标期望效果：悬停触发器时，在其下方浮现带标题 + 富文本正文的卡片，鼠标移入卡片仍可停留（pointer-events 自动恢复）；
      移出后淡出隐藏。验证富内容浮层的 hover 交互。
    </p>
  </div>
</template>