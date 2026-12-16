<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsI18nProvider, LsText, LsTrans } from '@/components'

const locale = ref('zh')
const messages = {
  zh: { 'app.greeting': '你好，{name}！', 'app.submit': '提交' },
  en: { 'app.greeting': 'Hello, {name}!', 'app.submit': 'Submit' },
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">国际化上下文</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="locale = 'zh'">中文</LsButton>
      <LsButton size="sm" variant="second" @click="locale = 'en'">English</LsButton>
    </div>

    <div class="sec-state">
      <LsI18nProvider :locale="locale" :messages="messages">
        <p style="margin: 0 0 8px; font-size: 14px; color: var(--text)">
          <LsTrans key="app.greeting" :vars="{ name: '世界' }" />
        </p>
        <p style="margin: 0; font-size: 13px; color: var(--muted)">
          <LsTrans key="app.submit" />
        </p>
      </LsI18nProvider>
    </div>

    <p class="sec-note">
      目标期望效果：Provider 通过 provide/inject 提供 locale 与 t 函数，子组件 LsTrans 按 key 取值并替换 {name} 变量；
      切换中/英实时翻译。验证国际化上下文注入。
    </p>
  </div>
</template>