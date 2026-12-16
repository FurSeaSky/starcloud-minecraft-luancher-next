<script setup lang="ts">
/**
 * LsTimeline · 时间线
 * 事件流。
 */
export interface LsTimelineItem { id: string | number; time?: string; title: string; desc?: string }

withDefaults(defineProps<{
  items?: LsTimelineItem[]
}>(), { items: () => [] })
</script>

<template>
  <ol class="ls-tl">
    <li v-for="it in items" :key="it.id" class="ls-tl__item">
      <span class="ls-tl__dot" />
      <div class="ls-tl__content">
        <span v-if="it.time" class="ls-tl__time">{{ it.time }}</span>
        <span class="ls-tl__title">{{ it.title }}</span>
        <span v-if="it.desc" class="ls-tl__desc">{{ it.desc }}</span>
      </div>
    </li>
  </ol>
</template>

<style scoped>
.ls-tl { list-style: none; margin: 0; padding: 0; }
.ls-tl__item { position: relative; padding: 0 0 18px 22px; }
.ls-tl__item::before { content: ''; position: absolute; left: 5px; top: 14px; bottom: -2px; width: 1px; background: var(--border); }
.ls-tl__item:last-child::before { display: none; }
.ls-tl__dot {
  position: absolute; left: 0; top: 4px; width: 11px; height: 11px; border-radius: 50%;
  background: var(--side, var(--core)); box-shadow: 0 0 0 2px var(--side-soft, var(--bg-deep));
}
.ls-tl__content { display: flex; flex-direction: column; gap: 2px; }
.ls-tl__time { font-size: 12px; color: var(--muted); }
.ls-tl__title { font-size: 13.5px; font-weight: 600; color: var(--text); }
.ls-tl__desc { font-size: 12.5px; color: var(--muted); }
</style>