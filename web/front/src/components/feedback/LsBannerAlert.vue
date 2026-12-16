<script setup lang="ts">
/**
 * LsBannerAlert · 横幅提示
 * 通栏公告。
 */
withDefaults(defineProps<{
  type?: 'info' | 'success' | 'warning' | 'error'
  closable?: boolean
}>(), { type: 'info', closable: true })

const emit = defineEmits<{ (e: 'close'): void }>()
</script>

<template>
  <div class="ls-ba" :class="`ls-ba--${type}`">
    <span class="ls-ba__body"><slot /></span>
    <button v-if="closable" class="ls-ba__close" type="button" aria-label="关闭" @click="emit('close')">×</button>
  </div>
</template>

<style scoped>
.ls-ba { display: flex; align-items: center; gap: 12px; padding: 10px 16px; font-size: 13px; color: #fff; }
.ls-ba__body { flex: 1; }
.ls-ba__close { border: none; background: transparent; color: inherit; cursor: pointer; font-size: 16px; padding: 0; opacity: .8; }
.ls-ba--info { background: #2563eb; }
.ls-ba--success { background: #16a34a; }
.ls-ba--warning { background: #d97706; }
.ls-ba--error { background: #dc2626; }
</style>