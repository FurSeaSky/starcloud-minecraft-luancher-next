<script setup lang="ts">
import { defineAsyncComponent, defineComponent, h, type Component } from 'vue'
import { LsSuspense, LsText } from '@/components'

const AsyncBox = defineAsyncComponent(() => new Promise<Component>((resolve) => {
  window.setTimeout(() => {
    resolve(defineComponent({
      setup() {
        return () => h('div', {
          style: 'padding:20px;text-align:center;color:#fff;background:#6366f1;border-radius:6px;font-size:13px;',
        }, '异步内容已加载完成')
      },
    }))
  }, 1200)
}))
</script>

<template>
  <div class="sec">
    <LsText variant="h3">异步占位</LsText>
    <div class="sec-state">
      <LsSuspense>
        <AsyncBox />
        <template #fallback><div class="fallback">加载中…（fallback 占位）</div></template>
      </LsSuspense>
    </div>

    <p class="sec-note">
      目标期望效果：包裹异步组件（约 1.2s 后 resolve），期间显示 fallback「加载中…」占位；
      加载完成后切换为实际内容。刷新页面可重新观察。验证 Suspense fallback。
    </p>
  </div>
</template>

<style scoped>
.fallback { padding: 20px; text-align: center; background: var(--bg-deep); border-radius: 6px; font-size: 13px; color: var(--muted); }
</style>