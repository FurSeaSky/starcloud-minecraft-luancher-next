<script setup lang="ts">
import { LsCenter, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">居中容器</LsText>
    <div class="sec-state">
      <LsCenter style="height: 120px; border: 1px dashed var(--border); border-radius: 4px;">
        <div class="box">水平垂直居中</div>
      </LsCenter>
      <div style="margin-top: 8px">
        <LsCenter inline style="height: 60px; border: 1px dashed var(--border); border-radius: 4px; padding: 0 12px;">
          <span>inline 行内居中</span>
        </LsCenter>
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：块级或行内（inline）元素在容器内水平垂直居中；块级占满宽度，行内仅包裹内容。
      验证居中容器两种模式。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 10px 18px; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
</style>