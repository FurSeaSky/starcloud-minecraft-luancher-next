<script setup lang="ts">
import { ref } from 'vue'
import { LsBarcodeScanner, LsText } from '@/components'

const result = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">条码扫描</LsText>
    <div class="sec-state">
      <LsBarcodeScanner @result="r => result = r">
        <template #default="{ stop, submit }">
          <div class="view">
            <p style="margin: 0 0 10px">条码扫描区（此处为模拟）</p>
            <button class="btn" type="button" @click="submit('6901234567890')">模拟识别条码</button>
            <button class="btn" type="button" @click="stop">停止</button>
          </div>
        </template>
        <template #placeholder><div class="ph">未开始扫描</div></template>
        <template #trigger="{ start, scanning }">
          <button class="btn" type="button" @click="start" :disabled="scanning">{{ scanning ? '扫描中…' : '开始扫描' }}</button>
        </template>
      </LsBarcodeScanner>
      <p class="out">识别结果：{{ result || '—' }}</p>
    </div>

    <p class="sec-note">
      目标期望效果：与扫码组件一致的 start/stop/submit 交互，「模拟识别条码」返回 EAN-13 编码并停止；
      验证条码扫描入口。
    </p>
  </div>
</template>

<style scoped>
.view { text-align: center; font-size: 12.5px; color: var(--text); }
.ph { padding: 60px 0; text-align: center; font-size: 12.5px; color: var(--muted); }
.btn { margin: 4px; padding: 7px 12px; font-family: inherit; font-size: 12.5px; color: var(--text); background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: pointer; }
.btn:disabled { opacity: .5; cursor: not-allowed; }
.out { margin: 10px 0 0; font-size: 13px; color: var(--text); }
</style>