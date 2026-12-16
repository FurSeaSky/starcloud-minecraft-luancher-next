<script setup lang="ts">
import { ref } from 'vue'
import { LsAccordionPanel, LsText } from '@/components'

const open1 = ref(false)
const open2 = ref(false)
const open3 = ref(true)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">可折叠面板</LsText>
    <div class="sec-state">
      <LsAccordionPanel v-model:open="open1" title="分区管理">
        <p style="margin: 0; font-size: 13px; color: var(--text)">分区 A / 分区 B / 分区 C</p>
      </LsAccordionPanel>
      <LsAccordionPanel v-model:open="open2" title="备份与恢复" style="margin-top: 8px">
        <p style="margin: 0; font-size: 13px; color: var(--text)">云端备份、本地快照</p>
      </LsAccordionPanel>
      <LsAccordionPanel v-model:open="open3" title="高级设置（默认展开）" style="margin-top: 8px">
        <p style="margin: 0; font-size: 13px; color: var(--text)">调试开关、日志级别</p>
      </LsAccordionPanel>
    </div>

    <p class="sec-note">
      目标期望效果：点击标题展开/折叠（箭头旋转 90°），每个面板独立受控；
      验证 v-model:open 双向绑定与折叠动画。
    </p>
  </div>
</template>