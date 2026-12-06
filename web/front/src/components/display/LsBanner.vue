<script setup lang="ts">
/**
 * LsBanner · 横向横幅
 * 活动、公告。
 */
withDefaults(defineProps<{
  title?: string
  description?: string
  icon?: string
  tone?: 'default' | 'accent' | 'success' | 'warning' | 'error'
  closable?: boolean
}>(), { title: '', description: '', icon: '', tone: 'default', closable: false })

const emit = defineEmits<{ (e: 'close'): void }>()
</script>

<template>
  <div class="ls-banner" :class="`ls-banner--${tone}`" role="banner">
    <span v-if="icon" class="ls-banner__icon">{{ icon }}</span>
    <div class="ls-banner__body">
      <div v-if="title" class="ls-banner__title">{{ title }}</div>
      <div v-if="description" class="ls-banner__desc">{{ description }}</div>
    </div>
    <div class="ls-banner__actions"><slot name="actions" /></div>
    <button v-if="closable" class="ls-banner__close" type="button" @click="emit('close')">×</button>
  </div>
</template>

<style scoped>
.ls-banner {
  display: flex; align-items: flex-start; gap: 12px; padding: 12px 14px;
  border-radius: 4px; background: var(--bg-deep); border: 1px solid var(--border);
}
.ls-banner__icon { font-size: 18px; flex-shrink: 0; }
.ls-banner__body { flex: 1; min-width: 0; }
.ls-banner__title { font-size: 13.5px; font-weight: 700; color: var(--heading); }
.ls-banner__desc { font-size: 12.5px; color: var(--muted); margin-top: 2px; }
.ls-banner__actions { display: flex; gap: 8px; align-items: center; }
.ls-banner__close { border: none; background: none; color: var(--muted); font-size: 16px; cursor: pointer; padding: 0; }
.ls-banner--accent { background: var(--side-soft, var(--bg-deep)); border-color: var(--side, var(--core)); }
.ls-banner--success { background: rgba(34, 197, 94, .1); border-color: rgba(34, 197, 94, .4); }
.ls-banner--warning { background: rgba(245, 158, 11, .1); border-color: rgba(245, 158, 11, .4); }
.ls-banner--error { background: rgba(239, 68, 68, .1); border-color: rgba(239, 68, 68, .4); }
</style>