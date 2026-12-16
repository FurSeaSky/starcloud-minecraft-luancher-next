<script setup lang="ts">
import { LsChangelog, LsText } from '@/components'

const entries = [
  { version: 'v1.2.0', date: '2026-12-05', notes: ['新增全屏演示', '优化启动速度', '修复若干崩溃问题'] },
  { version: 'v1.1.0', date: '2026-11-20', notes: ['新增拖拽排序', '改进无障碍支持'] },
  { version: 'v1.0.0', date: '2026-11-01', notes: ['首个正式版本发布'] },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">更新日志</LsText>
    <div class="sec-state">
      <LsChangelog :entries="entries" />
    </div>

    <p class="sec-note">
      目标期望效果：按版本倒序展示更新日志——版本号加粗 + 日期灰色 + 要点列表；
      验证更新日志排版。
    </p>
  </div>
</template>