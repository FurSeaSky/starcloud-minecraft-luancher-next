<script setup lang="ts">
/**
 * LsProgressToast · 进度消息
 * 带进度的消息（上传、同步）。
 */
withDefaults(defineProps<{
  visible?: boolean
  label?: string
  value?: number
}>(), { visible: false, label: '', value: 0 })
</script>

<template>
  <div v-if="visible" class="ls-pt">
    <span v-if="label" class="ls-pt__label">{{ label }}</span>
    <div class="ls-pt__track"><div class="ls-pt__fill" :style="{ width: `${Math.min(100, Math.max(0, value))}%` }" /></div>
  </div>
</template>

<style scoped>
.ls-pt { display: flex; flex-direction: column; gap: 6px; padding: 12px 14px; border-radius: 4px; background: var(--card); border: 1px solid var(--border); box-shadow: 0 4px 16px var(--shadow); }
.ls-pt__label { font-size: 13px; color: var(--text); }
.ls-pt__track { height: 6px; border-radius: 3px; background: var(--bg-deep); overflow: hidden; }
.ls-pt__fill { height: 100%; background: var(--side, var(--core)); transition: width .2s ease; }
</style>