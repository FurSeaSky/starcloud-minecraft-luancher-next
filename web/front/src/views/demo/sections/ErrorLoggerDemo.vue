<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsErrorLogger, LsText } from '@/components'
import type { LsLoggedError } from '@/components'

const logged = ref<LsLoggedError | null>(null)

function fire() {
  window.dispatchEvent(new ErrorEvent('error', { message: '模拟错误：数据加载失败', lineno: 42, colno: 7, filename: 'demo.ts' }))
}
function fireRejection() {
  const e = new Event('unhandledrejection') as Event & { reason?: string }
  ;(e as { reason?: string }).reason = '模拟 Promise 拒绝'
  window.dispatchEvent(e)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">错误上报</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="fire">触发 error</LsButton>
      <LsButton size="sm" variant="second" @click="fireRejection">触发 rejection</LsButton>
    </div>

    <div class="sec-state">
      <LsErrorLogger @error="e => logged = e">
        <div v-if="logged" class="out">
          <p style="margin: 0 0 6px; font-weight: 600">已捕获：{{ logged.message }}</p>
          <p v-if="logged.source" style="margin: 0; font-size: 12px; color: var(--muted)">{{ logged.source }}:{{ logged.lineno }}:{{ logged.colno }}</p>
        </div>
        <div v-else class="ph">尚未捕获错误</div>
      </LsErrorLogger>
    </div>

    <p class="sec-note">
      目标期望效果：组件监听全局 error / unhandledrejection 事件，点击按钮派发模拟错误，捕获后通过 error 事件显示消息与位置；
      验证全局错误上报封装。
    </p>
  </div>
</template>

<style scoped>
.out { padding: 14px; background: #fef2f2; border: 1px solid #fecaca; border-radius: 6px; font-size: 13px; color: #b91c1c; }
.ph { padding: 20px; text-align: center; background: var(--bg-deep); border-radius: 6px; font-size: 13px; color: var(--muted); }
</style>