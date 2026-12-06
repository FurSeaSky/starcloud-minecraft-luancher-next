<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsNotificationCenter · 通知中心
 * 通知列表 + 未读计数。
 */
export interface LsNotificationItem { id: string | number; title: string; content?: string; time?: string; unread?: boolean }

const props = withDefaults(defineProps<{
  items?: LsNotificationItem[]
}>(), { items: () => [] })

const emit = defineEmits<{ (e: 'item-click', item: LsNotificationItem): void; (e: 'mark-all-read'): void }>()
const unreadCount = computed(() => props.items.filter(i => i.unread).length)
</script>

<template>
  <div class="ls-nc">
    <header class="ls-nc__head">
      <span class="ls-nc__title">通知</span>
      <button class="ls-nc__mark" type="button" :disabled="!unreadCount" @click="emit('mark-all-read')">
        全部已读（{{ unreadCount }}）
      </button>
    </header>
    <ul class="ls-nc__list">
      <li v-for="it in items" :key="it.id">
        <button class="ls-nc__item" :class="{ 'ls-nc__item--unread': it.unread }" type="button" @click="emit('item-click', it)">
          <span class="ls-nc__title">{{ it.title }}</span>
          <span v-if="it.content" class="ls-nc__content">{{ it.content }}</span>
          <span v-if="it.time" class="ls-nc__time">{{ it.time }}</span>
        </button>
      </li>
      <li v-if="!items.length" class="ls-nc__empty">暂无通知</li>
    </ul>
  </div>
</template>

<style scoped>
.ls-nc { border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-nc__head { display: flex; align-items: center; justify-content: space-between; padding: 10px 14px; background: var(--bg-deep); border-bottom: 1px solid var(--border); }
.ls-nc__title { font-size: 13.5px; font-weight: 700; color: var(--heading); }
.ls-nc__mark { border: none; background: transparent; color: var(--side-text, var(--text)); font-size: 12px; cursor: pointer; font-family: inherit; }
.ls-nc__mark:disabled { opacity: .4; cursor: not-allowed; }
.ls-nc__list { list-style: none; margin: 0; padding: 0; max-height: 320px; overflow-y: auto; }
.ls-nc__item { display: flex; flex-direction: column; gap: 2px; width: 100%; padding: 12px 14px; border: none; background: transparent; cursor: pointer; text-align: left; border-bottom: 1px solid var(--border); font-family: inherit; }
.ls-nc__item:hover { background: var(--bg-deep); }
.ls-nc__item--unread { background: var(--side-soft, var(--bg-deep)); }
.ls-nc__content { font-size: 12.5px; color: var(--text); }
.ls-nc__time { font-size: 11.5px; color: var(--muted); }
.ls-nc__empty { padding: 24px; text-align: center; color: var(--muted); font-size: 13px; }
</style>