<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsPermissionGate · 权限控制渲染
 */
const props = withDefaults(defineProps<{
  required?: string | string[]
  granted?: string[]
  any?: boolean
}>(), { required: '', granted: () => [], any: false })

const allowed = computed(() => {
  const req = Array.isArray(props.required) ? props.required : [props.required].filter(Boolean)
  if (!req.length) return true
  return props.any ? req.some(r => props.granted.includes(r)) : req.every(r => props.granted.includes(r))
})
</script>

<template>
  <slot v-if="allowed" />
  <slot v-else name="denied" />
</template>