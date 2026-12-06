<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsTreeCheckbox · 树形多选
 * 权限/分类多选。
 */
export interface LsTreeCheckNode {
  id: string | number
  label: string
  children?: LsTreeCheckNode[]
}

const props = withDefaults(defineProps<{
  nodes?: LsTreeCheckNode[]
  modelValue?: (string | number)[]
  checkStrictly?: boolean
}>(), { nodes: () => [], modelValue: () => [], checkStrictly: false })

const emit = defineEmits<{ (e: 'update:modelValue', v: (string | number)[]): void }>()

const expanded = ref<Set<string | number>>(new Set())
interface FlatNode { node: LsTreeCheckNode; depth: number; parent?: LsTreeCheckNode }

const flat = computed<FlatNode[]>(() => {
  const out: FlatNode[] = []
  const walk = (nodes: LsTreeCheckNode[], depth: number, parent?: LsTreeCheckNode) => {
    for (const n of nodes) {
      out.push({ node: n, depth, parent })
      if (n.children && expanded.value.has(n.id)) walk(n.children, depth + 1, n)
    }
  }
  walk(props.nodes, 0)
  return out
})

function descendants(n: LsTreeCheckNode): LsTreeCheckNode[] {
  const out: LsTreeCheckNode[] = []
  const walk = (nodes: LsTreeCheckNode[]) => nodes.forEach(c => { out.push(c); walk(c.children ?? []) })
  walk(n.children ?? [])
  return out
}

function isChecked(n: LsTreeCheckNode): boolean {
  if (props.checkStrictly) return props.modelValue.includes(n.id)
  const all = [n, ...descendants(n)]
  return all.every(x => props.modelValue.includes(x.id))
}

function isIndeterminate(n: LsTreeCheckNode): boolean {
  if (props.checkStrictly) return false
  const kids = descendants(n)
  if (!kids.length) return false
  const some = kids.some(x => props.modelValue.includes(x.id))
  const all = kids.every(x => props.modelValue.includes(x.id))
  return some && !all
}

function toggleCheck(n: LsTreeCheckNode) {
  const ids = props.checkStrictly ? [n.id] : [n.id, ...descendants(n).map(x => x.id)]
  const set = new Set(props.modelValue)
  const checked = isChecked(n)
  ids.forEach(id => checked ? set.delete(id) : set.add(id))
  emit('update:modelValue', [...set])
}

function toggleExpand(n: LsTreeCheckNode) {
  if (expanded.value.has(n.id)) expanded.value.delete(n.id)
  else expanded.value.add(n.id)
  expanded.value = new Set(expanded.value)
}
</script>

<template>
  <ul class="ls-tc">
    <li v-for="(f, i) in flat" :key="i" :style="{ paddingLeft: `${f.depth * 18}px` }">
      <button v-if="f.node.children?.length" class="ls-tc__expand" type="button" @click="toggleExpand(f.node)">
        {{ expanded.has(f.node.id) ? '▾' : '▸' }}
      </button>
      <span v-else class="ls-tc__spacer" />
      <label class="ls-tc__label">
        <input
          type="checkbox"
          :checked="isChecked(f.node)"
          :indeterminate="isIndeterminate(f.node)"
          @change="toggleCheck(f.node)"
        >
        <span>{{ f.node.label }}</span>
      </label>
    </li>
  </ul>
</template>

<style scoped>
.ls-tc { list-style: none; margin: 0; padding: 0; font-size: 13px; }
.ls-tc li { display: flex; align-items: center; gap: 4px; padding: 4px 0; }
.ls-tc__expand { border: none; background: transparent; cursor: pointer; color: var(--muted); font-size: 12px; padding: 0; width: 18px; }
.ls-tc__spacer { width: 18px; }
.ls-tc__label { display: inline-flex; align-items: center; gap: 6px; cursor: pointer; color: var(--text); }
.ls-tc__label input { accent-color: var(--side, var(--core)); }
</style>