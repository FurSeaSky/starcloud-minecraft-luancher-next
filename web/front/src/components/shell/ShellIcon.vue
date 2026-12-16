<script setup lang="ts">
import { computed } from 'vue'

/**
 * ShellIcon · 导航线性图标
 * 单色描边集合，尺寸随字号走；不引入图标库，避免为一组符号加一份依赖。
 */
export type ShellIconName =
  | 'launch'
  | 'download'
  | 'multiplayer'
  | 'settings'
  | 'about'
  | 'developer'
  | 'quit'

const props = withDefaults(defineProps<{ name: ShellIconName; size?: string }>(), {
  size: '1.125rem',
})

/** 24 网格上的路径数据，stroke 由父级 currentColor 决定 */
const PATHS: Record<ShellIconName, string> = {
  launch: 'M5 15l7-11 7 11-7 4z M12 4v11',
  download: 'M12 4v10 M7 10l5 5 5-5 M5 19h14',
  multiplayer: 'M8 12a3 3 0 1 0 0-6 3 3 0 0 0 0 6z M2.5 19a5.5 5.5 0 0 1 11 0 M16 7.5a2.5 2.5 0 1 1 0 5 M14.5 15.2a4.5 4.5 0 0 1 7 3.8',
  settings:
    'M12 15.2a3.2 3.2 0 1 0 0-6.4 3.2 3.2 0 0 0 0 6.4z M12 2.8v2.4 M12 18.8v2.4 M2.8 12h2.4 M18.8 12h2.4 M5.5 5.5l1.7 1.7 M16.8 16.8l1.7 1.7 M18.5 5.5l-1.7 1.7 M7.2 16.8l-1.7 1.7',
  about: 'M12 21a9 9 0 1 0 0-18 9 9 0 0 0 0 18z M12 10.5v5.5 M12 7.6v.9',
  developer: 'M9 7l-5 5 5 5 M15 7l5 5-5 5',
  quit: 'M15 4h3a2 2 0 0 1 2 2v12a2 2 0 0 1-2 2h-3 M10 8l-4 4 4 4 M6 12h9',
}

const path = computed(() => PATHS[props.name])
</script>

<template>
  <svg
    class="shell-icon"
    :style="{ width: size, height: size }"
    viewBox="0 0 24 24"
    fill="none"
    stroke="currentColor"
    stroke-width="1.7"
    stroke-linecap="round"
    stroke-linejoin="round"
    aria-hidden="true"
  >
    <path :d="path" />
  </svg>
</template>

<style scoped>
.shell-icon {
  flex: none;
  display: block;
}
</style>
