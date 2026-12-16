<script setup lang="ts">
import { ref } from 'vue'
import { LsNpsGauge, LsSlider, LsText } from '@/components'

const value = ref(7)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">NPS 仪表</LsText>
    <div class="sec-state">
      <LsNpsGauge :value="value" />
    </div>
    <div class="sec-row">
      <LsText variant="body">分值：{{ value }}</LsText>
      <LsSlider v-model="value" :min="0" :max="10" :step="1" class="sec-field" />
    </div>

    <p class="sec-note">
      目标期望效果：0–10 刻度 + 圆形游标，拖动滑块改变 value，游标随之移动，下方标签在
      贬损者(0–6)/被动者(7–8)/推荐者(9–10) 三档间切换，颜色为红/橙/绿。验证分段语义映射。
    </p>
  </div>
</template>