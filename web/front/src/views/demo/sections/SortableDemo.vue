<script setup lang="ts">
import { ref } from 'vue'
import { LsSortable, LsText } from '@/components'
import type { LsSortableItem } from '@/components'

const items = ref<LsSortableItem[]>([
  { id: 1, label: '刷机' },
  { id: 2, label: '备份' },
  { id: 3, label: '分区管理' },
  { id: 4, label: '日志导出' },
])
</script>

<template>
  <div class="sec">
    <LsText variant="h3">拖拽排序</LsText>
    <div class="sec-state">
      <LsSortable v-model:items="items" />
    </div>
    <p class="sec-note">顺序：{{ items.map(i => i.label).join(' → ') }}</p>

    <p class="sec-note">
      目标期望效果：拖动列表项上下调整顺序（HTML5 拖拽，⠿ 为拖拽手柄），松开后 update:items 回传新顺序并实时显示；
      验证拖拽排序联动。
    </p>
  </div>
</template>