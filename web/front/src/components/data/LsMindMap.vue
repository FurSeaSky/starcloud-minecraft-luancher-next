<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsMindMap · 思维导图
 * 层级大纲。缩进式节点。
 */
export interface LsMindNode {
  id: string | number
  label: string
  children?: LsMindNode[]
}

const props = withDefaults(defineProps<{ nodes?: LsMindNode[] }>(), { nodes: () => [] })

interface FlatNode { node: LsMindNode; depth: number }
const flat = computed<FlatNode[]>(() => {
  const out: FlatNode[] = []
  const walk = (nodes: LsMindNode[], depth: number) => {
    for (const n of nodes) { out.push({ node: n, depth }); walk(n.children ?? [], depth + 1) }
  }
  walk(props.nodes, 0)
  return out
})
</script>

<template>
  <div class="ls-mm">
    <div v-for="(f, i) in flat" :key="i" class="ls-mm__row">
      <span class="ls-mm__bar" :style="{ marginLeft: `${f.depth * 24}px` }" />
      <span class="ls-mm__label" :class="{ 'ls-mm__label--root': f.depth === 0 }">{{ f.node.label }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-mm { padding: 8px 0; }
.ls-mm__row { display: flex; align-items: center; gap: 8px; padding: 4px 0; }
.ls-mm__bar { width: 16px; height: 1px; background: var(--border); flex: none; }
.ls-mm__label { font-size: 13px; color: var(--text); padding: 4px 10px; border-radius: 3px; background: var(--bg-deep); }
.ls-mm__label--root { font-weight: 700; color: var(--heading); background: var(--side-soft, var(--bg-deep)); }
</style>