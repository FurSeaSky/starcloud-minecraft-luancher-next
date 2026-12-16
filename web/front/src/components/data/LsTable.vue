<script setup lang="ts">
/**
 * LsTable · 数据表格
 * 数据列表。
 */
export interface LsTableColumn {
  key: string
  title: string
  width?: string
  align?: 'left' | 'center' | 'right'
}

withDefaults(defineProps<{
  columns?: LsTableColumn[]
  rows?: Record<string, unknown>[]
  striped?: boolean
  hover?: boolean
}>(), { columns: () => [], rows: () => [], striped: false, hover: true })
</script>

<template>
  <div class="ls-table-wrap">
    <table class="ls-table" :class="{ 'ls-table--striped': striped, 'ls-table--hover': hover }">
      <thead>
        <tr>
          <th
            v-for="(c, i) in columns"
            :key="i"
            :style="{ width: c.width, textAlign: c.align || 'left' }"
          >{{ c.title }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(row, ri) in rows" :key="ri">
          <td v-for="(c, i) in columns" :key="i" :style="{ textAlign: c.align || 'left' }">
            <slot :name="`cell-${c.key}`" :row="row" :value="row[c.key]" :index="ri">
              {{ row[c.key] ?? '—' }}
            </slot>
          </td>
        </tr>
        <tr v-if="!rows.length">
          <td :colspan="columns.length || 1" class="ls-table__empty">暂无数据</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.ls-table-wrap { overflow: auto; border: 1px solid var(--border); border-radius: 4px; }
.ls-table { width: 100%; border-collapse: collapse; font-size: 13px; }
.ls-table th, .ls-table td { padding: 10px 12px; text-align: left; border-bottom: 1px solid var(--border); white-space: nowrap; }
.ls-table th { font-weight: 700; color: var(--heading); background: var(--bg-deep); position: sticky; top: 0; }
.ls-table td { color: var(--text); }
.ls-table--striped tbody tr:nth-child(even) { background: var(--bg-deep); }
.ls-table--hover tbody tr:hover { background: var(--side-soft, var(--bg-deep)); }
.ls-table__empty { text-align: center; color: var(--muted); padding: 24px; }
</style>