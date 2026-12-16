<script setup lang="ts">
import { ref } from 'vue'
import { LsNavBar, LsPillButton, LsText } from '@/components'

const active = ref('flash')
const side = ref<'top' | 'right' | 'bottom' | 'left'>('top')

const items = [
  { key: 'device', label: '设备' },
  { key: 'flash', label: '刷入' },
  { key: 'backup', label: '备份' },
  { key: 'plugins', label: '插件', disabled: true },
]

const sides: Array<'top' | 'right' | 'bottom' | 'left'> = ['top', 'right', 'bottom', 'left']
</script>

<template>
  <div class="sec">
    <LsText variant="h3">停靠边切换</LsText>
    <div class="sec-row">
      <LsPillButton
        v-for="s in sides"
        :key="s"
        variant="ghost"
        :active="side === s"
        @click="side = s"
      >{{ s }}</LsPillButton>
    </div>
    <LsNavBar
      v-model:active="active"
      :side="side"
      :items="items"
      style="border-radius: 4px; border-style: solid; border-width: 1px; border-bottom-width: 1px"
    >
      <template #brand>荧石</template>
    </LsNavBar>

    <LsText variant="h3">四种停靠形态</LsText>
    <div class="sec-col" style="align-items: stretch; gap: 16px">
      <LsNavBar v-model:active="active" side="top" :items="items">
        <template #brand>荧石</template>
      </LsNavBar>
      <LsNavBar v-model:active="active" side="bottom" :items="items.slice(0, 3)" />
      <div style="display: flex; gap: 16px; align-items: stretch; min-height: 150px">
        <LsNavBar v-model:active="active" side="left" :items="items.slice(0, 3)" />
        <LsNavBar v-model:active="active" side="right" :items="items.slice(0, 3)" style="margin-left: auto" />
      </div>
    </div>
  </div>
</template>
