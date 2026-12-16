<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsPaginationMini · 迷你分页
 * 紧凑翻页。
 */
const props = withDefaults(defineProps<{
  total?: number
  page?: number
  pageSize?: number
}>(), { total: 0, page: 1, pageSize: 10 })

const emit = defineEmits<{ (e: 'update:page', v: number): void }>()
const totalPages = computed(() => Math.max(1, Math.ceil(props.total / props.pageSize)))
</script>

<template>
  <div class="ls-pm">
    <button class="ls-pm__btn" type="button" :disabled="page <= 1" @click="emit('update:page', page - 1)">‹</button>
    <span class="ls-pm__info">{{ page }} / {{ totalPages }}</span>
    <button class="ls-pm__btn" type="button" :disabled="page >= totalPages" @click="emit('update:page', page + 1)">›</button>
  </div>
</template>

<style scoped>
.ls-pm { display: inline-flex; align-items: center; gap: 8px; }
.ls-pm__btn {
  width: 28px; height: 28px; font-family: inherit; font-size: 14px; font-weight: 700; border-radius: 3px;
  cursor: pointer; background: transparent; color: var(--text); border: 1px solid var(--border);
}
.ls-pm__btn:disabled { opacity: .4; cursor: not-allowed; }
.ls-pm__info { font-size: 12.5px; color: var(--muted); font-variant-numeric: tabular-nums; }
</style>