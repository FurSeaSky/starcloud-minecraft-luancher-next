<script setup lang="ts">
import { ref } from 'vue'
import { LsAnimatePresence, LsButton, LsText } from '@/components'

const show = ref(true)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">存在动画</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="show = !show">切换存在</LsButton>
    </div>

    <div class="sec-state">
      <LsAnimatePresence name="demo">
        <div v-if="show" class="box">条件渲染进出场元素</div>
      </LsAnimatePresence>
    </div>

    <p class="sec-note">
      目标期望效果：元素条件渲染（v-if）时带淡入淡出进出场（appear 首次也过渡）；
      点击按钮观察消失/出现的过渡。验证存在动画封装。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
.demo-enter-active, .demo-leave-active { transition: opacity .3s ease; }
.demo-enter-from, .demo-leave-to { opacity: 0; }
</style>