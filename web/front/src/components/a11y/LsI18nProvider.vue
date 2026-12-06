<script lang="ts">
import type { InjectionKey } from 'vue'

/**
 * LsI18nProvider · 国际化上下文
 */
export interface LsMessages { [key: string]: string }
export const lsI18nKey: InjectionKey<{ locale: string; t: (key: string, vars?: Record<string, string | number>) => string }> = Symbol('ls-i18n')
</script>

<script setup lang="ts">
import { provide, computed } from 'vue'

const props = withDefaults(defineProps<{
  locale?: string
  messages?: Record<string, LsMessages>
}>(), { locale: 'zh', messages: () => ({}) })

const ctx = computed(() => {
  const dict = props.messages[props.locale] ?? {}
  return {
    locale: props.locale,
    t: (key: string, vars?: Record<string, string | number>) => {
      let s = dict[key] ?? key
      if (vars) for (const k in vars) s = s.replace(`{${k}}`, String(vars[k]))
      return s
    },
  }
})

provide(lsI18nKey, ctx.value)
</script>

<template>
  <div :lang="locale"><slot /></div>
</template>