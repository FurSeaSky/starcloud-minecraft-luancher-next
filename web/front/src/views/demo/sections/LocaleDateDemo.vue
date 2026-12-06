<script setup lang="ts">
import { LsLocaleDate, LsText } from '@/components'

const d = new Date('2026-12-05T10:30:00')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">本地化日期</LsText>
    <div class="sec-state">
      <div class="row">zh-CN：<LsLocaleDate :value="d" locale="zh-CN" :options="{ dateStyle: 'full', timeStyle: 'short' }" /></div>
      <div class="row">en-US：<LsLocaleDate :value="d" locale="en-US" :options="{ dateStyle: 'full', timeStyle: 'short' }" /></div>
      <div class="row">ja-JP：<LsLocaleDate :value="d" locale="ja-JP" :options="{ dateStyle: 'full', timeStyle: 'short' }" /></div>
    </div>

    <p class="sec-note">
      目标期望效果：同一时间戳按不同 locale 格式化为本地化日期（zh-CN/en-US/ja-JP 呈现不同格式）；
      验证 Intl.DateTimeFormat 本地化。
    </p>
  </div>
</template>

<style scoped>
.row { padding: 8px 12px; margin-bottom: 6px; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>