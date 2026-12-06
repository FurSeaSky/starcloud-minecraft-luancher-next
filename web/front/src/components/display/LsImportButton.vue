<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsImportButton · 导入文件
 * 批量录入。
 */
withDefaults(defineProps<{
  label?: string
  accept?: string
  disabled?: boolean
}>(), { label: '导入', accept: '.csv,.xlsx,.xls', disabled: false })

const emit = defineEmits<{ (e: 'import', file: File): void }>()

const input = ref<HTMLInputElement | null>(null)
function pick() { input.value?.click() }
function onChange(ev: Event) {
  const f = (ev.target as HTMLInputElement).files?.[0]
  if (f) emit('import', f)
  ;(ev.target as HTMLInputElement).value = ''
}
</script>

<template>
  <button class="ls-imp" type="button" :disabled="disabled" @click="pick">
    <span class="ls-imp__icon">⇧</span>
    <span v-if="label">{{ label }}</span>
    <input ref="input" class="ls-imp__input" type="file" :accept="accept" @change="onChange">
  </button>
</template>

<style scoped>
.ls-imp {
  position: relative; display: inline-flex; align-items: center; gap: 6px; padding: 8px 14px;
  font-family: inherit; font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer;
  background: transparent; color: var(--side-text, var(--text)); border: 1px solid var(--side, var(--core));
  transition: opacity .2s ease; overflow: hidden;
}
.ls-imp:hover:not(:disabled) { opacity: .82; }
.ls-imp:disabled { opacity: .45; cursor: not-allowed; }
.ls-imp__input { position: absolute; width: 1px; height: 1px; opacity: 0; pointer-events: none; }
</style>