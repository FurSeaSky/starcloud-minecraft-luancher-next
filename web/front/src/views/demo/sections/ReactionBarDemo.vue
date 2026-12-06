<script setup lang="ts">
import { ref } from 'vue'
import { LsReactionBar, LsText } from '@/components'
import type { LsReactionItem } from '@/components'

const active = ref<string | null>(null)
const items = ref<LsReactionItem[]>([
  { key: 'like', emoji: '👍', count: 12 },
  { key: 'love', emoji: '❤️', count: 8 },
  { key: 'laugh', emoji: '😂', count: 3 },
  { key: 'wow', emoji: '😮', count: 5 },
])

function react(key: string) {
  items.value = items.value.map(i => (i.key === key ? { ...i, count: i.count + 1 } : i))
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">表情反应栏</LsText>
    <div class="sec-state">
      <LsReactionBar :items="items" :active="active" @react="react" @update:active="active = $event" />
    </div>

    <p class="sec-note">
      目标期望效果：胶囊式表情按钮 + 计数，点击某表情使其高亮（激活边框/背景）并令计数 +1。
      再点其他表情则切换激活态。验证 react 与 update:active 两条事件联动。
    </p>
  </div>
</template>