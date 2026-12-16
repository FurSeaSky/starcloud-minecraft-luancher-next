<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsPermissionGate, LsText } from '@/components'

const granted = ref<string[]>(['read'])
</script>

<template>
  <div class="sec">
    <LsText variant="h3">权限控制</LsText>
    <div class="sec-row">
      <LsButton size="sm" variant="second" @click="granted = ['read']">仅 read</LsButton>
      <LsButton size="sm" variant="second" @click="granted = ['read', 'write']">read+write</LsButton>
      <LsButton size="sm" variant="second" @click="granted = []">无权限</LsButton>
    </div>

    <div class="sec-state">
      <LsPermissionGate required="read" :granted="granted">
        <div class="box">需要 read 权限（every 模式）</div>
        <template #denied><div class="box box--denied">无权访问</div></template>
      </LsPermissionGate>
      <LsPermissionGate :required="['read', 'write']" :granted="granted" :any="true" style="margin-top: 10px">
        <div class="box">read 或 write 任一即可（any 模式）</div>
        <template #denied><div class="box box--denied">任一都不满足</div></template>
      </LsPermissionGate>
    </div>

    <p class="sec-note">
      目标期望效果：切换 granted 列表观察两块内容的显隐——every 模式需全部满足，any 模式满足其一即可；
      无权限时渲染 denied 插槽。验证权限控制渲染。
    </p>
  </div>
</template>

<style scoped>
.box { padding: 14px; text-align: center; color: #fff; background: var(--side, var(--core)); border-radius: 6px; font-size: 13px; }
.box--denied { color: var(--text); background: var(--bg-deep); }
</style>