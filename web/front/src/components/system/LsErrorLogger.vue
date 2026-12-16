<script setup lang="ts">
import { onMounted, onBeforeUnmount } from 'vue'

/**
 * LsErrorLogger · 错误上报封装
 */
export interface LsLoggedError { message: string; source?: string; lineno?: number; colno?: number; stack?: string }

const emit = defineEmits<{ (e: 'error', err: LsLoggedError): void }>()

function onError(e: ErrorEvent) {
  emit('error', { message: e.message, source: e.filename, lineno: e.lineno, colno: e.colno })
}
function onRejection(e: PromiseRejectionEvent) {
  emit('error', { message: String(e.reason) })
}
onMounted(() => {
  window.addEventListener('error', onError)
  window.addEventListener('unhandledrejection', onRejection)
})
onBeforeUnmount(() => {
  window.removeEventListener('error', onError)
  window.removeEventListener('unhandledrejection', onRejection)
})
</script>

<template>
  <div class="ls-errlog" style="display: contents"><slot /></div>
</template>