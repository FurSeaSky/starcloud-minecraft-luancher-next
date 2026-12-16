<script setup lang="ts">
import { ref } from 'vue'
import { LsCol, LsRow, LsText } from '@/components'

const gutter = ref(16)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">栅格行</LsText>
    <div class="sec-state">
      <LsRow :gutter="gutter" align="stretch">
        <LsCol :span="6" :gutter="gutter"><div class="cell">6</div></LsCol>
        <LsCol :span="6" :gutter="gutter"><div class="cell">6</div></LsCol>
        <LsCol :span="12" :gutter="gutter"><div class="cell">12</div></LsCol>
      </LsRow>
      <LsRow :gutter="gutter" justify="between" style="margin-top: 8px">
        <LsCol :span="4" :gutter="gutter"><div class="cell">4</div></LsCol>
        <LsCol :span="4" :gutter="gutter"><div class="cell">4</div></LsCol>
        <LsCol :span="4" :gutter="gutter"><div class="cell">4</div></LsCol>
      </LsRow>
    </div>

    <p class="sec-note">
      目标期望效果：24 栅格行，子列按 span 分配宽度（6/6/12 共 24）；第二行 justify=between 让三列均分；
      gutter 控制列间水平间距。验证栅格与对齐。
    </p>
  </div>
</template>

<style scoped>
.cell { height: 40px; line-height: 40px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 12px; }
</style>