<script setup lang="ts">
import { computed } from 'vue'
import qrcode from 'qrcode-generator'

/**
 * LsQrCode · 二维码
 * 分享、扫码。
 */
const props = withDefaults(defineProps<{
  value: string
  size?: number
  errorLevel?: 'L' | 'M' | 'Q' | 'H'
}>(), { size: 160, errorLevel: 'M' })

const dataUrl = computed(() => {
  const qr = qrcode(0, props.errorLevel)
  qr.addData(props.value)
  qr.make()
  return qr.createDataURL(8, 2)
})
</script>

<template>
  <img class="ls-qrcode" :src="dataUrl" :width="size" :height="size" :alt="value">
</template>

<style scoped>
.ls-qrcode { display: inline-block; image-rendering: pixelated; border: 1px solid var(--border); border-radius: 3px; padding: 4px; background: #fff; }
</style>