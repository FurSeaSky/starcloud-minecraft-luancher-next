<script setup lang="ts">
/**
 * LsPrintButton · 打印触发
 * 报表、票据。
 */
withDefaults(defineProps<{
  label?: string
  disabled?: boolean
}>(), { label: '打印', disabled: false })

function onPrint() { window.print() }
</script>

<template>
  <button class="ls-pb" type="button" :disabled="disabled" @click="onPrint">
    <span class="ls-pb__icon">🖨</span>
    <span v-if="label">{{ label }}</span>
  </button>
</template>

<style scoped>
.ls-pb {
  display: inline-flex; align-items: center; gap: 6px; padding: 8px 14px; font-family: inherit;
  font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer;
  background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core));
  transition: opacity .2s ease;
}
.ls-pb:hover:not(:disabled) { opacity: .82; }
.ls-pb:disabled { opacity: .45; cursor: not-allowed; }
.ls-pb__icon { font-size: 14px; }
</style>