<script setup lang="ts">
import { LsRevealOnScroll, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">滚动显隐</LsText>
    <div class="sec-state">
      <LsRevealOnScroll :once="true">
        <div class="box">滚动到可视区后淡入上移出现</div>
      </LsRevealOnScroll>
      <LsRevealOnScroll :once="false" style="margin-top: 12px">
        <div class="box box--alt">once=false：滚出后再次隐藏</div>
      </LsRevealOnScroll>
    </div>

    <p class="sec-note">
      目标期望效果：元素进入可视区（阈值 0.15）时淡入 + 上移；once=true 只触发一次，once=false 滚出会再次隐藏；
      在页面滚动中验证显隐。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 8px; font-size: 13px; }
.box--alt { background: #f59e0b; }
</style>