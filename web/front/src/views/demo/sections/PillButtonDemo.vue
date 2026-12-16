<script setup lang="ts">
import { ref } from 'vue'
import { LsPillButton, LsText } from '@/components'

const seg = ref<'a' | 'b'>('a')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">变体与选中态</LsText>
    <div class="sec-row">
      <LsPillButton variant="solid">实底 solid</LsPillButton>
      <LsPillButton variant="outline">描边 outline</LsPillButton>
      <LsPillButton variant="ghost">幽灵 ghost</LsPillButton>
      <LsPillButton variant="outline" disabled>禁用</LsPillButton>
    </div>

    <LsText variant="h3">分段切换用法</LsText>
    <div class="sec-row">
      <LsPillButton variant="ghost" :active="seg === 'a'" @click="seg = 'a'">片段 A</LsPillButton>
      <LsPillButton variant="ghost" :active="seg === 'b'" @click="seg = 'b'">片段 B</LsPillButton>
    </div>
    <p class="sec-note">当前选中：{{ seg === 'a' ? 'A' : 'B' }}（active 态自动转为实底胶囊）</p>
  </div>
</template>
