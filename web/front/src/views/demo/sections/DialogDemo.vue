<script setup lang="ts">
import { ref } from 'vue'
import { LsButton, LsDialog, LsInput, LsText } from '@/components'

const basic = ref(false)
const locked = ref(false)

/* 遮罩 + ESC 均可关闭 */
</script>

<template>
  <div class="sec">
    <LsText variant="h3">基础弹窗</LsText>
    <div class="sec-row">
      <LsButton @click="basic = true">打开弹窗</LsButton>
      <LsButton variant="second" @click="locked = true">锁遮罩弹窗</LsButton>
    </div>

    <LsDialog v-model:open="basic" title="刷机确认">
      <p style="margin: 0 0 12px">即将向设备写入 boot 分区，请确认已备份重要数据。</p>
      <LsInput model-value="" label="输入 YES 以确认" class="sec-field" style="margin-bottom: 0" />
      <template #footer>
        <LsButton variant="ghost" size="sm" @click="basic = false">取消</LsButton>
        <LsButton size="sm" @click="basic = false">确认刷入</LsButton>
      </template>
    </LsDialog>

    <LsDialog v-model:open="locked" title="危险操作" :mask-closable="false" :width="'380px'">
      <p style="margin: 0">遮罩与 ESC 已锁定，只能通过底部按钮关闭。</p>
      <template #footer>
        <LsButton variant="ghost" size="sm" @click="locked = false">我明白了</LsButton>
      </template>
    </LsDialog>
  </div>
</template>
