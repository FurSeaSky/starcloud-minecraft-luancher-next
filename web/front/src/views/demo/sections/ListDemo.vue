<script setup lang="ts">
import { LsBadge, LsList, LsText } from '@/components'
import type { LsListItem } from '@/components'

const items: LsListItem[] = [
  { key: 1, title: '备份基带', desc: '刷机前先备份基带与分区' },
  { key: 2, title: '解锁 Bootloader', desc: '需要等待 7 天冷却期', disabled: true },
  { key: 3, title: '刷入 Rec', desc: '第三方 Recovery' },
  { key: 4, title: '校验哈希', desc: 'MD5 / SHA-256 双校验' },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">展示型列表</LsText>
    <LsList :items="items">
      <template #right="{ item }">
        <LsBadge v-if="item.disabled" variant="warning">等待</LsBadge>
        <LsBadge v-else-if="item.key === 1" variant="info">第 1 步</LsBadge>
        <LsBadge v-else variant="ghost">第 {{ item.key }} 步</LsBadge>
      </template>
    </LsList>

    <LsText variant="h3">斑马纹</LsText>
    <LsList :items="items.slice(0, 3)" striped />
  </div>
</template>
