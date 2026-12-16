<script setup lang="ts">
/**
 * LsKbd · 键盘按键样式
 * 快捷键说明。
 */
withDefaults(defineProps<{
  size?: 'sm' | 'md'
}>(), { size: 'md' })
</script>

<template>
  <kbd class="ls-kbd" :class="`ls-kbd--${size}`"><slot /></kbd>
</template>

<style scoped>
.ls-kbd {
  display: inline-flex; align-items: center; justify-content: center;
  font-family: inherit; font-weight: 600; color: var(--text);
  background: var(--card); border: 1px solid var(--border);
  border-bottom-width: 2px; border-radius: 3px; line-height: 1;
}
.ls-kbd--sm { min-width: 20px; height: 20px; padding: 0 5px; font-size: 11px; }
.ls-kbd--md { min-width: 26px; height: 26px; padding: 0 7px; font-size: 12.5px; }
</style>