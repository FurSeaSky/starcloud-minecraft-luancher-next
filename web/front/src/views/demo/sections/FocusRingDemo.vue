<script setup lang="ts">
import { LsFocusRing, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">焦点环</LsText>
    <div class="sec-row">
      <LsFocusRing><span class="chip">用 Tab 键聚焦我</span></LsFocusRing>
      <LsFocusRing><span class="chip">再按 Tab 切换</span></LsFocusRing>
    </div>

    <p class="sec-note">
      目标期望效果：用键盘 Tab 聚焦元素时（focus-visible），出现主题色焦点环（2px box-shadow）；
      鼠标点击通常不触发焦点环，仅键盘导航触发。验证焦点可见性。
    </p>
  </div>
</template>

<style scoped>
.chip { display: inline-block; padding: 10px 18px; color: var(--text); background: var(--bg-deep); border-radius: 4px; font-size: 13px; }
</style>