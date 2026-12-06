<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsSortable · 拖拽排序列表
 */
export interface LsSortableItem { id: string | number; label: string }

const props = withDefaults(defineProps<{
  items?: LsSortableItem[]
}>(), { items: () => [] })

const emit = defineEmits<{ (e: 'update:items', v: LsSortableItem[]): void }>()
const dragId = ref<string | number | null>(null)

function onStart(id: string | number) { dragId.value = id }
function onDrop(id: string | number) {
  const from = props.items.findIndex(i => i.id === dragId.value)
  const to = props.items.findIndex(i => i.id === id)
  if (from < 0 || to < 0 || from === to) return
  const next = [...props.items]
  const [moved] = next.splice(from, 1)
  next.splice(to, 0, moved)
  emit('update:items', next)
  dragId.value = null
}
</script>

<template>
  <ul class="ls-sort">
    <li
      v-for="it in items"
      :key="it.id"
      class="ls-sort__item"
      draggable="true"
      @dragstart="onStart(it.id)"
      @dragover.prevent
      @drop="onDrop(it.id)"
    >
      <span class="ls-sort__handle">⠿</span>
      <span>{{ it.label }}</span>
    </li>
  </ul>
</template>

<style scoped>
.ls-sort { list-style: none; margin: 0; padding: 0; }
.ls-sort__item { display: flex; align-items: center; gap: 10px; padding: 10px 12px; margin-bottom: 6px; background: var(--card); border: 1px solid var(--border); border-radius: 4px; cursor: grab; font-size: 13px; color: var(--text); }
.ls-sort__handle { color: var(--muted); }
</style>