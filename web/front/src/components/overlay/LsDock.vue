<script setup lang="ts">
/**
 * LsDock · 停靠栏
 * 快捷操作停靠。
 */
export interface LsDockItem { key: string | number; icon: string; label?: string; badge?: number }

withDefaults(defineProps<{
  items?: LsDockItem[]
  active?: string | number | null
  position?: 'bottom' | 'left' | 'right'
}>(), { items: () => [], active: null, position: 'bottom' })

const emit = defineEmits<{ (e: 'select', key: string | number): void }>()
</script>

<template>
  <div class="ls-dock" :class="`ls-dock--${position}`">
    <button
      v-for="it in items"
      :key="it.key"
      class="ls-dock__item"
      :class="{ 'ls-dock__item--active': it.key === active }"
      type="button"
      :title="it.label"
      @click="emit('select', it.key)"
    >
      <span class="ls-dock__icon">{{ it.icon }}</span>
      <span v-if="it.badge" class="ls-dock__badge">{{ it.badge }}</span>
    </button>
  </div>
</template>

<style scoped>
.ls-dock { display: flex; gap: 8px; padding: 8px; background: var(--card); border: 1px solid var(--border); border-radius: 8px; box-shadow: 0 12px 32px var(--shadow); }
.ls-dock--bottom { flex-direction: row; }
.ls-dock--left, .ls-dock--right { flex-direction: column; }
.ls-dock__item { position: relative; width: 44px; height: 44px; display: flex; align-items: center; justify-content: center; border: none; border-radius: 6px; background: transparent; cursor: pointer; font-size: 20px; }
.ls-dock__item:hover { background: var(--bg-deep); }
.ls-dock__item--active { background: var(--side-soft, var(--bg-deep)); }
.ls-dock__badge { position: absolute; top: 2px; right: 2px; min-width: 15px; height: 15px; padding: 0 4px; font-size: 10px; font-weight: 700; line-height: 15px; text-align: center; color: #fff; background: #dc2626; border-radius: 8px; }
</style>