<script setup lang="ts">
import { LsAriaLabel, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">语义标签</LsText>
    <div class="sec-state">
      <LsAriaLabel label="关闭当前窗口" role="button" tabindex="0">
        <span class="chip">×（对读屏显示为「关闭当前窗口」按钮）</span>
      </LsAriaLabel>
    </div>

    <p class="sec-note">
      目标期望效果：为元素补充 aria-label 与 role，使读屏软件读到语义化的「关闭当前窗口 按钮」；
      检查元素可看到 aria-label / role 属性。验证语义标签封装。
    </p>
  </div>
</template>

<style scoped>
.chip { display: inline-block; padding: 10px 18px; color: var(--text); background: var(--bg-deep); border-radius: 4px; font-size: 13px; }
</style>