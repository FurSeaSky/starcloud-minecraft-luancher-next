<script setup lang="ts">
import { ref } from 'vue'
import { LsSwipeAction, LsText } from '@/components'

const items = ref(['会话 A', '会话 B', '会话 C'])
function del(name: string) {
  items.value = items.value.filter(i => i !== name)
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">滑动操作</LsText>
    <div class="sec-state">
      <div v-for="name in items" :key="name" style="margin-bottom: 8px;">
        <LsSwipeAction action-label="删除" @action="del(name)">
          <div class="row">{{ name }}</div>
        </LsSwipeAction>
      </div>
    </div>

    <p class="sec-note">
      目标期望效果：向左滑动列表项露出红色「删除」按钮（超过 40px 吸附到 80px），点击删除移除该项；
      滑动不足则回弹。验证滑动操作与 action 回调。
    </p>
  </div>
</template>

<style scoped>
.row { padding: 14px 16px; background: var(--card); border: 1px solid var(--border); border-radius: 4px; font-size: 13px; color: var(--text); }
</style>