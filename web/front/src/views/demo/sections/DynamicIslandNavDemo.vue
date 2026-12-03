<script setup lang="ts">
import { ref } from 'vue'
import { LsDynamicIslandNav, LsPillButton, LsText } from '@/components'

const active = ref('flash')
const side = ref<'top' | 'right' | 'bottom' | 'left'>('top')
const hover = ref(false)

const items = [
  { key: 'device', label: '设备' },
  { key: 'flash', label: '刷入' },
  { key: 'backup', label: '备份' },
]

const sides: Array<'top' | 'right' | 'bottom' | 'left'> = ['top', 'right', 'bottom', 'left']
</script>

<template>
  <div class="sec">
    <LsText variant="h3">停靠边</LsText>
    <div class="sec-row">
      <LsPillButton
        v-for="s in sides"
        :key="s"
        variant="ghost"
        :active="side === s"
        @click="side = s"
      >{{ s }}</LsPillButton>
      <LsPillButton variant="outline" :active="hover" @click="hover = !hover">悬停展开</LsPillButton>
    </div>
    <p class="sec-note">
      灵动岛已悬浮在{{ side === 'top' ? '顶部' : side === 'bottom' ? '底部' : side === 'left' ? '左侧' : '右侧' }}居中位置——
      点击圆点展开为面板，选择条目后自动收回（悬停模式下移入展开、移出收回）。
    </p>

    <LsDynamicIslandNav
      v-model:active="active"
      :side="side"
      :items="items"
      :expand-on-hover="hover"
      offset="120px"
    />
  </div>
</template>
