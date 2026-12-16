<script setup lang="ts">
import { ref } from 'vue'
import { LsPopconfirm, LsText } from '@/components'

const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">锚定确认</LsText>
    <div class="sec-row">
      <LsPopconfirm
        title="确定删除该设备？"
        confirm-label="删除"
        cancel-label="取消"
        placement="top"
        @confirm="last = '已删除'"
        @cancel="last = '已取消'"
      >
        <span style="color: #dc2626; cursor: pointer">删除</span>
      </LsPopconfirm>
      <LsPopconfirm
        title="执行此操作？"
        placement="bottom"
        @confirm="last = '已确认'"
        @cancel="last = '已取消'"
      >
        <span style="cursor: pointer; text-decoration: underline">底部弹确认</span>
      </LsPopconfirm>
    </div>
    <p class="sec-note">最近操作：{{ last || '—' }}</p>

    <p class="sec-note">
      目标期望效果：点击触发器，在锚点上方/下方弹出轻量确认气泡（非全屏弹窗），确认/取消均关闭并回传事件；
      top 与 bottom 两种定位可对比。适用于行内删除等轻确认场景。
    </p>
  </div>
</template>