<script setup lang="ts">
import { ref } from 'vue'
import { LsSelectionList, LsText } from '@/components'

const picked = ref<Array<string | number>>(['boot', 'vendor'])

const options = [
  { value: 'boot', label: 'boot 分区', desc: '内核与 ramdisk' },
  { value: 'vendor', label: 'vendor 分区', desc: '厂商驱动与 HAL' },
  { value: 'modem', label: 'modem 基带', desc: '刷错可能导致信号丢失', disabled: true },
  { value: 'vbmeta', label: 'vbmeta', desc: '校验与 AVB 元数据' },
]
</script>

<template>
  <div class="sec">
    <LsText variant="h3">多选列表</LsText>
    <LsSelectionList v-model="picked" :options="options" style="max-width: 420px" />
    <p class="sec-note">已选：{{ picked.join('、') || '（无）' }}；空格 / 回车键也可切换。</p>
  </div>
</template>
