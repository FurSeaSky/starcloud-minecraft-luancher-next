<script setup lang="ts">
import { LsFlex, LsSpacer, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">弹性占位</LsText>
    <div class="sec-state">
      <LsFlex align="center" style="border: 1px dashed var(--border); border-radius: 4px; padding: 8px;">
        <span class="chip">左</span>
        <LsSpacer />
        <span class="chip">右</span>
      </LsFlex>
      <LsFlex align="center" style="border: 1px dashed var(--border); border-radius: 4px; padding: 8px; margin-top: 8px;">
        <span class="chip">左</span>
        <LsSpacer :grow="2" />
        <span class="chip">右</span>
      </LsFlex>
    </div>

    <p class="sec-note">
      目标期望效果：Spacer 以 flexGrow 吸收剩余空间，把两侧元素推向两端；grow 越大占空越多（第二行中间空白比例更大）。
      验证弹性占位。
    </p>
  </div>
</template>

<style scoped>
.chip { padding: 6px 14px; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 12px; }
</style>