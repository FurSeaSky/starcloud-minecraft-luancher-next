<script setup lang="ts">
/**
 * LsDownloadButton · 下载触发
 * 导出文件。
 */
withDefaults(defineProps<{
  href: string
  filename?: string
  label?: string
  disabled?: boolean
}>(), { filename: '', label: '下载', disabled: false })
</script>

<template>
  <a
    class="ls-dl"
    :class="{ 'ls-dl--disabled': disabled }"
    :href="disabled ? undefined : href"
    :download="filename || undefined"
  >
    <span class="ls-dl__icon">↓</span>
    <span v-if="label">{{ label }}</span>
  </a>
</template>

<style scoped>
.ls-dl {
  display: inline-flex; align-items: center; gap: 6px; padding: 8px 14px; font-family: inherit;
  font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer; text-decoration: none;
  background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core));
  transition: opacity .2s ease;
}
.ls-dl:hover { opacity: .82; }
.ls-dl--disabled { opacity: .45; pointer-events: none; }
</style>