<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsText, LsTransition } from '@/components'

const show = ref(true)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">过渡封装</LsText>
    <div class="sec-row">
      <LsButton variant="primary" @click="show = !show">切换显示</LsButton>
    </div>

    <div class="sec-state">
      <LsTransition name="demo" mode="out-in" appear>
        <div v-if="show" class="box">进出场过渡中的元素</div>
      </LsTransition>
    </div>

    <p class="sec-note">
      目标期望效果：点击按钮，元素以淡入淡出 + 位移的方式切换显隐（mode=out-in 先出后入，appear 首次渲染即过渡）；
      验证 Transition 封装与模式切换。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 24px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 4px; font-size: 13px; }
.demo-enter-active, .demo-leave-active { transition: opacity .3s ease, transform .3s ease; }
.demo-enter-from, .demo-leave-to { opacity: 0; transform: translateY(8px); }
</style>