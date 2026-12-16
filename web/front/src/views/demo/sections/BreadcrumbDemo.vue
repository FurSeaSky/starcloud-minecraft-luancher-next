<script setup lang="ts">
import { LsBreadcrumb, LsText } from '@/components'
import type { LsBreadcrumbItem } from '@/components'

const withLinks: LsBreadcrumbItem[] = [
  { label: '首页', to: '/demo' },
  { label: '组件', to: '/demo' },
  { label: '设备详情' },
]

const plain: LsBreadcrumbItem[] = [
  { label: '仓库' },
  { label: '刷机包' },
  { label: 'lineage-21.zip' },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">带链接</LsText>
    <LsBreadcrumb :items="withLinks" />

    <LsText variant="h3">纯文本 + 自定义分隔符</LsText>
    <LsBreadcrumb :items="plain" separator="›" />
  </div>
</template>
