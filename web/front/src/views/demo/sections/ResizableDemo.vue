<script setup lang="ts">
import { LsResizable, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">拖拽调整</LsText>
    <div class="sec-state">
      <LsResizable :width="240" :height="160" :min-width="120" :min-height="80">
        <div class="box">拖动右下角手柄调整尺寸</div>
      </LsResizable>
    </div>

    <p class="sec-note">
      目标期望效果：按住右下角手柄拖动，实时改变容器宽高，且不低于 minWidth/minHeight；
      拖拽时禁用文本选择。验证自由调整尺寸。
    </p>
  </div>
</template>

<style scoped>
.box { height: 100%; display: flex; align-items: center; justify-content: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; padding: 12px; text-align: center; box-sizing: border-box; }
</style>