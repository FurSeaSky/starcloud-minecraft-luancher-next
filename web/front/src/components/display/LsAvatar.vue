<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsAvatar · 用户/实体头像
 * 评论、成员列表、导航栏。
 */
const props = withDefaults(defineProps<{
  src?: string
  name?: string
  size?: number
  square?: boolean
}>(), { src: '', name: '', size: 32, square: false })

const initials = computed(() => {
  const n = props.name.trim()
  if (!n) return '?'
  const parts = n.split(/\s+/)
  if (parts.length >= 2) return (parts[0][0] + parts[parts.length - 1][0]).toUpperCase()
  return n.slice(0, 2).toUpperCase()
})
</script>

<template>
  <span
    class="ls-av"
    :class="{ 'ls-av--square': square }"
    :style="{ width: `${size}px`, height: `${size}px`, fontSize: `${Math.round(size * 0.4)}px` }"
  >
    <img v-if="src" class="ls-av__img" :src="src" :alt="name || ''">
    <span v-else class="ls-av__txt">{{ initials }}</span>
  </span>
</template>

<style scoped>
.ls-av {
  display: inline-flex; align-items: center; justify-content: center;
  border-radius: 50%; overflow: hidden; flex-shrink: 0;
  background: var(--side-soft, var(--bg-deep)); color: var(--side-text, var(--text));
  font-weight: 700; line-height: 1;
}
.ls-av--square { border-radius: 3px; }
.ls-av__img { width: 100%; height: 100%; object-fit: cover; }
.ls-av__txt { font-weight: 700; }
</style>