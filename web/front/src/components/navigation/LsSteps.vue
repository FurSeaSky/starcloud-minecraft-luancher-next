<script setup lang="ts">
/**
 * LsSteps · 步骤条
 * 流程进度。
 */
export interface LsStepItem { key: string; label: string; desc?: string }

withDefaults(defineProps<{
  items?: LsStepItem[]
  current?: number
  direction?: 'horizontal' | 'vertical'
}>(), { items: () => [], current: 0, direction: 'horizontal' })
</script>

<template>
  <ol class="ls-steps" :class="`ls-steps--${direction}`">
    <li
      v-for="(it, i) in items"
      :key="it.key"
      class="ls-steps__step"
      :class="{ 'ls-steps__step--done': i < current, 'ls-steps__step--active': i === current }"
    >
      <span class="ls-steps__dot">{{ i < current ? '✓' : i + 1 }}</span>
      <span class="ls-steps__body">
        <span class="ls-steps__label">{{ it.label }}</span>
        <span v-if="it.desc" class="ls-steps__desc">{{ it.desc }}</span>
      </span>
      <span v-if="i < items.length - 1 && direction === 'horizontal'" class="ls-steps__line" />
    </li>
  </ol>
</template>

<style scoped>
.ls-steps { list-style: none; margin: 0; padding: 0; display: flex; gap: 8px; }
.ls-steps--vertical { flex-direction: column; }
.ls-steps__step { display: flex; align-items: flex-start; gap: 8px; flex: 1; position: relative; }
.ls-steps__dot {
  width: 24px; height: 24px; border-radius: 50%; display: flex; align-items: center; justify-content: center;
  font-size: 12px; font-weight: 700; color: var(--muted); background: var(--bg-deep); border: 1px solid var(--border); flex: none;
}
.ls-steps__step--done .ls-steps__dot { color: var(--on-side); background: var(--side, var(--core)); border-color: transparent; }
.ls-steps__step--active .ls-steps__dot { color: var(--side-text, var(--text)); border-color: var(--side, var(--core)); }
.ls-steps__body { display: flex; flex-direction: column; gap: 2px; }
.ls-steps__label { font-size: 13px; font-weight: 600; color: var(--text); }
.ls-steps__desc { font-size: 12px; color: var(--muted); }
.ls-steps__line { position: absolute; top: 11px; left: calc(100% - 8px); width: 16px; height: 1px; background: var(--border); }
</style>