<script setup lang="ts">
import { ref } from 'vue'
import { LsBannerAlert, LsText } from '@/components'

const closed = ref<Record<string, boolean>>({})
</script>

<template>
  <div class="sec">
    <LsText variant="h3">全局告警条</LsText>
    <div class="sec-col">
      <LsBannerAlert v-if="!closed.info" type="info" closable @close="closed.info = true">系统将于今晚 22:00 进行维护。</LsBannerAlert>
      <LsBannerAlert v-if="!closed.warning" type="warning" closable @close="closed.warning = true">服务器负载较高，操作可能延迟。</LsBannerAlert>
      <LsBannerAlert v-if="!closed.error" type="error" closable @close="closed.error = true">与设备连接已中断，请重新插拔。</LsBannerAlert>
    </div>

    <p class="sec-note">
      目标期望效果：占满整行宽度的通栏告警条，白字 + 纯色底（蓝/橙/红），用于全局公告；
      右侧 × 可关闭。与「行内警告条」的区别在于更醒目、无圆角留白、适合置顶使用。
    </p>
  </div>
</template>