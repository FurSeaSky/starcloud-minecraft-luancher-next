<script setup lang="ts">
import { ref } from 'vue'
import { LsCommand, LsText } from '@/components'
import { lsCommandRegistry } from '@/components/system/LsCommand.vue'

const lastRun = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">命令注册</LsText>
    <div class="sec-state">
      <LsCommand id="demo.save" label="保存" shortcut="Ctrl+S" @run="lastRun = '保存命令已执行'">
        <template #default="{ run }">
          <button class="btn" type="button" @click="run">执行「保存」命令</button>
        </template>
      </LsCommand>
      <p class="out">已注册命令：{{ [...lsCommandRegistry.keys()].join('、') || '无' }}</p>
      <p class="out">最近执行：{{ lastRun || '—' }}</p>
    </div>

    <p class="sec-note">
      目标期望效果：组件挂载时把命令（id/label/shortcut/run）注册到全局 registry，卸载时移除；
      点击按钮执行命令并触发 run 事件。验证命令注册表。
    </p>
  </div>
</template>

<style scoped>
.btn { padding: 8px 14px; font-family: inherit; font-size: 13px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: pointer; }
.out { margin: 10px 0 0; font-size: 13px; color: var(--text); }
</style>