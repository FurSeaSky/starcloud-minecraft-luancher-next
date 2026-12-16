<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsPivotTable · 透视表
 * 行列聚合。
 */
export interface LsPivotRow { [key: string]: string | number }

const props = withDefaults(defineProps<{
  rows?: LsPivotRow[]
  rowKey?: string
  colKey?: string
  valueKey?: string
}>(), { rows: () => [], rowKey: '', colKey: '', valueKey: '' })

const rowLabels = computed(() => [...new Set(props.rows.map(r => String(r[props.rowKey])))])
const colLabels = computed(() => [...new Set(props.rows.map(r => String(r[props.colKey])))])

const grid = computed(() => {
  const m = new Map<string, number>()
  for (const r of props.rows) {
    const k = `${r[props.rowKey]}|${r[props.colKey]}`
    m.set(k, (m.get(k) ?? 0) + Number(r[props.valueKey] ?? 0))
  }
  return m
})

const totals = computed(() => {
  const m = new Map<string, number>()
  for (const r of props.rows) {
    const k = String(r[props.rowKey])
    m.set(k, (m.get(k) ?? 0) + Number(r[props.valueKey] ?? 0))
  }
  return m
})
</script>

<template>
  <div class="ls-pivot-wrap">
    <table class="ls-pivot">
      <thead>
        <tr>
          <th>{{ rowKey }}</th>
          <th v-for="c in colLabels" :key="c">{{ c }}</th>
          <th>合计</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="r in rowLabels" :key="r">
          <td>{{ r }}</td>
          <td v-for="c in colLabels" :key="c">{{ grid.get(`${r}|${c}`) ?? 0 }}</td>
          <td>{{ totals.get(r) ?? 0 }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.ls-pivot-wrap { overflow: auto; border: 1px solid var(--border); border-radius: 4px; }
.ls-pivot { width: 100%; border-collapse: collapse; font-size: 13px; }
.ls-pivot th, .ls-pivot td { padding: 9px 12px; text-align: left; border-bottom: 1px solid var(--border); }
.ls-pivot th { font-weight: 700; color: var(--heading); background: var(--bg-deep); }
.ls-pivot td { color: var(--text); font-variant-numeric: tabular-nums; }
</style>