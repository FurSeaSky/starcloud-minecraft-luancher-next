<script setup lang="ts">
import { ref } from 'vue'
import { LsResizeObserver, LsText } from '@/components'
import type { LsSize } from '@/components'

const size = ref<LsSize>({ width: 0, height: 0 })
const w = ref(200)
const h = ref(120)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">尺寸监听</LsText>
    <div class="sec-row">
      <label class="lbl">宽 <input v-model.number="w" type="range" min="100" max="400" /></label>
      <label class="lbl">高 <input v-model.number="h" type="range" min="60" max="200" /></label>
    </div>

    <div class="sec-state">
      <LsResizeObserver @resize="s => size = s">
        <div class="box" :style="{ width: w + 'px', height: h + 'px' }">
          {{ Math.round(size.width) }} × {{ Math.round(size.height) }}
        </div>
      </LsResizeObserver>
    </div>

    <p class="sec-note">
      目标期望效果：拖动滑块改变盒子尺寸，ResizeObserver 实时回调并把最新宽高显示在盒内；
      验证尺寸监听实时性。
    </p>
  </div>
</template>

<style scoped>
.lbl { display: flex; align-items: center; gap: 8px; font-size: 12.5px; color: var(--text); }
.box { display: flex; align-items: center; justify-content: center; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; transition: none; }
</style>