<script setup lang="ts">
import { ref } from 'vue'
import { LsFeedbackForm, LsText } from '@/components'

const result = ref('')
function submit(payload: { rating: number; comment: string }) {
  result.value = `评分 ${payload.rating} 星${payload.comment ? '，留言：' + payload.comment : ''}`
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">反馈表单</LsText>
    <div class="sec-state">
      <LsFeedbackForm title="对本次刷机体验的评价" submit-label="提交反馈" :max-rating="5" @submit="submit" />
    </div>
    <p class="sec-note">已提交：{{ result || '—' }}</p>

    <p class="sec-note">
      目标期望效果：点选星星（1–5）打分，下方文本框填写建议，点击「提交反馈」触发 submit 事件，
      携带 { rating, comment } 并回显在上方。验证评分交互与表单提交载荷。
    </p>
  </div>
</template>