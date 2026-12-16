<script setup lang="ts">
import { LsStickyHeader, LsText } from '@/components'
</script>

<template>
  <div class="sec">
    <LsText variant="h3">吸顶头部</LsText>
    <div class="sec-state">
      <div style="height: 180px; overflow-y: auto; border: 1px solid var(--border); border-radius: 4px;">
        <LsStickyHeader>
          <div style="padding: 10px 14px; font-size: 13px; color: var(--heading);">吸顶头部（滚动时保持可见）</div>
        </LsStickyHeader>
        <div v-for="i in 12" :key="i" class="row">内容行 {{ i }}</div>
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：在滚动容器内向下滚动，头部始终吸附在顶部（position: sticky + 背景遮挡下层内容）；
      验证吸顶头部。
    </p>
  </div>
</template>

<style scoped>
.row { padding: 8px 14px; margin: 6px; background: var(--bg-deep); border-radius: 4px; font-size: 12.5px; color: var(--text); }
</style>