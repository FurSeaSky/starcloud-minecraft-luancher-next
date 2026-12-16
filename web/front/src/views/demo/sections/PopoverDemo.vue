<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsPopover, LsText } from '@/components'

const open = ref(false)
const placement = ref<'top' | 'bottom' | 'left' | 'right'>('bottom')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">悬浮浮层</LsText>
    <div class="sec-row">
      <LsPopover v-model:open="open" :placement="placement">
        <template #trigger>
          <LsButton variant="ghost">{{ open ? '点击收起' : '点击展开' }}（{{ placement }}）</LsButton>
        </template>
        <div style="min-width: 180px">浮层内容：可放置任意文本或操作。</div>
      </LsPopover>
      <LsButton variant="second" size="sm" @click="placement = 'top'">top</LsButton>
      <LsButton variant="second" size="sm" @click="placement = 'bottom'">bottom</LsButton>
      <LsButton variant="second" size="sm" @click="placement = 'left'">left</LsButton>
      <LsButton variant="second" size="sm" @click="placement = 'right'">right</LsButton>
    </div>

    <p class="sec-note">
      目标期望效果：点击触发器在指定方向弹出/收起浮层，带淡入缩放过渡；切换 top/bottom/left/right
      可验证四个方位定位。触发按钮文案随开关状态联动。
    </p>
  </div>
</template>