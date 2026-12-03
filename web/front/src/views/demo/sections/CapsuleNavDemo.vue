<script setup lang="ts">
import { ref } from 'vue'
import { LsCapsuleNav, LsText } from '@/components'

const active = ref('flash')

const items = [
  { key: 'device', label: '设备' },
  { key: 'flash', label: '刷入' },
  { key: 'backup', label: '备份' },
  { key: 'plugins', label: '插件', disabled: true },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">胶囊导航</LsText>
    <LsCapsuleNav v-model:active="active" :items="items">
      <template #brand>荧石</template>
    </LsCapsuleNav>

    <LsText variant="h3" class="sec-mt">无品牌区</LsText>
    <LsCapsuleNav v-model:active="active" :items="items.slice(0, 3)" />
    <p class="sec-note">选中项为实底胶囊，强调色继承状态容器的 --side。</p>
  </div>
</template>
