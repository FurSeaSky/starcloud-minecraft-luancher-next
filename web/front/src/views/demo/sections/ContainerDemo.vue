<script setup lang="ts">
import { LsContainer, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">宽度容器</LsText>
    <div class="sec-state" style="border: 1px dashed var(--border); border-radius: 4px;">
      <LsContainer :max-width="'480px'" :center="true">
        <div class="box">最大宽度 480px，自动左右居中（含 16px 内边距）</div>
      </LsContainer>
    </div>

    <p class="sec-note">
      目标期望效果：内容容器限制 maxWidth 并居中，始终带 16px 左右安全内边距；
      缩放窗口时内容不会超过 480px。验证宽度约束与居中。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 16px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
</style>