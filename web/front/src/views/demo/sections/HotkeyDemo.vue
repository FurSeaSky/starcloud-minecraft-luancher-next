<script setup lang="ts">
import { ref } from 'vue'
import { LsHotkey, LsText } from '@/components'

const count = ref(0)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">快捷键</LsText>
    <div class="sec-state">
      <p style="margin: 0 0 10px; font-size: 14px; color: var(--text)">
        按下快捷键
        <LsHotkey combo="ctrl+s" prevent @trigger="count++" />
        触发（当前已触发 {{ count }} 次）
      </p>
      <p style="margin: 0; font-size: 13px; color: var(--muted)">提示：先点击页面任意处获得焦点，再按 Ctrl+S</p>
    </div>

    <p class="sec-note">
      目标期望效果：全局监听 Ctrl/Cmd+S，触发后计数 +1 并阻止浏览器保存默认行为（prevent）；
      组件渲染 kbd 快捷键提示。验证快捷键绑定与展示。
    </p>
  </div>
</template>