<script setup lang="ts">
/**
 * LsExportButton · 导出 CSV/Excel
 * 数据导出。以 CSV（Excel 可开）落盘。
 */
export interface LsExportRow { [key: string]: string | number }

const props = withDefaults(defineProps<{
  label?: string
  filename?: string
  rows?: LsExportRow[]
  columns?: { key: string; label: string }[]
  disabled?: boolean
}>(), { label: '导出', filename: 'export.csv', rows: () => [], columns: () => [], disabled: false })

function toCsv(): string {
  const cols = props.columns.length ? props.columns : Object.keys(props.rows[0] ?? {}).map(k => ({ key: k, label: k }))
  const head = cols.map(c => `"${c.label}"`).join(',')
  const body = props.rows.map(r => cols.map(c => `"${String(r[c.key] ?? '')}"`).join(',')).join('\n')
  return `\uFEFF${head}\n${body}`
}

function onExport() {
  const blob = new Blob([toCsv()], { type: 'text/csv;charset=utf-8;' })
  const url = URL.createObjectURL(blob)
  const a = document.createElement('a')
  a.href = url
  a.download = props.filename
  a.click()
  URL.revokeObjectURL(url)
}
</script>

<template>
  <button class="ls-ex" type="button" :disabled="disabled || !rows.length" @click="onExport">
    <span class="ls-ex__icon">⇩</span>
    <span v-if="label">{{ label }}</span>
  </button>
</template>

<style scoped>
.ls-ex {
  display: inline-flex; align-items: center; gap: 6px; padding: 8px 14px; font-family: inherit;
  font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer;
  background: var(--side, var(--core)); color: var(--on-side); border: none;
  transition: opacity .2s ease;
}
.ls-ex:hover:not(:disabled) { opacity: .85; }
.ls-ex:disabled { opacity: .45; cursor: not-allowed; }
</style>