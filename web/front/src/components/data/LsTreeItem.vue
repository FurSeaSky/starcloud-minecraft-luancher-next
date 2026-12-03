<script setup lang="ts">
import type { LsTreeNode } from './LsTree.vue'

/**
 * LsTreeItem · 树节点（LsTree 内部递归组件，不对外导出）
 */
const props = defineProps<{
  node: LsTreeNode
  depth: number
  selectedKey: string | null
  expanded: Set<string>
}>()

const emit = defineEmits<{
  (e: 'select', node: LsTreeNode): void
  (e: 'toggle', node: LsTreeNode): void
}>()

defineSlots<{
  item?: (props: { node: LsTreeNode }) => unknown
}>()

function isOpen() {
  return props.expanded.has(props.node.key)
}
</script>

<template>
  <div class="ls-tree-item">
    <div
      class="ls-tree-item__row"
      :class="{
        'ls-tree-item__row--active': node.key === selectedKey,
        'ls-tree-item__row--disabled': node.disabled,
      }"
      :style="{ paddingLeft: 8 + depth * 18 + 'px' }"
      role="treeitem"
      :aria-expanded="node.children ? isOpen() : undefined"
      @click="node.children ? emit('toggle', node) : emit('select', node)"
    >
      <i
        v-if="node.children"
        class="ls-tree-item__arrow"
        :class="{ 'ls-tree-item__arrow--open': isOpen() }"
      />
      <span v-else class="ls-tree-item__leaf-dot" />
      <slot name="item" :node="node">
        <span class="ls-tree-item__label">{{ node.label }}</span>
      </slot>
    </div>

    <div v-if="node.children && isOpen()" class="ls-tree-item__children" role="group">
      <LsTreeItem
        v-for="child in node.children"
        :key="child.key"
        :node="child"
        :depth="depth + 1"
        :selected-key="selectedKey"
        :expanded="expanded"
        @select="emit('select', $event)"
        @toggle="emit('toggle', $event)"
      >
        <template #item="{ node: n }">
          <slot name="item" :node="n" />
        </template>
      </LsTreeItem>
    </div>
  </div>
</template>

<style scoped>
.ls-tree-item__row {
  display: flex;
  align-items: center;
  gap: 7px;
  padding: 7px 10px;
  padding-right: 10px;
  border-radius: 3px;
  color: var(--text);
  cursor: pointer;
  user-select: none;
  transition: background .15s ease, color .2s ease;
}
.ls-tree-item__row:hover { background: var(--bg-deep); }
.ls-tree-item__row--active {
  background: var(--side, var(--core));
  color: var(--on-side);
}
.ls-tree-item__row--disabled { opacity: .4; pointer-events: none; }

.ls-tree-item__arrow {
  flex-shrink: 0;
  width: 0; height: 0;
  border-left: 5px solid currentColor;
  border-top: 4px solid transparent;
  border-bottom: 4px solid transparent;
  opacity: .6;
  transition: transform .2s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-tree-item__arrow--open { transform: rotate(90deg); }

.ls-tree-item__leaf-dot {
  flex-shrink: 0;
  width: 5px; height: 5px;
  border-radius: 50%;
  background: currentColor;
  opacity: .35;
}

.ls-tree-item__label { transition: color .35s ease; }

.ls-tree-item__children {
  position: relative;
  margin-left: 17px;
  padding-left: 0;
  border-left: 1px solid var(--border);
}
</style>
