<script setup lang="ts">
/**
 * LsListCard · 列表项卡片
 * 通用列表。
 */
withDefaults(defineProps<{
  title?: string
  description?: string
  trailing?: string
  clickable?: boolean
}>(), { title: '', description: '', trailing: '', clickable: false })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <div
    class="ls-lc"
    :class="{ 'ls-lc--clickable': clickable }"
    @click="clickable && emit('click', $event)"
  >
    <div class="ls-lc__main">
      <div v-if="title" class="ls-lc__title">{{ title }}</div>
      <div v-if="description" class="ls-lc__desc">{{ description }}</div>
    </div>
    <div class="ls-lc__side">
      <span v-if="trailing" class="ls-lc__trail">{{ trailing }}</span>
      <slot name="extra" />
    </div>
  </div>
</template>

<style scoped>
.ls-lc {
  display: flex; align-items: center; gap: 12px; padding: 12px 14px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
}
.ls-lc--clickable { cursor: pointer; transition: border-color .15s ease; }
.ls-lc--clickable:hover { border-color: var(--side, var(--core)); }
.ls-lc__main { flex: 1; min-width: 0; }
.ls-lc__title { font-size: 14px; font-weight: 600; color: var(--heading); }
.ls-lc__desc { font-size: 12.5px; color: var(--muted); margin-top: 2px; }
.ls-lc__side { display: flex; align-items: center; gap: 8px; }
.ls-lc__trail { font-size: 12px; color: var(--muted); }
</style>