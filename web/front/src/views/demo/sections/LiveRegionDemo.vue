<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsLiveRegion, LsText } from '@/components'

const msg = ref('初始状态')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">动态播报</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="msg = '保存成功'">播报成功</LsButton>
      <LsButton variant="second" @click="msg = '加载中，请稍候'">播报加载</LsButton>
    </div>

    <LsLiveRegion :polite="true" :text="msg" />
    <p class="sec-note">当前播报文本（视觉上不可见，仅读屏读出）：{{ msg }}</p>

    <p class="sec-note">
      目标期望效果：更新 text 后，读屏软件会主动播报新内容（aria-live=polite/assertive）；
      视觉上文字被裁剪不可见。用读屏软件验证动态播报。
    </p>
  </div>
</template>