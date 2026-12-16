<script setup lang="ts">
import { ref } from 'vue'
import { LsActionSheet, LsButton, LsText } from '@/components'
import type { LsActionItem } from '@/components'

const open = ref(false)
const last = ref('')
const items: LsActionItem[] = [
  { key: 'share', label: '分享', icon: '📤' },
  { key: 'copy', label: '复制', icon: '📋' },
  { key: 'rename', label: '重命名', icon: '✏️' },
  { key: 'delete', label: '删除', icon: '🗑️', danger: true },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">动作面板</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = true">打开面板</LsButton>
    </div>
    <p class="sec-note">已选择：{{ last || '—' }}</p>

    <LsActionSheet
      v-model:open="open"
      title="更多操作"
      :items="items"
      @select="last = String($event)"
    />

    <p class="sec-note">
      目标期望效果：点击「打开面板」底部弹出 4 列网格动作面板，每项带图标 + 标签，危险项「删除」红色；
      点击项回传 select 并关闭，「取消」/遮罩关闭。验证网格布局与危险项语义。
    </p>
  </div>
</template>