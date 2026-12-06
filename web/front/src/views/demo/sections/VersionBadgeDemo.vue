<script setup lang="ts">
import { LsText, LsVersionBadge } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">版本标记</LsText>
    <div class="sec-state">
      <div class="row">
        <LsVersionBadge label="启动器" version="v1.2.3" />
        <LsVersionBadge label="核心" version="v0.9.0-beta" />
        <LsVersionBadge version="v2.0.0" />
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：展示「标签 + 等宽字体版本号」的组合标记，label 为空时仅显示版本号；
      用于页脚/关于页的版本标识。验证版本标记样式。
    </p>
  </div>
</template>

<style scoped>
.row { display: flex; flex-wrap: wrap; gap: 16px; align-items: center; padding: 16px; background: var(--bg-deep); border-radius: 4px; }
</style>