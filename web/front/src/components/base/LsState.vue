<script setup lang="ts">
/**
 * LsState · 状态容器
 * 决定后代组件继承「倾诉 speak（冷）」还是「包容 hold（暖）」。
 * 与亮暗主题正交：亮/暗由 html.dark 全局控制，本组件不感知。
 */
withDefaults(defineProps<{
  /** 双侧状态：speak 倾诉（冷）| hold 包容（暖） */
  side?: 'speak' | 'hold'
}>(), { side: 'speak' })
</script>

<template>
  <div class="ls-state" :class="`state--${side}`">
    <slot />
  </div>
</template>

<style scoped>
.ls-state {
  position: relative;
  display: block;
}
</style>
