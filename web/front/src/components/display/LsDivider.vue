<script setup lang="ts">
/**
 * LsDivider · 内容分隔线
 * 区块视觉分隔。
 */
withDefaults(defineProps<{
  vertical?: boolean
  dashed?: boolean
  label?: string
}>(), { vertical: false, dashed: false, label: '' })
</script>

<template>
  <div
    class="ls-div"
    :class="{ 'ls-div--v': vertical, 'ls-div--dashed': dashed }"
    role="separator"
    :aria-orientation="vertical ? 'vertical' : 'horizontal'"
  >
    <span v-if="label" class="ls-div__label">{{ label }}</span>
  </div>
</template>

<style scoped>
.ls-div { display: flex; align-items: center; gap: 12px; width: 100%; margin: 14px 0; }
.ls-div::before, .ls-div::after { content: ''; flex: 1; height: 1px; background: var(--border); }
.ls-div:not(:has(.ls-div__label))::after { display: none; }
.ls-div--dashed::before, .ls-div--dashed::after { background-image: linear-gradient(to right, var(--border) 50%, transparent 50%); background-size: 8px 1px; }
.ls-div--v { flex-direction: column; width: auto; height: auto; margin: 0 14px; }
.ls-div--v::before, .ls-div--v::after { width: 1px; height: auto; flex: 1; }
.ls-div__label { font-size: 12px; color: var(--muted); font-weight: 600; white-space: nowrap; }
</style>