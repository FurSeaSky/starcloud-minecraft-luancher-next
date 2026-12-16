<script setup lang="ts">
import { LsButton, LsText, LsVisuallyHidden } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">视觉隐藏</LsText>
    <div class="sec-row">
      <LsButton variant="primary">
        <span aria-hidden="true">🔍</span>
        <LsVisuallyHidden>搜索</LsVisuallyHidden>
      </LsButton>
    </div>

    <p class="sec-note">
      目标期望效果：「搜索」文字被 1px 裁剪移出屏幕（正常视觉不可见，仅图标可见），但读屏软件能读出；
      用于图标按钮的无障碍文本。可用读屏或检查元素验证 aria-hidden 与隐藏文本。
    </p>
  </div>
</template>