<script setup lang="ts">
/**
 * LsCornerBadge · 元素角上的提示角标
 * 图标上的红点/数字提醒。
 */
withDefaults(defineProps<{
  count?: number
  max?: number
  dot?: boolean
}>(), { count: 0, max: 99, dot: false })
</script>

<template>
  <span class="ls-cnb">
    <slot />
    <span v-if="dot" class="ls-cnb__dot" />
    <span v-else-if="count > 0" class="ls-cnb__num">{{ count > max ? `${max}+` : count }}</span>
  </span>
</template>

<style scoped>
.ls-cnb { position: relative; display: inline-flex; }
.ls-cnb__dot, .ls-cnb__num {
  position: absolute; top: 0; right: 0; transform: translate(50%, -50%);
  border: 2px solid var(--card); box-sizing: border-box;
}
.ls-cnb__dot { width: 10px; height: 10px; border-radius: 50%; background: #ef4444; }
.ls-cnb__num {
  min-width: 18px; height: 18px; padding: 0 4px; display: inline-flex; align-items: center; justify-content: center;
  font-size: 10px; font-weight: 700; color: #fff; background: #ef4444; border-radius: 999px;
}
</style>