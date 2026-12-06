<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsConfirm, LsText } from '@/components'

const basic = ref(false)
const danger = ref(false)
const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">二次确认弹窗</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="basic = true">普通确认</LsButton>
      <LsButton variant="ghost" @click="danger = true">危险操作</LsButton>
    </div>
    <p class="sec-note">最近一次操作：{{ last || '—' }}</p>

    <LsConfirm
      v-model:open="basic"
      title="删除分区"
      message="确定要删除 boot 分区吗？此操作不可恢复。"
      confirm-label="删除"
      cancel-label="取消"
      @confirm="last = '已确认删除'"
      @cancel="last = '已取消'"
    />

    <LsConfirm
      v-model:open="danger"
      title="格式化设备"
      message="即将清空设备全部数据，请务必确认已备份。"
      confirm-label="格式化"
      cancel-label="取消"
      danger
      @confirm="last = '已确认格式化'"
      @cancel="last = '已取消'"
    />

    <p class="sec-note">
      目标期望效果：居中模态二次确认，遮罩点击或「取消」关闭；「确认」触发 confirm 事件并关闭；
      danger 模式确认按钮变红。事件结果实时回显在「最近一次操作」。
    </p>
  </div>
</template>