<script setup lang="ts">
/**
 * LsAnalytics · 埋点封装
 */
const emit = defineEmits<{ (e: 'track', event: string, props: Record<string, unknown>): void }>()

function track(event: string, props?: Record<string, unknown>) {
  emit('track', event, props ?? {})
}
</script>

<template>
  <div class="ls-analytics" style="display: contents"><slot :track="track" /></div>
</template>