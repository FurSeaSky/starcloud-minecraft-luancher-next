<script setup lang="ts">
/**
 * LsSkipLink · 跳转链接
 * 键盘无障碍跳过导航。
 */
withDefaults(defineProps<{
  target?: string
  label?: string
}>(), { target: '#main', label: '跳到主要内容' })
</script>

<template>
  <a class="ls-skip" :href="target">{{ label }}</a>
</template>

<style scoped>
.ls-skip {
  position: absolute; left: -9999px; top: 0; padding: 10px 16px; background: var(--side, var(--core));
  color: var(--on-side); font-size: 13px; font-weight: 600; border-radius: 0 0 3px 0; z-index: 300; text-decoration: none;
}
.ls-skip:focus { left: 0; }
</style>