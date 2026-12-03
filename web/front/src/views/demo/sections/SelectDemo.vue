<script setup lang="ts">
import { ref } from 'vue'
import { LsSelect, LsText } from '@/components'

const picked = ref<string | number | null>('fastboot')
const log = ref('—')

const options = [
  { value: 'fastboot', label: 'Fastboot 刷入' },
  { value: 'recovery', label: 'Recovery 卡刷' },
  { value: 'edl', label: 'EDL 9008 救砖', disabled: true },
  { value: 'sideload', label: 'ADB Sideload' },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">单选下拉</LsText>
    <LsSelect v-model="picked" :options="options" placeholder="选择刷入方式…" @change="(v: string | number) => (log = String(v))" />
    <p class="sec-note">当前值：{{ picked ?? '（空）' }}；最近 change：{{ log }}</p>

    <LsText variant="h3">禁用态</LsText>
    <LsSelect model-value="fastboot" :options="options" disabled />
  </div>
</template>
