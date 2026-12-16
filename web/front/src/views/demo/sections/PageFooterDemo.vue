<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsPageFooter, LsText } from '@/components'

const sticky = ref(false)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">页脚操作栏</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="sticky = !sticky">sticky：{{ sticky ? '开' : '关' }}</LsButton>
    </div>

    <div class="sec-state">
      <LsPageFooter :sticky="sticky">
        <LsButton variant="ghost" size="sm">取消</LsButton>
        <LsButton variant="primary" size="sm">保存</LsButton>
      </LsPageFooter>
    </div>

    <p class="sec-note">
      目标期望效果：右对齐的操作栏（顶部有分隔线）；sticky 开启时吸底固定并带背景；
      用于表单/详情页底部保存、取消。验证页脚与吸底。
    </p>
  </div>
</template>