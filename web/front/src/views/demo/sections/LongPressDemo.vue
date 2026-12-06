<script setup lang="ts">
import { ref } from 'vue'
import { LsLongPress, LsText } from '@/components'

const count = ref(0)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">长按触发</LsText>
    <div class="sec-state">
      <LsLongPress :delay="600" @longpress="count++">
        <div class="box">长按我 600ms 触发</div>
      </LsLongPress>
    </div>
    <p class="sec-note">已触发 {{ count }} 次</p>

    <p class="sec-note">
      目标期望效果：按住盒子持续 600ms（不松手、不滑出）触发 longpress 事件计数 +1；
      提前松开或移出则取消。验证长按阈值与取消逻辑。
    </p>
  </div>
</template>

<style scoped>
.box { display: inline-flex; align-items: center; justify-content: center; padding: 18px 28px; color: #fff; background: var(--side, var(--core)); border-radius: 8px; user-select: none; font-size: 13px; }
</style>