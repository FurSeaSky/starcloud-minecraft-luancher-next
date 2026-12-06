<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsText, LsThemeProvider } from '@/components'
import type { LsTheme } from '@/components'

const theme = ref<LsTheme>('light')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">主题上下文</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="theme = 'light'">Light</LsButton>
      <LsButton size="sm" variant="second" @click="theme = 'dark'">Dark</LsButton>
    </div>

    <div class="sec-state">
      <LsThemeProvider :theme="theme">
        <div class="card">
          <p style="margin: 0 0 6px; font-size: 14px; color: var(--heading)">当前主题：{{ theme }}</p>
          <p style="margin: 0; font-size: 13px; color: var(--text)">提供 data-theme 属性与主题上下文</p>
        </div>
      </LsThemeProvider>
    </div>

    <p class="sec-note">
      目标期望效果：Provider 注入主题上下文并给容器加 data-theme 属性，切换 Light/Dark 可看到 data-theme 与文字颜色变化；
      验证主题上下文注入。
    </p>
  </div>
</template>

<style scoped>
.card { padding: 20px; background: var(--card); border: 1px solid var(--border); border-radius: 8px; }
[data-theme='dark'] .card { background: #1f2129; }
</style>