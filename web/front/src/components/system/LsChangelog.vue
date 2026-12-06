<script setup lang="ts">
/**
 * LsChangelog · 更新日志
 */
export interface LsChangelogEntry { version: string; date?: string; notes: string[] }

withDefaults(defineProps<{
  entries?: LsChangelogEntry[]
}>(), { entries: () => [] })
</script>

<template>
  <div class="ls-clog">
    <div v-for="(en, i) in entries" :key="i" class="ls-clog__entry">
      <div class="ls-clog__head">
        <span class="ls-clog__ver">{{ en.version }}</span>
        <span v-if="en.date" class="ls-clog__date">{{ en.date }}</span>
      </div>
      <ul class="ls-clog__notes">
        <li v-for="(n, j) in en.notes" :key="j">{{ n }}</li>
      </ul>
    </div>
  </div>
</template>

<style scoped>
.ls-clog { display: flex; flex-direction: column; gap: 16px; }
.ls-clog__head { display: flex; align-items: baseline; gap: 10px; margin-bottom: 6px; }
.ls-clog__ver { font-weight: 700; color: var(--heading); }
.ls-clog__date { font-size: 12px; color: var(--muted); }
.ls-clog__notes { margin: 0; padding-left: 18px; color: var(--text); font-size: 13px; line-height: 1.7; }
</style>