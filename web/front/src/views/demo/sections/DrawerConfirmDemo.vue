<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsDrawerConfirm, LsText } from '@/components'

const open = ref(false)
const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">抽屉确认</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = true">打开抽屉确认</LsButton>
    </div>
    <p class="sec-note">最近一次操作：{{ last || '—' }}</p>

    <LsDrawerConfirm
      v-model:open="open"
      title="恢复出厂设置"
      message="将从底部滑出确认面板，此操作会清除所有用户数据。"
      confirm-label="确认恢复"
      cancel-label="再想想"
      @confirm="last = '已确认恢复'"
      @cancel="last = '已取消'"
    />

    <p class="sec-note">
      目标期望效果：从屏幕底部对齐滑出的确认面板（移动端友好），两个等宽按钮；
      确认/取消均关闭并回传事件，结果回显在「最近一次操作」。与居中 Confirm 形成对比。
    </p>
  </div>
</template>