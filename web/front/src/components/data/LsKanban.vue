<script setup lang="ts">
/**
 * LsKanban · 看板
 * 任务看板。
 */
export interface LsKanbanCard { id: string | number; [key: string]: unknown }
export interface LsKanbanColumn { id: string | number; title: string; cards?: LsKanbanCard[] }

withDefaults(defineProps<{
  columns?: LsKanbanColumn[]
}>(), { columns: () => [] })

const emit = defineEmits<{ (e: 'card-click', card: LsKanbanCard, column: LsKanbanColumn): void }>()
</script>

<template>
  <div class="ls-kb">
    <div v-for="col in columns" :key="col.id" class="ls-kb__col">
      <div class="ls-kb__head">
        <span>{{ col.title }}</span>
        <span class="ls-kb__count">{{ col.cards?.length ?? 0 }}</span>
      </div>
      <div class="ls-kb__body">
        <div
          v-for="card in col.cards"
          :key="card.id"
          class="ls-kb__card"
          @click="emit('card-click', card, col)"
        >
          <slot :card="card" :column="col">{{ card }}</slot>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.ls-kb { display: flex; gap: 12px; align-items: flex-start; overflow-x: auto; }
.ls-kb__col { flex: 0 0 240px; background: var(--bg-deep); border-radius: 4px; padding: 8px; }
.ls-kb__head { display: flex; align-items: center; justify-content: space-between; padding: 4px 6px 8px; font-size: 13px; font-weight: 700; color: var(--heading); }
.ls-kb__count { font-size: 12px; color: var(--muted); font-weight: 600; }
.ls-kb__body { display: flex; flex-direction: column; gap: 8px; }
.ls-kb__card { padding: 10px 12px; font-size: 13px; color: var(--text); background: var(--bg); border: 1px solid var(--border); border-radius: 3px; cursor: pointer; transition: border-color .15s ease; }
.ls-kb__card:hover { border-color: var(--side, var(--core)); }
</style>