<script setup lang="ts">
import { inject, computed } from 'vue'
import { lsI18nKey } from './LsI18nProvider.vue'

/**
 * LsLocaleDate · 本地化日期
 */
const props = withDefaults(defineProps<{
  value?: string | number | Date
  locale?: string
  options?: Intl.DateTimeFormatOptions
}>(), { value: '', locale: '', options: () => ({}) })

const i18n = inject(lsI18nKey, null)
const text = computed(() => {
  const v = props.value
  if (v === '' || v == null) return ''
  const loc = props.locale || i18n?.locale || 'zh-CN'
  try { return new Intl.DateTimeFormat(loc, props.options).format(new Date(v)) } catch { return String(v) }
})
</script>

<template>
  <time class="ls-ld">{{ text }}</time>
</template>

<style scoped>
.ls-ld { font-variant-numeric: tabular-nums; }
</style>