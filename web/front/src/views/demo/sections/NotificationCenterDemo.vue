<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsNotificationCenter, LsText } from '@/components'
import type { LsNotificationItem } from '@/components'

const items = ref<LsNotificationItem[]>([
  { id: 1, title: '刷机完成', content: '镜像写入成功', time: '刚刚', unread: true },
  { id: 2, title: '版本更新', content: 'v2.4.1 已发布', time: '10 分钟前', unread: true },
  { id: 3, title: '备份完成', content: 'EFS 已保存', time: '昨天', unread: false },
])
const clicked = ref('')

function markAllRead() {
  items.value = items.value.map(i => ({ ...i, unread: false }))
}
function onItemClick(it: LsNotificationItem) {
  clicked.value = it.title
  items.value = items.value.map(i => (i.id === it.id ? { ...i, unread: false } : i))
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">通知中心</LsText>
    <div class="sec-row">
      <LsButton variant="ghost" size="sm" @click="markAllRead">全部已读</LsButton>
    </div>
    <p class="sec-note">最近点击：{{ clicked || '—' }}</p>

    <div class="sec-state">
      <LsNotificationCenter :items="items" @item-click="onItemClick" @mark-all-read="markAllRead" />
    </div>

    <p class="sec-note">
      目标期望效果：带「全部已读（未读数）」头部的通知列表，未读项高亮；点击某项将其标记已读并回显标题，
      未读数实时减少到 0 后按钮置灰。验证列表、未读计数与两条事件的联动。
    </p>
  </div>
</template>