<script setup lang="ts">
import { ref } from 'vue'
import { LsAuthGuard, LsButton, LsText } from '@/components'

const authed = ref(false)
</script>

<template>
  <div class="sec">
    <LsText variant="h3">登录守卫</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="authed = !authed">切换登录态：{{ authed ? '已登录' : '未登录' }}</LsButton>
    </div>

    <div class="sec-state">
      <LsAuthGuard :authed="authed" @denied="() => authed = true">
        <div class="box">受保护内容（登录后可见）</div>
        <template #unauthenticated="{ login }">
          <div class="box box--no">
            请先登录
            <button class="btn" type="button" @click="login">点击登录</button>
          </div>
        </template>
      </LsAuthGuard>
    </div>

    <p class="sec-note">
      目标期望效果：未登录显示 unauthenticated 插槽，「点击登录」触发 denied 事件（此处把登录态置真）；
      登录后显示受保护内容。验证登录守卫渲染与事件。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 16px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; }
.box--no { color: var(--text); background: var(--bg-deep); }
.btn { margin-left: 8px; padding: 5px 10px; font-family: inherit; font-size: 12.5px; color: #fff; background: var(--side, var(--core)); border: none; border-radius: 4px; cursor: pointer; }
</style>