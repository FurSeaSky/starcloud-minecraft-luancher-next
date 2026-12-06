<script setup lang="ts">
/**
 * LsToastStack · 消息堆栈
 * 多条消息叠放。
 */
export interface LsToastItem { id: string | number; type: 'success' | 'warning' | 'error' | 'info'; content: string }

withDefaults(defineProps<{
  items?: LsToastItem[]
}>(), { items: () => [] })

const emit = defineEmits<{ (e: 'close', id: string | number): void }>()
</script>

<template>
  <div class="ls-ts">
    <div v-for="it in items" :key="it.id" class="ls-ts__toast" :class="`ls-ts__toast--${it.type}`">
      <span class="ls-ts__content">{{ it.content }}</span>
      <button class="ls-ts__close" type="button" aria-label="关闭" @click="emit('close', it.id)">×</button>
    </div>
  </div>
</template>

<style scoped>
.ls-ts { display: flex; flex-direction: column; gap: 8px; }
.ls-ts__toast {
  display: flex; align-items: center; gap: 10px; padding: 10px 14px; border-radius: 4px; font-size: 13px;
  color: var(--text); background: var(--card); border: 1px solid var(--border); box-shadow: 0 4px 16px var(--shadow);
}
.ls-ts__toast--success { border-left: 3px solid #16a34a; }
.ls-ts__toast--warning { border-left: 3px solid #d97706; }
.ls-ts__toast--error { border-left: 3px solid #dc2626; }
.ls-ts__toast--info { border-left: 3px solid #2563eb; }
.ls-ts__content { flex: 1; }
.ls-ts__close { border: none; background: transparent; color: var(--muted); cursor: pointer; font-size: 16px; padding: 0; }
</style>