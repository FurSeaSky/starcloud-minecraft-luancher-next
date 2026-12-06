<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsText, LsToastStack } from '@/components'
import type { LsToastItem } from '@/components'

const items = ref<LsToastItem[]>([])
let seq = 0

function push(type: LsToastItem['type']) {
  seq += 1
  items.value.push({
    id: seq,
    type,
    content: type === 'success' ? '分区校验通过' : type === 'warning' ? '设备电量低于 20%' : type === 'error' ? '刷入失败：哈希不匹配' : '正在连接设备…',
  })
}
function close(id: string | number) {
  items.value = items.value.filter(it => it.id !== id)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">多提示堆叠</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="push('success')">成功</LsButton>
      <LsButton variant="second" @click="push('warning')">警告</LsButton>
      <LsButton variant="primary" @click="push('error')">错误</LsButton>
      <LsButton variant="ghost" @click="push('info')">信息</LsButton>
    </div>

    <div class="sec-state">
      <LsToastStack :items="items" @close="close" />
    </div>

    <p class="sec-note">
      目标期望效果：多条消息按时间顺序垂直叠放，每条左侧以色条区分类型（绿/橙/红/蓝），
      右侧 × 可单独关闭。连续点击多个按钮即可验证「堆叠」效果，顶部保留旧消息、底部追加新消息。
    </p>
  </div>
</template>