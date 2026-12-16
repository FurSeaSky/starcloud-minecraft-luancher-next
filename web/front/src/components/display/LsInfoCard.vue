<script setup lang="ts">
/**
 * LsInfoCard · 信息卡
 * 详情概览。
 */
withDefaults(defineProps<{
  title?: string
  icon?: string
  tone?: 'default' | 'accent' | 'success' | 'warning' | 'error'
}>(), { title: '', icon: '', tone: 'default' })
</script>

<template>
  <div class="ls-ic" :class="`ls-ic--${tone}`">
    <span v-if="icon" class="ls-ic__icon">{{ icon }}</span>
    <div class="ls-ic__body">
      <div v-if="title" class="ls-ic__title">{{ title }}</div>
      <slot />
    </div>
  </div>
</template>

<style scoped>
.ls-ic {
  display: flex; align-items: flex-start; gap: 12px; padding: 14px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
}
.ls-ic__icon {
  width: 32px; height: 32px; display: inline-flex; align-items: center; justify-content: center;
  border-radius: 3px; background: var(--bg-deep); font-size: 16px; flex-shrink: 0;
}
.ls-ic__title { font-size: 13px; font-weight: 700; color: var(--heading); margin-bottom: 4px; }
.ls-ic--accent .ls-ic__icon { background: var(--side-soft, var(--bg-deep)); color: var(--side-text, var(--text)); }
.ls-ic--success .ls-ic__icon { background: rgba(34, 197, 94, .14); }
.ls-ic--warning .ls-ic__icon { background: rgba(245, 158, 11, .16); }
.ls-ic--error .ls-ic__icon { background: rgba(239, 68, 68, .14); }
</style>