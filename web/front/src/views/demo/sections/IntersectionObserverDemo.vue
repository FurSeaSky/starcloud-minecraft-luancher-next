<script setup lang="ts">
import { ref } from 'vue'
import { LsIntersectionObserver, LsText } from '@/components'

const ratio = ref(0)
function enter(e: IntersectionObserverEntry) { ratio.value = e.intersectionRatio }
function leave() { ratio.value = 0 }
</script>

<template>
  <div class="sec">
    <LsText variant="h3">可见性监听</LsText>
    <div class="sec-state">
      <LsIntersectionObserver :threshold="[0, 0.5, 1]" @enter="enter" @leave="leave">
        <template #default="{ visible: v }">
          <div class="box" :class="{ on: v }">
            当前 {{ v ? '可见' : '不可见' }} · 交叉比例 {{ Math.round(ratio * 100) }}%
          </div>
        </template>
      </LsIntersectionObserver>
    </div>

    <p class="sec-note">
      目标期望效果：观察元素与视口交叉情况（阈值 0/0.5/1），进入时可见、滚出时不可见，实时更新交叉比例；
      滚动页面验证可见性监听。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 20px; text-align: center; background: var(--bg-deep); border-radius: 6px; font-size: 13px; color: var(--text); transition: background .2s; }
.box.on { background: var(--side, var(--core)); color: #fff; }
</style>