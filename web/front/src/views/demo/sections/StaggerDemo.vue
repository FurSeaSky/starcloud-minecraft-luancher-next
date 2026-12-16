<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsStagger, LsText } from '@/components'

const active = ref(true)
function replay() {
  active.value = false
  requestAnimationFrame(() => { active.value = true })
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">依次入场</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="replay">重播</LsButton>
    </div>

    <div class="sec-state">
      <LsStagger :active="active" :gap="120">
        <div v-for="i in 5" :key="i" class="chip">第 {{ i }} 项</div>
      </LsStagger>
    </div>

    <p class="sec-note">
      目标期望效果：5 个子项依次错峰入场（每项延迟 120ms，淡入 + 上移）；点击重播重置后重新播放；
      验证 stagger 依次入场节奏。
    </p>
  </div>
</template>

<style scoped>
.chip { display: inline-block; margin: 0 8px 8px 0; padding: 10px 18px; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; }
</style>