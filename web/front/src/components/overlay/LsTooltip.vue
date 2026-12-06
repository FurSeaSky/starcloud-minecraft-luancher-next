<script setup lang="ts">
/**
 * LsTooltip · 文字提示
 * 悬停提示。
 */
withDefaults(defineProps<{
  content?: string
  placement?: 'top' | 'bottom' | 'left' | 'right'
}>(), { content: '', placement: 'top' })
</script>

<template>
  <span class="ls-tt">
    <slot />
    <span class="ls-tt__tip" :class="`ls-tt__tip--${placement}`" role="tooltip">{{ content }}</span>
  </span>
</template>

<style scoped>
.ls-tt { position: relative; display: inline-flex; }
.ls-tt__tip {
  position: absolute; z-index: 1500; padding: 5px 9px; font-size: 12px; white-space: nowrap;
  background: var(--heading); color: var(--card); border-radius: 3px; opacity: 0; pointer-events: none; transition: opacity .15s ease;
}
.ls-tt:hover .ls-tt__tip { opacity: 1; }
.ls-tt__tip--top { bottom: calc(100% + 6px); left: 50%; transform: translateX(-50%); }
.ls-tt__tip--bottom { top: calc(100% + 6px); left: 50%; transform: translateX(-50%); }
.ls-tt__tip--left { right: calc(100% + 6px); top: 50%; transform: translateY(-50%); }
.ls-tt__tip--right { left: calc(100% + 6px); top: 50%; transform: translateY(-50%); }
</style>