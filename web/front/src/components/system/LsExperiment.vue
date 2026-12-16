<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsExperiment · A/B 实验包装
 */
const props = withDefaults(defineProps<{
  variant?: string
  variants?: string[]
}>(), { variant: '', variants: () => [] })

const bucket = computed(() => props.variant || props.variants[0] || 'control')
</script>

<template>
  <slot :variant="bucket" :variants="variants" />
</template>