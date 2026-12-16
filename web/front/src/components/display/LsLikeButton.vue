<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsLikeButton · 点赞按钮（含动效）
 * 社交互动。
 */
const props = withDefaults(defineProps<{
  liked?: boolean
  count?: number
  label?: string
}>(), { liked: false, count: 0, label: '' })

const emit = defineEmits<{ (e: 'update:liked', v: boolean): void; (e: 'toggle', v: boolean): void }>()

const bump = ref(false)
function toggle() {
  bump.value = false
  requestAnimationFrame(() => { bump.value = true })
  emit('update:liked', !props.liked)
  emit('toggle', !props.liked)
}
</script>

<template>
  <button
    class="ls-like"
    :class="{ 'ls-like--on': liked, 'ls-like--bump': bump }"
    type="button"
    @click="toggle"
  >
    <span class="ls-like__heart">{{ liked ? '♥' : '♡' }}</span>
    <span v-if="label">{{ label }}</span>
    <span v-if="count > 0" class="ls-like__count">{{ count }}</span>
  </button>
</template>

<style scoped>
.ls-like {
  display: inline-flex; align-items: center; gap: 6px; padding: 7px 14px; font-family: inherit;
  font-size: 12.5px; font-weight: 600; border-radius: 999px; cursor: pointer;
  background: transparent; color: var(--muted); border: 1px solid var(--border);
  transition: color .2s ease, border-color .2s ease;
}
.ls-like__heart { font-size: 15px; }
.ls-like--on { color: #e11d48; border-color: rgba(225, 29, 72, .4); }
.ls-like--bump .ls-like__heart { animation: ls-like-pop .3s ease; }
.ls-like__count { font-variant-numeric: tabular-nums; }
@keyframes ls-like-pop { 0% { transform: scale(1); } 50% { transform: scale(1.5); } 100% { transform: scale(1); } }
</style>