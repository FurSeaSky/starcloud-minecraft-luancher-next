<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsBarcodeScanner · 条码扫描
 * 摄像头扫描入口（需接入解码库）。
 */
const emit = defineEmits<{ (e: 'result', text: string): void; (e: 'error', err: unknown): void }>()
const scanning = ref(false)

function start() { scanning.value = true }
function stop() { scanning.value = false }
function submit(text: string) { emit('result', text); scanning.value = false }
</script>

<template>
  <div class="ls-bcs">
    <div class="ls-bcs__view">
      <slot v-if="scanning" :stop="stop" :submit="submit" />
      <slot v-else name="placeholder" />
    </div>
    <slot name="trigger" :start="start" :stop="stop" :scanning="scanning" />
  </div>
</template>

<style scoped>
.ls-bcs__view { min-height: 160px; border: 1px dashed var(--border); border-radius: 4px; display: flex; align-items: center; justify-content: center; }
</style>