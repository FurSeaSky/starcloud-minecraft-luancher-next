<script setup lang="ts">
/**
 * LsHistoryPanel · 历史记录面板
 */
export interface LsHistoryItem { id: string | number; label: string; time?: string }

withDefaults(defineProps<{
  items?: LsHistoryItem[]
}>(), { items: () => [] })

const emit = defineEmits<{ (e: 'restore', item: LsHistoryItem): void }>()
</script>

<template>
  <div class="ls-hp">
    <div class="ls-hp__title">历史记录</div>
    <ul class="ls-hp__list">
      <li v-for="it in items" :key="it.id" class="ls-hp__item">
        <button class="ls-hp__restore" type="button" @click="emit('restore', it)">
          <span>{{ it.label }}</span>
          <span v-if="it.time" class="ls-hp__time">{{ it.time }}</span>
        </button>
      </li>
      <li v-if="!items.length" class="ls-hp__empty">暂无记录</li>
    </ul>
  </div>
</template>

<style scoped>
.ls-hp { border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-hp__title { padding: 10px 12px; font-size: 13px; font-weight: 700; color: var(--heading); background: var(--bg-deep); border-bottom: 1px solid var(--border); }
.ls-hp__list { list-style: none; margin: 0; padding: 0; }
.ls-hp__item { border-bottom: 1px solid var(--border); }
.ls-hp__item:last-child { border-bottom: none; }
.ls-hp__restore { display: flex; width: 100%; justify-content: space-between; gap: 12px; padding: 9px 12px; border: none; background: transparent; cursor: pointer; font-family: inherit; font-size: 13px; color: var(--text); text-align: left; }
.ls-hp__restore:hover { background: var(--bg-deep); }
.ls-hp__time { color: var(--muted); font-size: 12px; }
.ls-hp__empty { padding: 16px; text-align: center; font-size: 12.5px; color: var(--muted); }
</style>