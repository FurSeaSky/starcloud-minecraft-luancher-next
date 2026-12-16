<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsMarquee, LsText } from '@/components'

const speed = ref(30)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">跑马灯</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="speed = 30">慢</LsButton>
      <LsButton size="sm" variant="second" @click="speed = 12">快</LsButton>
    </div>

    <div class="sec-state">
      <LsMarquee :speed="speed" pause-on-hover>
        <template v-for="i in 5" :key="i">
          <span class="chip">公告 #{{ i }}：新版本已发布，请及时更新</span>
        </template>
      </LsMarquee>
    </div>

    <p class="sec-note">
      目标期望效果：内容横向无缝循环滚动（两组内容 translateX(-50%) 实现无缝衔接）；
      悬停暂停，切换快/慢改变滚动速度。验证跑马灯无缝滚动。
    </p>
  </div>
</template>

<style scoped>
.chip { display: inline-flex; align-items: center; margin-right: 16px; padding: 8px 16px; white-space: nowrap; color: #fff; background: var(--side, var(--core)); border-radius: 999px; font-size: 13px; }
</style>