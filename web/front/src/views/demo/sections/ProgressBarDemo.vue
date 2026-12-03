<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsProgressBar, LsText } from '@/components'

const value = ref(40)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">平滑推进</LsText>
    <LsProgressBar v-model="value" show-value />
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="value = 0">0</LsButton>
      <LsButton size="sm" variant="second" @click="value = 40">40</LsButton>
      <LsButton size="sm" variant="second" @click="value = 70">70</LsButton>
      <LsButton size="sm" variant="primary" @click="value = 100">100</LsButton>
    </div>

    <LsText variant="h3">滞涩推进（stutter）</LsText>
    <LsProgressBar v-model="value" mode="stutter" show-value />
    <p class="sec-note">分段推进、段间停顿；暗色下更慢更沉。</p>

    <LsText variant="h3">不定态</LsText>
    <LsProgressBar indeterminate />
  </div>
</template>
