<script setup lang="ts">
import { LsScrollbar, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">滚动区域</LsText>
    <div class="sec-state">
      <LsScrollbar :max-height="'160px'">
        <div v-for="i in 20" :key="i" class="row">第 {{ i }} 行内容</div>
      </LsScrollbar>
    </div>

    <p class="sec-note">
      目标期望效果：固定 maxHeight 的滚动区域，超出部分出现自定义细滚动条（8px、圆角、悬停加深）；
      上下滚动可浏览 20 行内容。验证自定义滚动条样式。
    </p>
  </div>
</template>

<style scoped>
.row { padding: 8px 12px; margin-bottom: 6px; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>