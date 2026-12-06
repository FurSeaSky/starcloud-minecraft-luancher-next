<script setup lang="ts">
/**
 * LsRequiredMark · 必填星号标记
 * 表单项必填标识。
 */
withDefaults(defineProps<{
  hidden?: boolean
}>(), { hidden: false })
</script>

<template>
  <i v-if="!hidden" class="ls-req" aria-label="必填">*</i>
</template>

<style scoped>
.ls-req {
  font-style: normal;
  color: var(--error);
  font-weight: 700;
  font-size: 1em;
  line-height: 1;
}
</style>