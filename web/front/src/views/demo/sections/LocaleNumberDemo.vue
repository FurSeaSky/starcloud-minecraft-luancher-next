<script setup lang="ts">
import { LsLocaleNumber, LsText } from '@/components'

const n = 1234567.89
</script>

<template>
  <div class="sec">
    <LsText variant="h3">本地化数字</LsText>
    <div class="sec-state">
      <div class="row">zh-CN：<LsLocaleNumber :value="n" locale="zh-CN" /></div>
      <div class="row">en-US：<LsLocaleNumber :value="n" locale="en-US" /></div>
      <div class="row">de-DE：<LsLocaleNumber :value="n" locale="de-DE" /></div>
      <div class="row">货币 en-US：<LsLocaleNumber :value="n" locale="en-US" :options="{ style: 'currency', currency: 'USD' }" /></div>
    </div>

    <p class="sec-note">
      目标期望效果：数字按不同 locale 分组（逗号/点/空格千分位不同）或格式化为货币；
      验证 Intl.NumberFormat 本地化。
    </p>
  </div>
</template>

<style scoped>
.row { padding: 8px 12px; margin-bottom: 6px; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>