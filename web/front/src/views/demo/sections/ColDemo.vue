<script setup lang="ts">
import { LsCol, LsRow, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">栅格列</LsText>
    <div class="sec-state">
      <LsRow :gutter="12">
        <LsCol :span="8" :gutter="12"><div class="cell">span 8</div></LsCol>
        <LsCol :span="16" :gutter="12"><div class="cell">span 16</div></LsCol>
      </LsRow>
    </div>

    <p class="sec-note">
      目标期望效果：单列按 span/24 计算百分比宽度（8→33.3%，16→66.7%），gutter 给列加左右内边距；
      与 LsRow 的负外边距配合实现栅格对齐。验证列宽换算。
    </p>
  </div>
</template>

<style scoped>
.cell { height: 40px; line-height: 40px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 12px; }
</style>