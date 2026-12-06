<script setup lang="ts">
/**
 * LsReactionBar · 表情回应条
 * 内容情绪反馈。
 */
export interface LsReactionItem { key: string; emoji: string; count: number }

withDefaults(defineProps<{
  items?: LsReactionItem[]
  active?: string | null
}>(), { items: () => [], active: null })

const emit = defineEmits<{ (e: 'update:active', v: string): void; (e: 'react', key: string): void }>()
</script>

<template>
  <div class="ls-rb">
    <button
      v-for="it in items"
      :key="it.key"
      class="ls-rb__item"
      :class="{ 'ls-rb__item--active': it.key === active }"
      type="button"
      @click="emit('react', it.key); emit('update:active', it.key)"
    >
      <span class="ls-rb__emoji">{{ it.emoji }}</span>
      <span class="ls-rb__count">{{ it.count }}</span>
    </button>
  </div>
</template>

<style scoped>
.ls-rb { display: inline-flex; gap: 6px; }
.ls-rb__item {
  display: inline-flex; align-items: center; gap: 5px; padding: 5px 12px; border-radius: 999px;
  background: var(--bg-deep); border: 1px solid var(--border); cursor: pointer; font-family: inherit;
}
.ls-rb__item--active { border-color: var(--side, var(--core)); background: var(--side-soft, var(--bg-deep)); }
.ls-rb__emoji { font-size: 15px; }
.ls-rb__count { font-size: 12.5px; font-weight: 600; color: var(--muted); }
</style>