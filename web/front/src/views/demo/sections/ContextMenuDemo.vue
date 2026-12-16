<script setup lang="ts">
import { ref } from 'vue'
import { LsContextMenu, LsText } from '@/components'
import type { LsContextItem } from '@/components'

const items: LsContextItem[] = [
  { key: 'rename', label: '重命名' },
  { key: 'copy', label: '复制路径' },
  { key: 'divider', label: '', divider: true },
  { key: 'disabled', label: '移动（禁用）', disabled: true },
  { key: 'delete', label: '删除' },
]
const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">右键菜单</LsText>
    <div class="sec-state" style="user-select: none; cursor: context-menu;">
      <LsContextMenu :items="items" @select="last = $event as string">
        <p style="margin: 0; padding: 18px; text-align: center; color: var(--muted)">
          在此区域内点击鼠标右键
        </p>
      </LsContextMenu>
    </div>
    <p class="sec-note">已选择：{{ last || '—' }}</p>

    <p class="sec-note">
      目标期望效果：在灰色区域内右键，菜单出现在鼠标位置（Teleport 到 body）；含分隔线、禁用项；
      点击某项回显 key，点击外部关闭。验证右键定位与 select 事件。
    </p>
  </div>
</template>