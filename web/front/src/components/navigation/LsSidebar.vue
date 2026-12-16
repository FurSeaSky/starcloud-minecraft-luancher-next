<script setup lang="ts">
/**
 * LsSidebar · 侧边栏
 * 应用侧栏。
 */
export interface LsSidebarItem { key: string; label: string; icon?: string; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsSidebarItem[]
  active?: string | null
  collapsed?: boolean
  width?: string
}>(), { items: () => [], active: null, collapsed: false, width: '220px' })

const emit = defineEmits<{ (e: 'update:active', v: string): void; (e: 'update:collapsed', v: boolean): void }>()
</script>

<template>
  <aside class="ls-sb" :class="{ 'ls-sb--collapsed': collapsed }" :style="{ width: collapsed ? '64px' : width }">
    <div v-if="$slots.brand" class="ls-sb__brand"><slot name="brand" /></div>
    <nav class="ls-sb__nav">
      <button
        v-for="item in items"
        :key="item.key"
        class="ls-sb__item"
        :class="{ 'ls-sb__item--active': item.key === active }"
        :disabled="item.disabled"
        type="button"
        @click="emit('update:active', item.key)"
      >
        <span v-if="item.icon" class="ls-sb__icon">{{ item.icon }}</span>
        <span v-if="!collapsed" class="ls-sb__label">{{ item.label }}</span>
      </button>
    </nav>
    <button class="ls-sb__toggle" type="button" @click="emit('update:collapsed', !collapsed)">
      {{ collapsed ? '»' : '«' }}
    </button>
  </aside>
</template>

<style scoped>
.ls-sb {
  display: flex; flex-direction: column; height: 100%; background: var(--card); border-right: 1px solid var(--border);
  transition: width .25s ease; box-sizing: border-box;
}
.ls-sb__brand { padding: 16px; }
.ls-sb__nav { flex: 1; display: flex; flex-direction: column; gap: 2px; padding: 8px; }
.ls-sb__item {
  display: flex; align-items: center; gap: 10px; padding: 10px 12px; font-family: inherit; font-size: 13.5px;
  font-weight: 600; border-radius: 3px; cursor: pointer; text-align: left; background: transparent; color: var(--muted);
  border: none; transition: color .15s ease, background .15s ease;
}
.ls-sb__item:hover:not(:disabled) { color: var(--text); background: var(--bg-deep); }
.ls-sb__item:disabled { opacity: .45; cursor: not-allowed; }
.ls-sb__item--active { color: var(--side-text, var(--text)); background: var(--side-soft, var(--bg-deep)); }
.ls-sb__icon { flex: none; }
.ls-sb__label { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.ls-sb__toggle { margin: 8px; padding: 8px; border: 1px solid var(--border); border-radius: 3px; background: transparent; color: var(--muted); cursor: pointer; }
</style>