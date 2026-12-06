<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsDrawer, LsText } from '@/components'

const open = ref(false)
const placement = ref<'left' | 'right' | 'bottom'>('right')
const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">抽屉</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = true; last = ''">打开抽屉（{{ placement }}）</LsButton>
      <LsButton variant="second" size="sm" @click="placement = 'right'">right</LsButton>
      <LsButton variant="second" size="sm" @click="placement = 'left'">left</LsButton>
      <LsButton variant="second" size="sm" @click="placement = 'bottom'">bottom</LsButton>
    </div>
    <p class="sec-note">状态：{{ last || '未操作' }}</p>

    <LsDrawer
      v-model:open="open"
      title="设备详情"
      :placement="placement"
      :width="placement === 'bottom' ? '280px' : '340px'"
      @update:open="(v) => (last = v ? '打开' : '已关闭')"
    >
      <p>这里是抽屉内容区，可放置详情、设置表单等。</p>
      <p style="color: var(--muted)">按 Esc 或点击遮罩、右上角 × 关闭。</p>
      <template #footer>
        <LsButton variant="primary" block @click="open = false">确定</LsButton>
      </template>
    </LsDrawer>

    <p class="sec-note">
      目标期望效果：右侧/左侧/底部三个方向滑入抽屉，带遮罩与过渡动画；支持 Esc、遮罩点击、×、footer 按钮关闭；
      bottom 时以 height 控制面板高度。验证多方向与关闭通道。
    </p>
  </div>
</template>