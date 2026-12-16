<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsDirectionProvider, LsText } from '@/components'

const dir = ref<'ltr' | 'rtl'>('ltr')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">方向上下文</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="dir = 'ltr'">LTR</LsButton>
      <LsButton size="sm" variant="second" @click="dir = 'rtl'">RTL</LsButton>
    </div>

    <div class="sec-state">
      <LsDirectionProvider :dir="dir">
        <div class="row">
          <span>← 返回</span>
          <span style="margin: 0 8px">|</span>
          <span>提交 →</span>
        </div>
      </LsDirectionProvider>
    </div>

    <p class="sec-note">
      目标期望效果：设置 dir 后容器内布局方向切换，RTL 时内容从右向左排列（箭头与文字顺序反转）；
      用于阿拉伯语/希伯来语等从右到左语言。验证方向上下文。
    </p>
  </div>
</template>

<style scoped>
.row { display: flex; align-items: center; padding: 14px 16px; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>