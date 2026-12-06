<script setup lang="ts">
/**
 * LsHelperText · 字段辅助说明文本
 * 输入提示、格式说明。
 */
withDefaults(defineProps<{
  /** error | success | info */
  tone?: 'info' | 'error' | 'success'
}>(), { tone: 'info' })
</script>

<template>
  <p class="ls-helper" :class="`ls-helper--${tone}`"><slot /></p>
</template>

<style scoped>
.ls-helper {
  font-size: 11.5px;
  line-height: 1.6;
  margin: 5px 0 0;
  color: var(--muted);
  transition: color .35s ease;
}
.ls-helper--error { color: var(--error); }
.ls-helper--success { color: var(--success); }
.ls-helper--info { color: var(--muted); }
</style>