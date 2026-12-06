<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsDropdown, LsText } from '@/components'
import type { LsDropdownItem } from '@/components'

const items: LsDropdownItem[] = [
  { key: 'flash', label: '刷入固件' },
  { key: 'backup', label: '备份分区' },
  { key: 'divider', label: '', divider: true },
  { key: 'disabled', label: '恢复出厂（禁用）', disabled: true },
  { key: 'delete', label: '删除设备' },
]
const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">下拉菜单</LsText>
    <div class="sec-row">
      <LsDropdown :items="items" placement="bottom-start" @select="last = $event as string">
        <template #trigger>
          <LsButton variant="primary">操作设备</LsButton>
        </template>
      </LsDropdown>
    </div>
    <p class="sec-note">已选择：{{ last || '—' }}</p>

    <p class="sec-note">
      目标期望效果：点击「操作设备」展开菜单，含分隔线、禁用项（置灰不可点）、普通项；点击某项关闭菜单并回显 key；
      点击页面其他区域也自动关闭。验证 select 事件与外部点击关闭。
    </p>
  </div>
</template>