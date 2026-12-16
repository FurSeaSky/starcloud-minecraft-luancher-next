<script setup lang="ts">
/**
 * LsBackButton · 返回按钮
 * 子页返回。
 */
withDefaults(defineProps<{
  disabled?: boolean
  label?: string
}>(), { disabled: false, label: '返回' })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button class="ls-bb" type="button" :disabled="disabled" @click="emit('click', $event)">
    <span class="ls-bb__arrow" aria-hidden="true">‹</span>
    <span>{{ label }}</span>
  </button>
</template>

<style scoped>
.ls-bb {
  display: inline-flex; align-items: center; gap: 6px; padding: 6px 12px;
  font-family: inherit; font-size: 13px; font-weight: 600; color: var(--muted);
  background: transparent; border: 1px solid transparent; border-radius: 3px; cursor: pointer;
  transition: color .15s ease, border-color .15s ease;
}
.ls-bb:hover:not(:disabled) { color: var(--text); }
.ls-bb:disabled { opacity: .45; cursor: not-allowed; }
.ls-bb__arrow { font-size: 18px; line-height: 1; }
</style>