<script setup lang="ts">
/**
 * LsAlert · 警告提示
 * 内联提示。
 */
withDefaults(defineProps<{
  type?: 'info' | 'success' | 'warning' | 'error'
  title?: string
  closable?: boolean
}>(), { type: 'info', title: '', closable: false })

const emit = defineEmits<{ (e: 'close'): void }>()
</script>

<template>
  <div class="ls-alert" :class="`ls-alert--${type}`" role="alert">
    <span v-if="title" class="ls-alert__title">{{ title }}</span>
    <span class="ls-alert__body"><slot /></span>
    <button v-if="closable" class="ls-alert__close" type="button" aria-label="关闭" @click="emit('close')">×</button>
  </div>
</template>

<style scoped>
.ls-alert { display: flex; align-items: flex-start; gap: 10px; padding: 11px 14px; border-radius: 4px; font-size: 13px; border: 1px solid transparent; }
.ls-alert__title { font-weight: 700; }
.ls-alert__body { flex: 1; }
.ls-alert__close { border: none; background: transparent; color: currentColor; cursor: pointer; font-size: 16px; padding: 0; opacity: .7; }
.ls-alert--info { background: rgba(59, 130, 246, .12); color: #2563eb; }
.ls-alert--success { background: rgba(34, 197, 94, .12); color: #16a34a; }
.ls-alert--warning { background: rgba(245, 158, 11, .14); color: #b45309; }
.ls-alert--error { background: rgba(239, 68, 68, .12); color: #dc2626; }
</style>