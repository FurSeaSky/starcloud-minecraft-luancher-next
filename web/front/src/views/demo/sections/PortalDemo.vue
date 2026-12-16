<script setup lang="ts">
import { LsPortal, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">传送门</LsText>
    <div class="sec-state" style="position: relative; overflow: hidden; border: 1px solid var(--border); border-radius: 4px; padding: 12px;">
      <p style="margin: 0 0 8px; font-size: 12.5px; color: var(--muted)">此内容在组件树内，但 Teleport 到 body 末尾</p>
      <LsPortal to="body">
        <div class="portal-box">我已被传送到 &lt;body&gt; 末尾</div>
      </LsPortal>
    </div>

    <p class="sec-note">
      目标期望效果：插槽内容通过 Teleport 挂载到 body（或指定选择器），脱离当前 DOM 层级，
      用于全局弹层、通知等需要突破 overflow/定位限制的场景。可在浏览器检查 body 末尾验证。
    </p>
  </div>
</template>

<style scoped>
.portal-box { margin-top: 8px; padding: 8px 12px; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 12.5px; display: inline-block; }
</style>