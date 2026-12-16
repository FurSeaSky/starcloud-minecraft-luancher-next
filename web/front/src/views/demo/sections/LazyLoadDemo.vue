<script setup lang="ts">
import { LsLazyLoad, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">懒加载</LsText>
    <div class="sec-state">
      <div style="height: 80px; margin-bottom: 12px; display: flex; align-items: center; justify-content: center; background: var(--bg-deep); border-radius: 4px; font-size: 12.5px; color: var(--muted);">滚动到下方内容进入视口后触发挂载</div>
      <LsLazyLoad :root-margin="'120px'">
        <div class="box">懒加载内容（进入视口后挂载）</div>
        <template #placeholder><div class="ph">占位中…</div></template>
      </LsLazyLoad>
    </div>

    <p class="sec-note">
      目标期望效果：被观察内容进入视口（rootMargin 120px 提前触发）后由占位替换为真实内容并断开观察；
      滚动页面验证懒加载挂载时机。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 20px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; }
.ph { padding: 20px; text-align: center; background: var(--bg-deep); border-radius: 6px; font-size: 13px; color: var(--muted); }
</style>