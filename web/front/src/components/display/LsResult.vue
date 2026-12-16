<script setup lang="ts">
/**
 * LsResult · 结果展示
 * 提交后、支付后反馈页。
 */
withDefaults(defineProps<{
  status?: 'success' | 'error' | 'warning' | 'info'
  title?: string
  description?: string
}>(), { status: 'success', title: '操作成功', description: '' })

const ICONS: Record<string, string> = { success: '✓', error: '✗', warning: '!', info: 'ℹ' }
</script>

<template>
  <div class="ls-result">
    <span class="ls-result__icon" :class="`ls-result__icon--${status}`">{{ ICONS[status] }}</span>
    <h3 class="ls-result__title">{{ title }}</h3>
    <p v-if="description" class="ls-result__desc">{{ description }}</p>
    <div class="ls-result__actions"><slot /></div>
  </div>
</template>

<style scoped>
.ls-result { display: flex; flex-direction: column; align-items: center; padding: 40px 20px; text-align: center; }
.ls-result__icon {
  width: 60px; height: 60px; display: flex; align-items: center; justify-content: center;
  border-radius: 50%; font-size: 28px; font-weight: 700;
}
.ls-result__icon--success { background: rgba(34, 197, 94, .14); color: #16a34a; }
.ls-result__icon--error { background: rgba(239, 68, 68, .14); color: #dc2626; }
.ls-result__icon--warning { background: rgba(245, 158, 11, .16); color: #d97706; }
.ls-result__icon--info { background: rgba(59, 130, 246, .14); color: #2563eb; }
.ls-result__title { margin: 16px 0 8px; font-size: 18px; font-weight: 700; color: var(--heading); }
.ls-result__desc { margin: 0; font-size: 13px; color: var(--muted); max-width: 360px; }
.ls-result__actions { margin-top: 20px; display: flex; gap: 10px; }
</style>