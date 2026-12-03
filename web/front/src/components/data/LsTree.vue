<script setup lang="ts">
import { ref, watch } from 'vue'
import LsTreeItem from './LsTreeItem.vue'

/**
 * LsTree · 树
 * 层级数据展示：展开/收起 + 单选；自定义行经 #item 覆写。
 */
export interface LsTreeNode {
  key: string
  label: string
  children?: LsTreeNode[]
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  data: LsTreeNode[]
  selectedKey?: string | null
  defaultExpandedKeys?: string[]
}>(), {
  selectedKey: null,
  defaultExpandedKeys: () => [],
})

const emit = defineEmits<{
  (e: 'update:selectedKey', v: string | null): void
  (e: 'select', node: LsTreeNode): void
  (e: 'toggle', node: LsTreeNode, expanded: boolean): void
}>()

const expanded = ref<Set<string>>(new Set(props.defaultExpandedKeys))
watch(() => props.defaultExpandedKeys, (keys) => {
  expanded.value = new Set(keys)
})

function toggle(node: LsTreeNode) {
  const next = new Set(expanded.value)
  const on = !next.has(node.key)
  if (on) next.add(node.key)
  else next.delete(node.key)
  expanded.value = next
  emit('toggle', node, on)
}
function select(node: LsTreeNode) {
  if (node.disabled) return
  emit('update:selectedKey', node.key)
  emit('select', node)
}
</script>

<template>
  <div class="ls-tree" role="tree">
    <LsTreeItem
      v-for="node in data"
      :key="node.key"
      :node="node"
      :depth="0"
      :selected-key="selectedKey"
      :expanded="expanded"
      @select="select"
      @toggle="toggle"
    >
      <template #item="{ node: n }">
        <slot name="item" :node="n" />
      </template>
    </LsTreeItem>
  </div>
</template>

<style scoped>
.ls-tree {
  margin: 10px 0;
  font-size: 13px;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 8px;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}
</style>
