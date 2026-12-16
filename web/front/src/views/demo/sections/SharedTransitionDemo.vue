<script setup lang="ts">
import { LsSharedTransition, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">共享元素过渡</LsText>
    <div class="sec-state">
      <LsSharedTransition id="demo-shared">
        <div class="box">共享元素（data-shared-id="demo-shared"）</div>
      </LsSharedTransition>
    </div>

    <p class="sec-note">
      目标期望效果：提供带 data-shared-id 的命名容器（display:contents 不产生额外盒模型），
      供页面转场时两个视图间同一 id 的元素做共享过渡衔接；此处展示容器与标识。验证命名容器。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 8px; font-size: 13px; }
</style>