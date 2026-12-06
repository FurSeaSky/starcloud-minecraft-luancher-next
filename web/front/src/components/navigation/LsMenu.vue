<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsMenu · 菜单
 * 纵向菜单（可含子项）。
 */
export interface LsMenuItem { key: string; label: string; icon?: string; disabled?: boolean; children?: LsMenuItem[] }

const props = withDefaults(defineProps<{
  items?: LsMenuItem[]
  active?: string | null
}>(), { items: () => [], active: null })

const emit = defineEmits<{ (e: 'update:active', v: string): void }>()

const expanded = ref<Set<string>>(new Set())
interface FlatItem { item: LsMenuItem; depth: number }
const flat = computed<FlatItem[]>(() => {
  const out: FlatItem[] = []
  const walk = (items: LsMenuItem[], depth: number) => {
    for (const it of items) {
      out.push({ item: it, depth })
      if (it.children && expanded.value.has(it.key)) walk(it.children, depth + 1)
    }
  }
  walk(props.items, 0)
  return out
})

function toggle(it: LsMenuItem) {
  if (expanded.value.has(it.key)) expanded.value.delete(it.key)
  else expanded.value.add(it.key)
  expanded.value = new Set(expanded.value)
}

function select(it: LsMenuItem) {
  if (it.children?.length) { toggle(it); return }
  emit('update:active', it.key)
}
</script>

<template>
  <nav class="ls-menu">
    <button
      v-for="(f, i) in flat"
      :key="i"
      class="ls-menu__item"
      :class="{ 'ls-menu__item--active': f.item.key === active }"
      :style="{ paddingLeft: `${12 + f.depth * 16}px` }"
      :disabled="f.item.disabled"
      type="button"
      @click="select(f.item)"
    >
      <span v-if="f.item.icon" class="ls-menu__icon">{{ f.item.icon }}</span>
      <span class="ls-menu__label">{{ f.item.label }}</span>
      <span v-if="f.item.children?.length" class="ls-menu__arrow">{{ expanded.has(f.item.key) ? '▾' : '▸' }}</span>
    </button>
  </nav>
</template>

<style scoped>
.ls-menu { display: flex; flex-direction: column; gap: 2px; }
.ls-menu__item {
  display: flex; align-items: center; gap: 8px; padding: 9px 12px; font-family: inherit; font-size: 13.5px;
  font-weight: 600; border-radius: 3px; cursor: pointer; text-align: left; background: transparent; color: var(--muted);
  border: none; transition: color .15s ease, background .15s ease;
}
.ls-menu__item:hover:not(:disabled) { color: var(--text); background: var(--bg-deep); }
.ls-menu__item:disabled { opacity: .45; cursor: not-allowed; }
.ls-menu__item--active { color: var(--side-text, var(--text)); background: var(--side-soft, var(--bg-deep)); }
.ls-menu__arrow { margin-left: auto; font-size: 11px; }
</style>