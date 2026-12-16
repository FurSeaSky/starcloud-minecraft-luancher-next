<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsDock, LsText } from '@/components'
import type { LsDockItem } from '@/components'

const items: LsDockItem[] = [
  { key: 'home', icon: '🏠', label: '主页' },
  { key: 'flash', icon: '⚡', label: '刷机', badge: 3 },
  { key: 'backup', icon: '💾', label: '备份' },
  { key: 'gear', icon: '⚙️', label: '设置' },
]
const active = ref<string | number | null>('home')
const position = ref<'bottom' | 'left' | 'right'>('bottom')
const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">停靠栏</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="position = 'bottom'">bottom</LsButton>
      <LsButton size="sm" variant="second" @click="position = 'left'">left</LsButton>
      <LsButton size="sm" variant="second" @click="position = 'right'">right</LsButton>
    </div>

    <div class="sec-state">
      <LsDock :items="items" :active="active" :position="position" @select="active = $event; last = String($event)" />
    </div>
    <p class="sec-note">选中：{{ last || active }}</p>

    <p class="sec-note">
      目标期望效果：图标停靠栏，点击图标高亮为激活态（主题色软底），未读徽标（badge 3）显示在右上角；
      切换 bottom/left/right 改变排列方向。验证 select 与 active 联动。
    </p>
  </div>
</template>