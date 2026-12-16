<script setup lang="ts">
import { LsI18nProvider, LsText, LsTrans } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">翻译占位</LsText>
    <div class="sec-state">
      <LsI18nProvider locale="zh" :messages="{ zh: { 'demo.thanks': '感谢使用 {product}' } }">
        <p style="margin: 0; font-size: 14px; color: var(--text)">
          <LsTrans key="demo.thanks" :vars="{ product: 'StarCloud' }" />
        </p>
      </LsI18nProvider>
      <p style="margin: 8px 0 0; font-size: 13px; color: var(--muted)">
        无上下文时回退：<LsTrans key="demo.thanks" fallback="fallback 文本" />
      </p>
    </div>

    <p class="sec-note">
      目标期望效果：在 I18nProvider 内，按 key 取文案并替换变量；脱离 Provider 时回退到 fallback 或 key 本身；
      验证翻译占位与回退逻辑。
    </p>
  </div>
</template>