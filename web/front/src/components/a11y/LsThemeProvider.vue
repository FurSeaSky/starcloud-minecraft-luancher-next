<script lang="ts">
import type { InjectionKey } from 'vue'

/**
 * LsThemeProvider · 主题上下文
 */
export type LsTheme = 'light' | 'dark'
export const lsThemeKey: InjectionKey<LsTheme> = Symbol('ls-theme')
</script>

<script setup lang="ts">
import { provide, computed } from 'vue'

const props = withDefaults(defineProps<{
  theme?: LsTheme
}>(), { theme: 'light' })

provide(lsThemeKey, computed(() => props.theme).value)
</script>

<template>
  <div :data-theme="theme"><slot /></div>
</template>