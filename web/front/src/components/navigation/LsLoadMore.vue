<script setup lang="ts">
/**
 * LsLoadMore · 加载更多
 * 列表增量加载。
 */
withDefaults(defineProps<{
  loading?: boolean
  finished?: boolean
  label?: string
  finishedLabel?: string
}>(), { loading: false, finished: false, label: '加载更多', finishedLabel: '没有更多了' })

const emit = defineEmits<{ (e: 'load'): void }>()
</script>

<template>
  <div class="ls-lm">
    <button v-if="!finished" class="ls-lm__btn" type="button" :disabled="loading" @click="emit('load')">
      <span v-if="loading" class="ls-lm__spinner" />
      {{ loading ? '加载中…' : label }}
    </button>
    <span v-else class="ls-lm__end">{{ finishedLabel }}</span>
  </div>
</template>

<style scoped>
.ls-lm { display: flex; justify-content: center; padding: 16px 0; }
.ls-lm__btn {
  display: inline-flex; align-items: center; gap: 8px; padding: 8px 20px; font-family: inherit; font-size: 13px;
  font-weight: 600; border-radius: 3px; cursor: pointer; background: transparent; color: var(--side-text, var(--text));
  border: 1px solid var(--side, var(--core));
}
.ls-lm__btn:disabled { opacity: .7; cursor: wait; }
.ls-lm__spinner {
  width: 12px; height: 12px; border: 2px solid currentColor; border-top-color: transparent; border-radius: 50%;
  animation: ls-lm-spin .8s linear infinite;
}
.ls-lm__end { font-size: 13px; color: var(--muted); }
@keyframes ls-lm-spin { to { transform: rotate(360deg); } }
</style>