<script setup lang="ts">
import { ref } from 'vue'
import { LsQrCodeScanner, LsText } from '@/components'

const result = ref('')
</script>

<template>
  <div class="sec">
    <LsText variant="h3">扫码</LsText>
    <div class="sec-state">
      <LsQrCodeScanner @result="r => result = r">
        <template #default="{ stop, submit }">
          <div class="view">
            <p style="margin: 0 0 10px">摄像头扫描区（此处为模拟）</p>
            <button class="btn" type="button" @click="submit('https://starcloud.example/qr/result')">模拟识别结果</button>
            <button class="btn" type="button" @click="stop">停止</button>
          </div>
        </template>
        <template #placeholder><div class="ph">未开始扫描</div></template>
        <template #trigger="{ start, scanning }">
          <button class="btn" type="button" @click="start" :disabled="scanning">{{ scanning ? '扫描中…' : '开始扫描' }}</button>
        </template>
      </LsQrCodeScanner>
      <p class="out">识别结果：{{ result || '—' }}</p>
    </div>

    <p class="sec-note">
      目标期望效果：点击「开始扫描」进入扫描态（显示取景区），「模拟识别结果」触发 result 回调并停止；
      验证扫码入口的 start/stop/submit 与 result 事件。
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