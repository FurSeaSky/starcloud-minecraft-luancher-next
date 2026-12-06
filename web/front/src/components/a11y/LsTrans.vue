<script setup lang="ts">
import { inject, computed } from 'vue'
import { lsI18nKey } from './LsI18nProvider.vue'

/**
 * LsTrans · 文案翻译占位
 */
const props = withDefaults(defineProps<{
  key?: string
  vars?: Record<string, string | number>
  fallback?: string
}>(), { key: '', vars: () => ({}), fallback: '' })

const i18n = inject(lsI18nKey, null)
const text = computed(() => i18n ? i18n.t(props.key, props.vars) : (props.fallback || props.key))
</script>

<template>
  <span>{{ text }}</span>
</template>