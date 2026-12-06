<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsPromptDialog, LsText } from '@/components'

const open = ref(false)
const name = ref('')
const result = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">输入确认框</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = true">重命名分区</LsButton>
    </div>
    <p class="sec-note">已确认输入：{{ result || '—' }}</p>

    <LsPromptDialog
      v-model:open="open"
      v-model="name"
      title="分区命名"
      placeholder="请输入新名称"
      confirm-label="确定"
      cancel-label="取消"
      @confirm="result = $event"
    />

    <p class="sec-note">
      目标期望效果：居中模态 + 单行输入框，回车或「确定」提交并回传文本；遮罩点击/「取消」关闭。
      提交值实时回显在「已确认输入」，验证双向绑定 v-model 与 confirm 回调。
    </p>
  </div>
</template>