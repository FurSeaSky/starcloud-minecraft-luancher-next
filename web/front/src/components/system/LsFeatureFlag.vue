<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsFeatureFlag · 特性开关
 */
const props = withDefaults(defineProps<{
  flag?: string
  flags?: Record<string, boolean>
  enabled?: boolean
}>(), { flag: '', flags: () => ({}), enabled: true })

const on = computed(() => {
  if (props.flag) return props.flags[props.flag] ?? false
  return props.enabled
})
</script>

<template>
  <slot v-if="on" />
  <slot v-else name="off" />
</template>