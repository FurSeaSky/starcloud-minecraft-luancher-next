<script setup lang="ts">
import { onUnmounted, ref } from 'vue'
import { LsButton, LsProgressToast, LsText } from '@/components'

const visible = ref(false)
const value = ref(0)
let timer: ReturnType<typeof setInterval> | null = null

function start() {
  visible.value = true
  value.value = 0
  if (timer) clearInterval(timer)
  timer = setInterval(() => {
    value.value += 5
    if (value.value >= 100) {
      value.value = 100
      if (timer) clearInterval(timer)
      setTimeout(() => { visible.value = false }, 600)
    }
  }, 120)
}
onUnmounted(() => { if (timer) clearInterval(timer) })
</script>

<template>
  <div class="sec">
    <LsText variant="h3">带进度提示</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="start">开始上传</LsButton>
      <LsButton variant="ghost" @click="visible = false">隐藏</LsButton>
    </div>

    <div class="sec-state">
      <LsProgressToast :visible="visible" label="正在同步设备分区…" :value="value" />
    </div>

    <p class="sec-note">
      目标期望效果：点击「开始上传」后出现一条带标签与进度条的提示，进度条在 0–100% 间平滑推进，
      到 100% 后约 0.6s 自动隐藏；进度条颜色随当前「倾诉/包容」状态变化。
    </p>
  </div>
</template>