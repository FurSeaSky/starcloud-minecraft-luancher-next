<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsFlex, LsText } from '@/components'

const direction = ref<'row' | 'column'>('row')
const justify = ref<'start' | 'center' | 'end' | 'between' | 'around'>('between')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">Flex 容器</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="direction = 'row'">row</LsButton>
      <LsButton size="sm" variant="second" @click="direction = 'column'">column</LsButton>
      <LsButton size="sm" variant="second" @click="justify = 'start'">start</LsButton>
      <LsButton size="sm" variant="second" @click="justify = 'center'">center</LsButton>
      <LsButton size="sm" variant="second" @click="justify = 'between'">between</LsButton>
    </div>

    <div class="sec-state">
      <LsFlex :direction="direction" :justify="justify" :gap="8" align="center" style="height: 120px; border: 1px dashed var(--border); border-radius: 4px;">
        <span class="chip">1</span>
        <span class="chip">2</span>
        <span class="chip">3</span>
      </LsFlex>
    </div>

    <p class="sec-note">
      目标期望效果：Flex 快捷排布，direction 切横/竖，justify 切换主轴对齐（start/center/between），
      gap 控制间距。虚线框内三块随设置实时重排。验证 flex 属性映射。
    </p>
  </div>
</template>

<style scoped>
.chip { padding: 8px 16px; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
</style>