<script setup lang="ts">
import { ref } from 'vue'
import { LsNotification, LsText } from '@/components'

const closed = ref<Record<string, boolean>>({})
</script>

<template>
  <div class="sec">
    <LsText variant="h3">角落通知</LsText>
    <div class="sec-col">
      <LsNotification
        v-if="!closed.a"
        title="刷机完成"
        content="系统镜像已成功写入，耗时 3 分 12 秒。"
        time="刚刚"
        unread
        closable
        @close="closed.a = true"
      />
      <LsNotification
        v-if="!closed.b"
        title="版本更新"
        content="v2.4.1 已发布，包含安全补丁。"
        time="10 分钟前"
        icon="⬆️"
        closable
        @close="closed.b = true"
      />
      <LsNotification
        v-if="!closed.c"
        title="设备断开"
        content="USB 连接已断开，请检查线缆。"
        time="1 小时前"
        icon="🔌"
        @click="closed.c = true"
      />
    </div>

    <p class="sec-note">
      目标期望效果：单条通知卡片，含图标、标题、正文与时间；未读态有背景高亮，hover 边框高亮；
      closable 时右侧 × 可关闭。第三条约定了点击卡片即关闭，演示 click 事件。
    </p>
  </div>
</template>