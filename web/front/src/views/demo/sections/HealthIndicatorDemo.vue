<script setup lang="ts">
import { LsHealthIndicator, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">健康指示</LsText>
    <div class="sec-row">
      <LsHealthIndicator status="healthy" label="服务正常" />
      <LsHealthIndicator status="degraded" label="性能下降" />
      <LsHealthIndicator status="down" label="服务宕机" />
      <LsHealthIndicator status="unknown" label="状态未知" />
    </div>

    <p class="sec-note">
      目标期望效果：四种状态各以圆点 + 文字呈现，颜色语义为绿（健康）/橙（降级）/红（宕机）/灰（未知）。
      用于服务或设备健康度概览，圆点颜色与文字一致。
    </p>
  </div>
</template>