<script setup lang="ts">
/**
 * LsErrorText · 字段错误提示文本
 * 校验失败展示。
 */
withDefaults(defineProps<{
  show?: boolean
}>(), { show: true })
</script>

<template>
  <p v-if="show" class="ls-error"><slot /></p>
</template>

<style scoped>
.ls-error {
  font-size: 11.5px;
  line-height: 1.6;
  margin: 5px 0 0;
  color: var(--error);
  font-weight: 600;
  display: flex;
  align-items: center;
  gap: 4px;
}
.ls-error::before {
  content: '!';
  flex: none;
  width: 13px;
  height: 13px;
  border-radius: 50%;
  background: var(--error);
  color: var(--on-side);
  font-size: 9px;
  font-weight: 800;
  display: inline-flex;
  align-items: center;
  justify-content: center;
}
</style>