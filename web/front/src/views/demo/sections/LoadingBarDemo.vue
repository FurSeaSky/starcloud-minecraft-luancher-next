<script setup lang="ts">
import { onUnmounted, ref } from 'vue'
import { LsButton, LsLoadingBar, LsText } from '@/components'

const mode = ref<'indeterminate' | 'determinate' | 'off'>('indeterminate')
const value = ref(0)
let timer: ReturnType<typeof setInterval> | null = null

function run() {
  mode.value = 'determinate'
  value.value = 0
  if (timer) clearInterval(timer)
  timer = setInterval(() => {
    value.value += 8
    if (value.value >= 100) {
      value.value = 100
      if (timer) clearInterval(timer)
      setTimeout(() => { mode.value = 'off' }, 500)
    }
  }, 100)
}
onUnmounted(() => { if (timer) clearInterval(timer) })
</script>

<template>
  <div class="sec">
    <LsText variant="h3">顶部进度条</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="mode = 'indeterminate'">不定态</LsButton>
      <LsButton variant="second" @click="run">确定态（模拟加载）</LsButton>
      <LsButton variant="ghost" @click="mode = 'off'">隐藏</LsButton>
    </div>

    <LsLoadingBar v-if="mode === 'indeterminate'" :indeterminate="true" />
    <LsLoadingBar v-else-if="mode === 'determinate'" :indeterminate="false" :value="value" />

    <p class="sec-note">
      目标期望效果：固定在视口顶部的 3px 进度条——不定态为左右往返滑动的光带；
      确定态按 value 从 0 推进到 100% 后约 0.5s 自动隐藏。注意观察页面最顶端。
    </p>
  </div>
</template>