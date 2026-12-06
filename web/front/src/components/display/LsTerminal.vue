<script setup lang="ts">
/**
 * LsTerminal · 终端输出展示
 * 日志、命令。
 */
withDefaults(defineProps<{
  lines?: string[]
  title?: string
  height?: number
}>(), { lines: () => [], title: 'terminal', height: 240 })
</script>

<template>
  <div class="ls-term" :style="{ height: `${height}px` }">
    <div class="ls-term__bar">
      <span class="ls-term__dot ls-term__dot--r" />
      <span class="ls-term__dot ls-term__dot--y" />
      <span class="ls-term__dot ls-term__dot--g" />
      <span class="ls-term__title">{{ title }}</span>
    </div>
    <div class="ls-term__body">
      <div v-for="(l, i) in lines" :key="i" class="ls-term__line">
        <span class="ls-term__prompt">$</span>{{ l }}
      </div>
      <slot />
    </div>
  </div>
</template>

<style scoped>
.ls-term { display: flex; flex-direction: column; border-radius: 4px; overflow: hidden; background: #0f172a; color: #e2e8f0; }
.ls-term__bar { display: flex; align-items: center; gap: 6px; padding: 8px 12px; background: #1e293b; }
.ls-term__dot { width: 10px; height: 10px; border-radius: 50%; }
.ls-term__dot--r { background: #ef4444; }
.ls-term__dot--y { background: #f59e0b; }
.ls-term__dot--g { background: #22c55e; }
.ls-term__title { margin-left: 8px; font-size: 12px; color: #94a3b8; font-family: inherit; }
.ls-term__body { flex: 1; overflow: auto; padding: 12px; font-family: 'SFMono-Regular', Consolas, Menlo, monospace; font-size: 12.5px; line-height: 1.7; }
.ls-term__line { white-space: pre-wrap; }
.ls-term__prompt { color: #22c55e; margin-right: 8px; }
</style>