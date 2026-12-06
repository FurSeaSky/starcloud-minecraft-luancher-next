<script setup lang="ts">
import { LsSidePanel, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">侧边面板</LsText>
    <div class="sec-row" style="align-items: stretch;">
      <LsSidePanel title="会话列表" width="280px" style="height: 220px;">
        <template #title>
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <h4 class="ls-sp__title">会话列表</h4>
            <span style="font-size: 12px; color: var(--muted)">3 个会话</span>
          </div>
        </template>
        <ul style="margin: 0; padding: 0; list-style: none; display: grid; gap: 6px;">
          <li style="padding: 8px 10px; border-radius: 4px; background: var(--bg-deep);">刷机任务 #1024</li>
          <li style="padding: 8px 10px; border-radius: 4px; background: var(--bg-deep);">备份任务 #1023</li>
          <li style="padding: 8px 10px; border-radius: 4px; background: var(--bg-deep);">日志导出 #1022</li>
        </ul>
      </LsSidePanel>
    </div>

    <p class="sec-note">
      目标期望效果：带标题栏与滚动正文的侧栏容器，默认带右边框分隔；title 插槽可自定义头部（如加计数）；
      用于会话/导航侧栏。验证 title 插槽与容器布局。
    </p>
  </div>
</template>