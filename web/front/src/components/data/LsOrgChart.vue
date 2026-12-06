<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsOrgChart · 组织架构图
 * 层级结构。缩进式树。
 */
export interface LsOrgNode {
  id: string | number
  label: string
  meta?: string
  children?: LsOrgNode[]
}

const props = withDefaults(defineProps<{ nodes?: LsOrgNode[] }>(), { nodes: () => [] })

interface FlatNode { node: LsOrgNode; depth: number }
const flat = computed<FlatNode[]>(() => {
  const out: FlatNode[] = []
  const walk = (nodes: LsOrgNode[], depth: number) => {
    for (const n of nodes) { out.push({ node: n, depth }); walk(n.children ?? [], depth + 1) }
  }
  walk(props.nodes, 0)
  return out
})
</script>

<template>
  <div class="ls-org">
    <div v-for="(f, i) in flat" :key="i" class="ls-org__row" :style="{ paddingLeft: `${f.depth * 28}px` }">
      <div class="ls-org__node">
        <span class="ls-org__name">{{ f.node.label }}</span>
        <span v-if="f.node.meta" class="ls-org__meta">{{ f.node.meta }}</span>
      </div>
      <div v-if="f.depth > 0" class="ls-org__connector" :style="{ left: `${f.depth * 28 - 14}px` }" />
    </div>
  </div>
</template>

<style scoped>
.ls-org { position: relative; padding: 4px 0; }
.ls-org__row { position: relative; padding: 6px 0; }
.ls-org__node {
  display: inline-flex; align-items: center; gap: 8px; padding: 8px 14px;
  border: 1px solid var(--border); border-radius: 4px; background: var(--bg);
}
.ls-org__name { font-weight: 700; color: var(--heading); font-size: 13px; }
.ls-org__meta { font-size: 12px; color: var(--muted); }
.ls-org__connector {
  position: absolute; top: 0; bottom: 0; width: 1px; background: var(--border);
}
</style>