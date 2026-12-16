<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsPagination · 分页器
 * 列表分页。
 */
const props = withDefaults(defineProps<{
  total?: number
  page?: number
  pageSize?: number
}>(), { total: 0, page: 1, pageSize: 10 })

const emit = defineEmits<{ (e: 'update:page', v: number): void }>()

const totalPages = computed(() => Math.max(1, Math.ceil(props.total / props.pageSize)))

const pages = computed<(number | string)[]>(() => {
  const tp = totalPages.value
  const cur = props.page
  const out: (number | string)[] = []
  const push = (n: number) => out.push(n)
  if (tp <= 7) { for (let i = 1; i <= tp; i++) push(i); return out }
  push(1)
  if (cur > 3) out.push('…')
  for (let i = Math.max(2, cur - 1); i <= Math.min(tp - 1, cur + 1); i++) push(i)
  if (cur < tp - 2) out.push('…')
  push(tp)
  return out
})

function go(p: number | string) {
  if (typeof p === 'number') emit('update:page', p)
}
</script>

<template>
  <div class="ls-pg">
    <button class="ls-pg__btn" type="button" :disabled="page <= 1" @click="go(page - 1)">‹</button>
    <button
      v-for="(p, i) in pages"
      :key="i"
      class="ls-pg__btn"
      :class="{ 'ls-pg__btn--active': p === page }"
      type="button"
      :disabled="typeof p === 'string'"
      @click="go(p)"
    >{{ p }}</button>
    <button class="ls-pg__btn" type="button" :disabled="page >= totalPages" @click="go(page + 1)">›</button>
  </div>
</template>

<style scoped>
.ls-pg { display: inline-flex; gap: 4px; }
.ls-pg__btn {
  min-width: 32px; height: 32px; padding: 0 8px; font-family: inherit; font-size: 13px; font-weight: 600;
  border-radius: 3px; cursor: pointer; background: transparent; color: var(--text); border: 1px solid var(--border);
}
.ls-pg__btn:hover:not(:disabled):not(.ls-pg__btn--active) { border-color: var(--side, var(--core)); }
.ls-pg__btn:disabled { opacity: .4; cursor: not-allowed; }
.ls-pg__btn--active { background: var(--side, var(--core)); color: var(--on-side); border-color: transparent; }
</style>