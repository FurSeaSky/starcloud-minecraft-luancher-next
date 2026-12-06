<script setup lang="ts">
import { computed, ref } from 'vue'
import { LsButton, LsCoachMark, LsText } from '@/components'

const visible = ref(false)
const step = ref(1)
const total = 3
const descs = ['这里选择要刷入的分区。', '这里设置刷入参数与校验。', '点击开始执行刷机流程。']
const stepDesc = computed(() => descs[step.value - 1])
</script>

<template>
  <div class="sec">
    <LsText variant="h3">引导高亮</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="visible = true; step = 1">开始引导</LsButton>
    </div>

    <div class="sec-state">
      <LsCoachMark
        :visible="visible"
        title="新功能引导"
        :desc="stepDesc"
        :step="step"
        :total="total"
        @close="visible = false"
        @next="step = Math.min(total, step + 1)"
        @prev="step = Math.max(1, step - 1)"
      />
    </div>

    <p class="sec-note">
      目标期望效果：点击「开始引导」出现带主题色描边高亮框的引导卡片，底部显示「step / total」；
      上一步/下一步推进描述文案，× 跳过关闭。验证多步引导的步进与关闭。
    </p>
  </div>
</template>