<script setup lang="ts">
/**
 * LsNotification · 通知卡片
 * 单条通知。
 */
withDefaults(defineProps<{
  title?: string
  content?: string
  time?: string
  unread?: boolean
  icon?: string
  closable?: boolean
}>(), { title: '', content: '', time: '', unread: false, icon: '🔔', closable: false })

const emit = defineEmits<{ (e: 'close'): void; (e: 'click'): void }>()
</script>

<template>
  <div class="ls-ntf" :class="{ 'ls-ntf--unread': unread }" @click="emit('click')">
    <span class="ls-ntf__icon">{{ icon }}</span>
    <div class="ls-ntf__body">
      <span v-if="title" class="ls-ntf__title">{{ title }}</span>
      <span v-if="content" class="ls-ntf__content">{{ content }}</span>
      <span v-if="time" class="ls-ntf__time">{{ time }}</span>
    </div>
    <button v-if="closable" class="ls-ntf__close" type="button" aria-label="关闭" @click.stop="emit('close')">×</button>
  </div>
</template>

<style scoped>
.ls-ntf { display: flex; gap: 10px; padding: 12px 14px; border-radius: 4px; background: var(--card); border: 1px solid var(--border); cursor: pointer; transition: border-color .15s ease; }
.ls-ntf:hover { border-color: var(--side, var(--core)); }
.ls-ntf--unread { background: var(--side-soft, var(--bg-deep)); }
.ls-ntf__icon { flex: none; font-size: 16px; }
.ls-ntf__body { flex: 1; display: flex; flex-direction: column; gap: 2px; }
.ls-ntf__title { font-size: 13.5px; font-weight: 700; color: var(--heading); }
.ls-ntf__content { font-size: 12.5px; color: var(--text); }
.ls-ntf__time { font-size: 11.5px; color: var(--muted); }
.ls-ntf__close { border: none; background: transparent; color: var(--muted); cursor: pointer; font-size: 16px; padding: 0; }
</style>