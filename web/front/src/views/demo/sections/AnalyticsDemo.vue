<script setup lang="ts">
import { ref } from 'vue'
import { LsAnalytics, LsText } from '@/components'

const last = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">埋点</LsText>
    <div class="sec-state">
      <LsAnalytics @track="(e, p) => last = `${e} ${JSON.stringify(p)}`">
        <template #default="{ track }">
          <div class="ctrl">
            <button class="btn" type="button" @click="track('button_click', { id: 'start' })">点击「开始」</button>
            <button class="btn" type="button" @click="track('page_view', { path: '/home' })">页面浏览</button>
          </div>
        </template>
      </LsAnalytics>
      <p class="out">最近埋点：{{ last || '—' }}</p>
    </div>

    <p class="sec-note">
      目标期望效果：调用 track 上报事件名与属性，组件通过 track 事件回传，实时显示最近一次埋点；
      验证埋点封装的事件回传。
    </p>
  </div>
</template>

<style scoped>
.ctrl { display: flex; gap: 10px; }
.btn { padding: 8px 14px; font-family: inherit; font-size: 13px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: pointer; }
.out { margin: 12px 0 0; font-size: 13px; color: var(--text); font-family: monospace; }
</style>