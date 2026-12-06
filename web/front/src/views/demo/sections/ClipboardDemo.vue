<script setup lang="ts">
import { ref } from 'vue'
import { LsClipboard, LsText } from '@/components'

const status = ref('尚未操作')
const err = ref('')
let writeFn: (text: string) => Promise<boolean> = async () => false
let readFn: () => Promise<string> = async () => ''

function onWrite() {
  writeFn('StarCloud 复制内容').then(ok => { status.value = ok ? '已写入剪贴板' : '写入失败' })
}
async function onRead() {
  status.value = (await readFn()) || '读取为空'
}
</script>

<template>
  <div class="sec">
    <LsText variant="h3">剪贴板</LsText>
    <div class="sec-state">
      <LsClipboard @error="e => err = String(e)">
        <template #default="{ read, write }">
          <button class="btn" type="button" @click="writeFn = write; onWrite()">写入剪贴板</button>
          <button class="btn" type="button" @click="readFn = read; onRead()">读取剪贴板</button>
        </template>
      </LsClipboard>
      <p class="out">状态：{{ status }} <span v-if="err" class="err">错误：{{ err }}</span></p>
    </div>

    <p class="sec-note">
      目标期望效果：点击「写入」把文本写入系统剪贴板，「读取」读出剪贴板文本并显示；无权限或非安全上下文触发 error；
      写入后可粘贴到任意输入框验证。验证剪贴板读写。
    </p>
  </div>
</template>

<style scoped>
.btn { margin-right: 10px; padding: 8px 14px; font-family: inherit; font-size: 13px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: pointer; }
.out { margin: 12px 0 0; font-size: 13px; color: var(--text); }
.err { color: #dc2626; }
</style>