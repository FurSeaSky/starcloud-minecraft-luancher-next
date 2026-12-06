<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsFeedbackForm · 反馈表单
 * 评分 + 文字反馈。
 */
withDefaults(defineProps<{
  title?: string
  submitLabel?: string
  maxRating?: number
}>(), { title: '您的反馈', submitLabel: '提交', maxRating: 5 })

const emit = defineEmits<{ (e: 'submit', payload: { rating: number; comment: string }): void }>()
const rating = ref(0)
const comment = ref('')

function submit() { emit('submit', { rating: rating.value, comment: comment.value }) }
</script>

<template>
  <div class="ls-ff">
    <h4 class="ls-ff__title">{{ title }}</h4>
    <div class="ls-ff__stars">
      <button
        v-for="n in maxRating"
        :key="n"
        class="ls-ff__star"
        :class="{ 'ls-ff__star--on': n <= rating }"
        type="button"
        @click="rating = n"
      >★</button>
    </div>
    <textarea v-model="comment" class="ls-ff__textarea" rows="3" placeholder="写下您的建议…" />
    <button class="ls-ff__submit" type="button" @click="submit">{{ submitLabel }}</button>
  </div>
</template>

<style scoped>
.ls-ff { display: flex; flex-direction: column; gap: 12px; padding: 16px; border: 1px solid var(--border); border-radius: 4px; }
.ls-ff__title { margin: 0; font-size: 14px; color: var(--heading); }
.ls-ff__stars { display: flex; gap: 4px; }
.ls-ff__star { border: none; background: transparent; font-size: 24px; color: var(--border); cursor: pointer; padding: 0; }
.ls-ff__star--on { color: #f59e0b; }
.ls-ff__textarea { padding: 10px 12px; font-size: 13px; color: var(--text); background: var(--bg); border: 1px solid var(--border); border-radius: 3px; resize: vertical; font-family: inherit; }
.ls-ff__textarea:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-ff__submit { align-self: flex-end; padding: 8px 18px; font-family: inherit; font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; background: var(--side, var(--core)); color: var(--on-side); border: none; }
</style>