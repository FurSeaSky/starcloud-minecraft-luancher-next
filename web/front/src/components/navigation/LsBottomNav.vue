<script setup lang="ts">
/**
 * LsBottomNav · 底部导航
 * 移动端底栏。
 */
export interface LsBottomNavItem { key: string; label: string; icon?: string; badge?: number; disabled?: boolean }

withDefaults(defineProps<{
  items?: LsBottomNavItem[]
  active?: string | null
}>(), { items: () => [], active: null })

const emit = defineEmits<{ (e: 'update:active', v: string): void }>()
</script>

<template>
  <nav class="ls-bn">
    <button
      v-for="item in items"
      :key="item.key"
      class="ls-bn__item"
      :class="{ 'ls-bn__item--active': item.key === active }"
      :disabled="item.disabled"
      type="button"
      @click="emit('update:active', item.key)"
    >
      <span class="ls-bn__icon">
        {{ item.icon }}
        <i v-if="item.badge" class="ls-bn__badge">{{ item.badge }}</i>
      </span>
      <span class="ls-bn__label">{{ item.label }}</span>
    </button>
  </nav>
</template>

<style scoped>
.ls-bn {
  display: flex; border-top: 1px solid var(--border); background: var(--card); padding: 4px 0;
  position: fixed; left: 0; right: 0; bottom: 0; z-index: 90;
}
.ls-bn__item { flex: 1; display: flex; flex-direction: column; align-items: center; gap: 3px; padding: 6px 0; border: none; background: transparent; cursor: pointer; color: var(--muted); font-family: inherit; }
.ls-bn__item--active { color: var(--side-text, var(--text)); }
.ls-bn__item:disabled { opacity: .45; cursor: not-allowed; }
.ls-bn__icon { position: relative; font-size: 18px; }
.ls-bn__badge {
  position: absolute; top: -6px; right: -10px; min-width: 14px; height: 14px; padding: 0 4px; border-radius: 7px;
  background: #e11d48; color: #fff; font-size: 10px; font-weight: 700; font-style: normal; display: flex; align-items: center; justify-content: center;
}
.ls-bn__label { font-size: 11px; font-weight: 600; }
</style>