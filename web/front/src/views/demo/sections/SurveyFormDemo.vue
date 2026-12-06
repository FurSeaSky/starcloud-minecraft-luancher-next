<script setup lang="ts">
import { ref } from 'vue'
import { LsSurveyForm, LsText } from '@/components'
import type { LsSurveyQuestion } from '@/components'

const result = ref('')
const questions: LsSurveyQuestion[] = [
  { id: 'q1', title: '您使用本工具多久了？', options: ['不到 1 个月', '1–6 个月', '6 个月以上'] },
  { id: 'q2', title: '您最常用的功能是？', options: ['刷机', '备份', '分区管理'] },
]
function submit(answers: Record<string | number, string>) {
  result.value = JSON.stringify(answers)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">问卷表单</LsText>
    <div class="sec-state">
      <LsSurveyForm :questions="questions" submit-label="提交问卷" @submit="submit" />
    </div>
    <p class="sec-note">已提交答案：{{ result || '—' }}</p>

    <p class="sec-note">
      目标期望效果：多道单选题（radio），全部作答前「提交问卷」置灰禁用；全部选完后可提交，
      以 { 问题 id: 选项 } 对象回传并回显。验证必答校验与提交载荷。
    </p>
  </div>
</template>