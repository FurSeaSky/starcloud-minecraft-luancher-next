<script setup lang="ts">
/**
 * LsShare · 分享按钮/面板
 * 内容分享。优先使用系统分享能力。
 */
const props = withDefaults(defineProps<{
  title?: string
  text?: string
  url?: string
  label?: string
}>(), { title: '', text: '', url: '', label: '分享' })

const emit = defineEmits<{ (e: 'share', payload: { title: string; text: string; url: string }): void }>()

async function onShare() {
  const payload = { title: props.title, text: props.text, url: props.url }
  const nav = navigator as Navigator & { share?: (d: unknown) => Promise<void> }
  if (nav.share) {
    try { await nav.share(payload); return } catch { /* 用户取消 */ }
  }
  emit('share', payload)
}
</script>

<template>
  <button class="ls-share" type="button" @click="onShare">
    <span class="ls-share__icon">↗</span>
    <span v-if="label">{{ label }}</span>
  </button>
</template>

<style scoped>
.ls-share {
  display: inline-flex; align-items: center; gap: 6px; padding: 8px 14px; font-family: inherit;
  font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer;
  background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core));
  transition: opacity .2s ease;
}
.ls-share:hover { opacity: .82; }
</style>