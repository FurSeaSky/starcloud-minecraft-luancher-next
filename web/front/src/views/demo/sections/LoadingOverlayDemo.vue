<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsLoadingOverlay, LsText } from '@/components'

const visible = ref(false)

function start() {
  visible.value = true
  setTimeout(() => { visible.value = false }, 2000)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">加载遮罩</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="start">显示 2s 遮罩</LsButton>
    </div>

    <div class="sec-state" style="position: relative; min-height: 140px;">
      <p style="margin: 0">这里是受遮罩覆盖的内容区域。</p>
      <LsLoadingOverlay :visible="visible" label="正在同步分区…" />
    </div>

    <p class="sec-note">
      目标期望效果：在相对定位容器内铺满一层半透明遮罩，中央为旋转圆环 + 文字；
      2 秒后自动消失。验证遮罩仅覆盖父容器（inherit 圆角）而非整页。
    </p>
  </div>
</template>