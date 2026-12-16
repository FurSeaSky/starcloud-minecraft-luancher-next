<script setup lang="ts">
/**
 * LsFieldset · 语义化字段分组
 * 可访问性表单分组。
 */
withDefaults(defineProps<{
  legend?: string
  disabled?: boolean
}>(), { legend: '', disabled: false })
</script>

<template>
  <fieldset class="ls-fieldset" :disabled="disabled">
    <legend v-if="legend" class="ls-fieldset__legend">{{ legend }}</legend>
    <div class="ls-fieldset__body"><slot /></div>
  </fieldset>
</template>

<style scoped>
.ls-fieldset {
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 14px;
  margin: 12px 0;
  background: var(--card);
  transition: background .35s ease, border-color .35s ease;
}
.ls-fieldset:disabled { opacity: .55; }

.ls-fieldset__legend {
  font-size: 12px;
  font-weight: 700;
  color: var(--muted);
  padding: 0 8px;
  letter-spacing: .02em;
  transition: color .35s ease;
}
.ls-fieldset__body { display: flex; flex-direction: column; gap: 4px; }
</style>