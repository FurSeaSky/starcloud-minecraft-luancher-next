<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsMenuOverlay, LsText } from '@/components'
import type { LsMenuOverlayItem } from '@/components'

const open = ref(false)
const last = ref('')
const items: LsMenuOverlayItem[] = [
  { key: 'flash', label: '刷入固件', icon: '⚡' },
  { key: 'backup', label: '备份分区', icon: '💾' },
  { key: 'wipe', label: '清除数据', icon: '🧹', danger: true },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">底部菜单</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = true">打开菜单</LsButton>
    </div>
    <p class="sec-note">已选择：{{ last || '—' }}</p>

    <LsMenuOverlay
      v-model:open="open"
      title="选择操作"
      :items="items"
      @select="last = String($event)"
    />

    <p class="sec-note">
      目标期望效果：点击「打开菜单」从底部滑出带圆角的菜单面板（移动端风格），含标题、图标、危险项红色标注；
      点击某项回传 select 并关闭，点「取消」或遮罩关闭。验证 update:open 双向绑定。
    </p>
  </div>
</template>