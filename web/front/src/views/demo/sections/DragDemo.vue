<script setup lang="ts">
import { ref } from 'vue'
import { LsDrag, LsText } from '@/components'

const x = ref(0)
const y = ref(0)
const state = ref('未拖拽')

function onStart() { state.value = '开始拖拽' }
function onMove(p: { x: number; y: number }) { x.value = p.x; y.value = p.y; state.value = `拖拽中 (${p.x}, ${p.y})` }
function onEnd(p: { x: number; y: number }) { state.value = `结束于 (${p.x}, ${p.y})` }
</script>

<template>
  <div class="sec">
    <LsText variant="h3">拖拽封装</LsText>
    <div class="sec-state" style="position: relative; height: 180px; border: 1px dashed var(--border); border-radius: 4px;">
      <LsDrag @start="onStart" @move="onMove" @end="onEnd">
        <div class="box" :style="{ transform: `translate(${x}px, ${y}px)` }">拖我</div>
      </LsDrag>
    </div>
    <p class="sec-note">状态：{{ state }}</p>

    <p class="sec-note">
      目标期望效果：按住「拖我」方块拖动，组件通过 start/move/end 事件回报相对位移，demo 将其应用到 transform 实现跟随；
      验证拖拽事件闭环。
    </p>
  </div>
</template>

<style scoped>
.box { display: inline-flex; align-items: center; justify-content: center; width: 80px; height: 80px; color: #fff; background: var(--side, var(--core)); border-radius: 8px; cursor: grab; user-select: none; font-size: 13px; }
</style>