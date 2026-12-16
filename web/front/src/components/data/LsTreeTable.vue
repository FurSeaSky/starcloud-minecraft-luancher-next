<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsTreeTable · 树形表格
 * 层级数据。
 */
export interface LsTreeTableColumn { key: string; title: string; width?: string }
export interface LsTreeTableRow {
  id: string | number
  [key: string]: unknown
  children?: LsTreeTableRow[]
}

const props = withDefaults(defineProps<{
  columns?: LsTreeTableColumn[]
  data?: LsTreeTableRow[]
  rowKey?: string
}>(), { columns: () => [], data: () => [], rowKey: 'id' })

interface FlatRow { row: LsTreeTableRow; depth: number; hasChildren: boolean }
const expanded = ref<Set<string | number>>(new Set())

const flat = computed<FlatRow[]>(() => {
  const out: FlatRow[] = []
  const walk = (rows: LsTreeTableRow[], depth: number) => {
    for (const r of rows) {
      const has = !!(r.children && r.children.length)
      out.push({ row: r, depth, hasChildren: has })
      if (has && expanded.value.has(r[props.rowKey] as string | number)) {
        walk(r.children as LsTreeTableRow[], depth + 1)
      }
    }
  }
  walk(props.data, 0)
  return out
})

function toggle(r: LsTreeTableRow) {
  const k = r[props.rowKey] as string | number
  if (expanded.value.has(k)) expanded.value.delete(k)
  else expanded.value.add(k)
  expanded.value = new Set(expanded.value)
}

function cellVal(row: LsTreeTableRow, key: string): unknown {
  return key === props.rowKey ? row[props.rowKey] : row[key]
}

function isExpanded(r: LsTreeTableRow): boolean {
  return expanded.value.has(r[props.rowKey] as string | number)
}
</script>

<template>
  <div class="ls-tt-wrap">
    <table class="ls-tt">
      <thead>
        <tr>
          <th
            v-for="(c, i) in columns"
            :key="i"
            :style="{ width: c.width }"
          >{{ c.title }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(f, i) in flat" :key="i">
          <td v-for="(c, ci) in columns" :key="ci">
            <span
              v-if="ci === 0"
              class="ls-tt__indent"
              :style="{ paddingLeft: `${f.depth * 18}px` }"
            >
              <button
                v-if="f.hasChildren"
                class="ls-tt__toggle"
                type="button"
                @click="toggle(f.row)"
              >{{ isExpanded(f.row) ? '▾' : '▸' }}</button>
              <span v-else class="ls-tt__leaf" />
              {{ cellVal(f.row, c.key) }}
            </span>
            <template v-else>{{ cellVal(f.row, c.key) }}</template>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.ls-tt-wrap { overflow: auto; border: 1px solid var(--border); border-radius: 4px; }
.ls-tt { width: 100%; border-collapse: collapse; font-size: 13px; }
.ls-tt th, .ls-tt td { padding: 9px 12px; text-align: left; border-bottom: 1px solid var(--border); white-space: nowrap; }
.ls-tt th { font-weight: 700; color: var(--heading); background: var(--bg-deep); }
.ls-tt td { color: var(--text); }
.ls-tt__indent { display: inline-flex; align-items: center; gap: 6px; }
.ls-tt__toggle { border: none; background: transparent; cursor: pointer; color: var(--muted); font-size: 12px; padding: 0; width: 16px; }
.ls-tt__leaf { display: inline-block; width: 16px; }
</style>