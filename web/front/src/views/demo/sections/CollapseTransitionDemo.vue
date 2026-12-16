<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsCollapseTransition, LsText } from '@/components'

const open = ref(true)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">高度过渡</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="open = !open">{{ open ? '收起' : '展开' }}</LsButton>
    </div>

    <div class="sec-state">
      <LsCollapseTransition>
        <div v-if="open" class="box">
          <p style="margin: 0 0 8px">可折叠内容：高度与透明度同步过渡。</p>
          <p style="margin: 0">收起时高度归零并淡出，展开时反向。</p>
        </div>
      </LsCollapseTransition>
    </div>

    <p class="sec-note">
      目标期望效果：点击按钮，内容区的高度 0 ↔ 自适应 平滑过渡（约 0.25s），同时透明度渐变；
      验证展开/收起的高度动画。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 16px; background: var(--bg-deep); border-radius: 4px; font-size: 13px; color: var(--text); overflow: hidden; }
</style>

<style>
.ls-ct-active { transition: height .25s ease, opacity .25s ease; overflow: hidden; }
.ls-ct-from { height: 0 !important; opacity: 0; }
</style>