<script setup lang="ts">
import { ref } from 'vue'
import { LsPullToRefresh, LsText } from '@/components'

const loading = ref(false)
const last = ref('尚未刷新')

function refresh() {
  loading.value = true
  window.setTimeout(() => {
    loading.value = false
    last.value = `已刷新 ${new Date().toLocaleTimeString()}`
  }, 1500)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">下拉刷新</LsText>
    <div class="sec-state">
      <LsPullToRefresh :loading="loading" :threshold="60" @refresh="refresh">
        <div class="content">
          <p style="margin: 0 0 8px; font-weight: 600">向下拖动内容超过 60px 松手触发刷新</p>
          <p style="margin: 0; color: var(--muted)">{{ last }}</p>
        </div>
      </LsPullToRefresh>
    </div>

    <p class="sec-note">
      目标期望效果：在内容区按住向下拖拽，顶部露出「↻」指示器；超过阈值松手触发 refresh，进入 loading 旋转 1.5s 后复位；
      验证下拉刷新阈值与 loading 状态。
    </p>
  </div>
</template>

<style scoped>
.content { padding: 24px; text-align: center; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>