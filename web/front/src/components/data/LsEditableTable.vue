<script setup lang="ts">
/**
 * LsEditableTable · 可编辑表格
 * 行内编辑。
 */
export interface LsEditableColumn { key: string; title: string; editable?: boolean }
export interface LsEditableRow { id: string | number; [key: string]: unknown }

const props = withDefaults(defineProps<{
  columns?: LsEditableColumn[]
  rows?: LsEditableRow[]
}>(), { columns: () => [], rows: () => [] })

const emit = defineEmits<{ (e: 'cell-change', row: LsEditableRow, key: string, value: string): void }>()

function onInput(row: LsEditableRow, key: string, ev: Event) {
  emit('cell-change', row, key, (ev.target as HTMLInputElement).value)
}
</script>

<template>
  <div class="ls-et-wrap">
    <table class="ls-et">
      <thead>
        <tr>
          <th v-for="(c, i) in columns" :key="i">{{ c.title }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="row in rows" :key="row.id">
          <td v-for="(c, ci) in columns" :key="ci">
            <input
              v-if="c.editable"
              class="ls-et__input"
              :value="String(row[c.key] ?? '')"
              @input="onInput(row, c.key, $event)"
            >
            <template v-else>{{ row[c.key] }}</template>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.ls-et-wrap { overflow: auto; border: 1px solid var(--border); border-radius: 4px; }
.ls-et { width: 100%; border-collapse: collapse; font-size: 13px; }
.ls-et th, .ls-et td { padding: 8px 10px; text-align: left; border-bottom: 1px solid var(--border); }
.ls-et th { font-weight: 700; color: var(--heading); background: var(--bg-deep); }
.ls-et__input {
  width: 100%; padding: 5px 8px; font: inherit; color: var(--text);
  background: var(--bg); border: 1px solid var(--border); border-radius: 3px; box-sizing: border-box;
}
.ls-et__input:focus { outline: none; border-color: var(--side, var(--core)); }
</style>