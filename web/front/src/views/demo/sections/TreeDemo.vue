<script setup lang="ts">
import { ref } from 'vue'
import { LsText, LsTree } from '@/components'
import type { LsTreeNode } from '@/components'

const selected = ref<string | null>('ls-button')

const data: LsTreeNode[] = [
  {
    key: 'base',
    label: 'base 基础',
    children: [
      { key: 'ls-button', label: 'LsButton' },
      { key: 'ls-card', label: 'LsCard' },
      { key: 'ls-badge', label: 'LsBadge', disabled: true },
    ],
  },
  {
    key: 'nav',
    label: 'navigation 导航',
    children: [
      { key: 'ls-nav-bar', label: 'LsNavBar' },
      {
        key: 'nav-float',
        label: '悬浮形态',
        children: [
          { key: 'ls-capsule-nav', label: 'LsCapsuleNav' },
          { key: 'ls-dynamic-island-nav', label: 'LsDynamicIslandNav' },
        ],
      },
    ],
  },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">三级树 + 单选</LsText>
    <LsTree
      v-model:selected-key="selected"
      :data="data"
      :default-expanded-keys="['base', 'nav']"
      style="max-width: 360px"
    />
    <p class="sec-note">选中节点：{{ selected ?? '（无）' }}；带子节点的行点击为展开/收起，叶子行点击为选中。</p>
  </div>
</template>
