<script setup lang="ts">
/**
 * LsProgressNav · 进度导航
 * 带进度的导航条。
 */
export interface LsProgressNavItem { key: string; label: string }

const props = withDefaults(defineProps<{
  items?: LsProgressNavItem[]
  current?: number
}>(), { items: () => [], current: 0 })

const emit = defineEmits<{ (e: 'select', index: number): void }>()
const percent = (): number => props.items.length ? Math.round((props.current / Math.max(1, props.items.length - 1)) * 100) : 0
</script>

<template>
  <div class="ls-pn">
    <div class="ls-pn__track"><div class="ls-pn__fill" :style="{ width: `${percent()}%` }" /></div>
    <div class="ls-pn__items">
      <button
        v-for="(it, i) in items"
        :key="it.key"
        class="ls-pn__item"
        :class="{ 'ls-pn__item--active': i === current, 'ls-pn__item--done': i < current }"
        type="button"
        @click="emit('select', i)"
      >{{ it.label }}</button>
    </div>
  </div>
</template>

<style scoped>
.ls-pn { display: flex; flex-direction: column; gap: 10px; }
.ls-pn__track { height: 4px; border-radius: 2px; background: var(--bg-deep); overflow: hidden; }
.ls-pn__fill { height: 100%; background: var(--side, var(--core)); transition: width .3s ease; }
.ls-pn__items { display: flex; gap: 6px; flex-wrap: wrap; }
.ls-pn__item {
  padding: 6px 12px; font-family: inherit; font-size: 12.5px; font-weight: 600; border-radius: 3px; cursor: pointer;
  background: transparent; color: var(--muted); border: 1px solid var(--border);
}
.ls-pn__item--done { color: var(--side-text, var(--text)); border-color: var(--side, var(--core)); }
.ls-pn__item--active { color: var(--on-side); background: var(--side, var(--core)); border-color: transparent; }
</style>