<script setup lang="ts">
/**
 * LsLabel · 表单标签
 * 所有表单项。
 */
withDefaults(defineProps<{
  for?: string
  required?: boolean
}>(), { for: undefined, required: false })
</script>

<template>
  <label class="ls-label" :for="for">
    <i v-if="required" class="ls-label__req">*</i>
    <span class="ls-label__text"><slot /></span>
  </label>
</template>

<style scoped>
.ls-label {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 12.5px;
  font-weight: 600;
  letter-spacing: .02em;
  color: var(--muted);
  margin: 0 0 5px;
  transition: color .35s ease;
}
.ls-label__req {
  font-style: normal;
  color: var(--error);
  font-weight: 700;
}
.ls-label__text { color: inherit; }
</style>