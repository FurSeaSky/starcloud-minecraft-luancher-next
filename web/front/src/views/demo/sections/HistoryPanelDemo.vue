<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsHistoryPanel, LsText } from '@/components'
import type { LsHistoryItem } from '@/components'

const items = ref<LsHistoryItem[]>([
  { id: 1, label: '主界面配置', time: '10:30' },
  { id: 2, label: '存档 · 世界 A', time: '09:12' },
  { id: 3, label: '设置快照', time: '昨天' },
])
const restored = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">历史面板</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="items = []">清空记录</LsButton>
    </div>

    <div class="sec-state">
      <LsHistoryPanel :items="items" @restore="it => restored = it.label" />
      <p class="out">最近恢复：{{ restored || '—' }}</p>
    </div>

    <p class="sec-note">
      目标期望效果：列表展示历史项（label + time），点击某项触发 restore 事件并显示恢复内容；
      空列表显示「暂无记录」，清空后可见。验证历史记录面板。
    </p>
  </div>
</template>

<style scoped>
.out { margin: 10px 0 0; font-size: 13px; color: var(--text); }
</style>