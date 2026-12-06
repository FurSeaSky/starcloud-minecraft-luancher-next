<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsCommandPalette · 命令面板
 * 全局搜索。
 */
export interface LsCommandItem { key: string; label: string; group?: string }

const props = withDefaults(defineProps<{
  items?: LsCommandItem[]
  modelValue?: boolean
  placeholder?: string
}>(), { items: () => [], modelValue: false, placeholder: '输入命令…' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: boolean): void
  (e: 'select', item: LsCommandItem): void
}>()

const q = ref('')
const filtered = computed(() => {
  const s = q.value.trim().toLowerCase()
  if (!s) return props.items
  return props.items.filter(it => it.label.toLowerCase().includes(s))
})

function close() { q.value = ''; emit('update:modelValue', false) }
function pick(item: LsCommandItem) { emit('select', item); close() }
</script>

<template>
  <div v-if="modelValue" class="ls-cp" @click.self="close">
    <div class="ls-cp__panel">
      <input v-model="q" class="ls-cp__input" :placeholder="placeholder" autofocus>
      <ul class="ls-cp__list">
        <li v-for="it in filtered" :key="it.key">
          <button class="ls-cp__item" type="button" @click="pick(it)">
            <span v-if="it.group" class="ls-cp__group">{{ it.group }}</span>
            <span>{{ it.label }}</span>
          </button>
        </li>
        <li v-if="!filtered.length" class="ls-cp__empty">无结果</li>
      </ul>
    </div>
  </div>
</template>

<style scoped>
.ls-cp { position: fixed; inset: 0; background: rgba(0,0,0,.4); display: flex; justify-content: center; padding-top: 12vh; z-index: 200; }
.ls-cp__panel { width: 480px; max-width: 90vw; max-height: 60vh; display: flex; flex-direction: column; background: var(--card); border: 1px solid var(--border); border-radius: 6px; box-shadow: 0 16px 48px var(--shadow); overflow: hidden; }
.ls-cp__input { padding: 14px 16px; font-size: 14px; color: var(--text); background: var(--card); border: none; border-bottom: 1px solid var(--border); outline: none; font-family: inherit; }
.ls-cp__list { list-style: none; margin: 0; padding: 6px; overflow-y: auto; }
.ls-cp__item { display: flex; align-items: center; gap: 8px; width: 100%; padding: 9px 10px; border: none; background: transparent; cursor: pointer; text-align: left; font-family: inherit; font-size: 13.5px; color: var(--text); border-radius: 3px; }
.ls-cp__item:hover { background: var(--bg-deep); }
.ls-cp__group { font-size: 11px; color: var(--muted); background: var(--bg-deep); padding: 2px 8px; border-radius: 999px; }
.ls-cp__empty { padding: 20px; text-align: center; color: var(--muted); font-size: 13px; }
</style>