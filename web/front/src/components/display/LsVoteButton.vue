<script setup lang="ts">
/**
 * LsVoteButton · 投票按钮（赞/踩）
 * 内容反馈。
 */
const props = withDefaults(defineProps<{
  value?: 'up' | 'down' | null
  upCount?: number
  downCount?: number
}>(), { value: null, upCount: 0, downCount: 0 })

const emit = defineEmits<{ (e: 'update:value', v: 'up' | 'down' | null): void; (e: 'vote', v: 'up' | 'down' | null): void }>()

function vote(v: 'up' | 'down') {
  const next = props.value === v ? null : v
  emit('update:value', next)
  emit('vote', next)
}
</script>

<template>
  <div class="ls-vote">
    <button class="ls-vote__btn" :class="{ 'ls-vote__btn--on': value === 'up' }" type="button" @click="vote('up')">
      <span>▲</span><span class="ls-vote__n">{{ upCount }}</span>
    </button>
    <button class="ls-vote__btn" :class="{ 'ls-vote__btn--on': value === 'down' }" type="button" @click="vote('down')">
      <span>▼</span><span class="ls-vote__n">{{ downCount }}</span>
    </button>
  </div>
</template>

<style scoped>
.ls-vote { display: inline-flex; flex-direction: column; gap: 2px; }
.ls-vote__btn {
  display: inline-flex; align-items: center; gap: 8px; padding: 6px 10px; font-family: inherit;
  font-size: 12px; font-weight: 700; border-radius: 3px; cursor: pointer;
  background: transparent; color: var(--muted); border: 1px solid var(--border); transition: color .15s ease, border-color .15s ease;
}
.ls-vote__btn:hover { color: var(--text); }
.ls-vote__btn--on { color: var(--side-text, var(--text)); border-color: var(--side, var(--core)); }
.ls-vote__n { font-variant-numeric: tabular-nums; }
</style>