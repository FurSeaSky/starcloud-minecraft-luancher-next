<script setup lang="ts">
import { inject, computed } from 'vue'
import { lsI18nKey } from './LsI18nProvider.vue'

/**
 * LsLocaleNumber · 本地化数字
 */
const props = withDefaults(defineProps<{
  value?: number
  locale?: string
  options?: Intl.NumberFormatOptions
}>(), { value: 0, locale: '', options: () => ({}) })

const i18n = inject(lsI18nKey, null)
const text = computed(() => {
  const loc = props.locale || i18n?.locale || 'zh-CN'
  try { return new Intl.NumberFormat(loc, props.options).format(props.value) } catch { return String(props.value) }
})
</script>

<template>
  <span class="ls-ln">{{ text }}</span>
</template>

<style scoped>
.ls-ln { font-variant-numeric: tabular-nums; }
</style>