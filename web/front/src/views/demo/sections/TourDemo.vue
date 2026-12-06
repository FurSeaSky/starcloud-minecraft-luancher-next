<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsText, LsTour } from '@/components'
import type { LsTourStep } from '@/components'

const open = ref(false)
const done = ref('')
const steps: LsTourStep[] = [
  { title: '第一步：连接设备', desc: '通过 USB 或局域网连接你的目标设备。' },
  { title: '第二步：选择分区', desc: '在分区列表中勾选需要操作的分区。' },
  { title: '第三步：开始刷机', desc: '确认参数无误后点击「开始刷机」。' },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">分步引导</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = true; done = ''">启动引导</LsButton>
    </div>
    <p class="sec-note">状态：{{ done || '未开始' }}</p>

    <LsTour
      v-model:open="open"
      :steps="steps"
      @finish="done = '已完成全部步骤'"
      @close="done = '已跳过'"
    />

    <p class="sec-note">
      目标期望效果：点击「启动引导」弹出居中全屏遮罩引导，底部计数 1/3，上一步在第一步隐藏；
      最后一步按钮变为「完成」，点击后回传 finish 事件并关闭；× 关闭回传 close。验证完整分步闭环。
    </p>
  </div>
</template>