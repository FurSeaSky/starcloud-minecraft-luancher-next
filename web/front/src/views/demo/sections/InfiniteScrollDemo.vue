<script setup lang="ts">
import { ref } from 'vue'
import { LsInfiniteScroll, LsText } from '@/components'

const list = ref<number[]>([1, 2, 3, 4, 5])
const loading = ref(false)
const finished = ref(false)

function load() {
  loading.value = true
  window.setTimeout(() => {
    const n = list.value.length
    for (let i = 0; i < 5; i++) list.value.push(n + i + 1)
    loading.value = false
    if (list.value.length >= 20) finished.value = true
  }, 800)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">无限滚动</LsText>
    <div class="sec-state" style="height: 220px; overflow-y: auto; border: 1px solid var(--border); border-radius: 4px;">
      <LsInfiniteScroll :loading="loading" :finished="finished" @load="load">
        <div v-for="n in list" :key="n" class="row">列表项 {{ n }}</div>
      </LsInfiniteScroll>
    </div>

    <p class="sec-note">
      目标期望效果：向下滚动到接近底部（rootMargin 120px）自动触发 load，追加 5 条并短暂显示「加载中…」；
      达到 20 条后显示「没有更多了」。验证无限滚动哨兵加载。
    </p>
  </div>
</template>

<style scoped>
.row { padding: 8px 12px; margin-bottom: 6px; background: var(--bg-deep); border-radius: 4px; font-size: 12.5px; color: var(--text); }
</style>