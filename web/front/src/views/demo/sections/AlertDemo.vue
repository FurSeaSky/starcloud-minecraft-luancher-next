<script setup lang="ts">
import { ref } from 'vue'
import { LsAlert, LsText } from '@/components'

const closed = ref<Record<string, boolean>>({})
</script>

<template>
  <div class="sec">
    <LsText variant="h3">行内警告条</LsText>
    <div class="sec-col">
      <LsAlert v-if="!closed.info" type="info" title="提示" closable @close="closed.info = true">已检测到新的固件版本 v2.4.1。</LsAlert>
      <LsAlert v-if="!closed.success" type="success" title="成功" closable @close="closed.success = true">备份已保存到本地存储。</LsAlert>
      <LsAlert v-if="!closed.warning" type="warning" title="警告" closable @close="closed.warning = true">剩余磁盘空间不足 1GB。</LsAlert>
      <LsAlert v-if="!closed.error" type="error" title="错误" closable @close="closed.error = true">基带校验失败，请重试。</LsAlert>
    </div>

    <p class="sec-note">
      目标期望效果：四种语义色（蓝/绿/橙/红）的成对内联提示，带标题与正文；右侧 × 可关闭，
      关闭后该条消失（可刷新恢复）。颜色随主题亮暗保持可读。
    </p>
  </div>
</template>