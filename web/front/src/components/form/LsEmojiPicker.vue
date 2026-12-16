<script setup lang="ts">
/**
 * LsEmojiPicker · 表情选择面板
 * 评论、IM 输入。
 */
const EMOJIS = [
  '😀', '😄', '😁', '😆', '😅', '🤣', '😂', '🙂', '😉', '😊',
  '😍', '🥰', '😘', '😋', '🤔', '🤨', '😐', '😴', '🤯', '😇',
  '👍', '👎', '👏', '🙏', '💪', '🤝', '👌', '✌️', '🤞', '🙌',
  '❤️', '🧡', '💛', '💚', '💙', '💜', '🖤', '💔', '🔥', '✨',
  '🎉', '🎊', '⭐', '🌟', '💯', '✅', '❌', '⚠️', '🚀', '🌈',
]

const emit = defineEmits<{ (e: 'select', emoji: string): void }>()
</script>

<template>
  <div class="ls-emoji">
    <button
      v-for="e in EMOJIS"
      :key="e"
      class="ls-emoji__cell"
      type="button"
      @click="emit('select', e)"
    >{{ e }}</button>
  </div>
</template>

<style scoped>
.ls-emoji {
  display: grid;
  grid-template-columns: repeat(10, 1fr);
  gap: 2px;
  padding: 8px;
  border: 1px solid var(--border);
  border-radius: 4px;
  background: var(--card);
  max-width: 340px;
  box-shadow: 0 8px 28px var(--shadow);
}

.ls-emoji__cell {
  font-size: 20px;
  line-height: 1;
  border: none;
  background: transparent;
  border-radius: 4px;
  padding: 6px;
  cursor: pointer;
  transition: background .15s ease, transform .15s ease;
}
.ls-emoji__cell:hover { background: var(--bg-deep); transform: scale(1.18); }
</style>