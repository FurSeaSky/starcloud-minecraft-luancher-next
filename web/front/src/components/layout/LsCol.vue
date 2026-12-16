<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsCol · 栅格列
 * 24 栅格列。
 */
const props = withDefaults(defineProps<{
  span?: number
  gutter?: number
}>(), { span: 24, gutter: 0 })

const style = computed(() => ({
  width: `${(Math.min(24, Math.max(0, props.span)) / 24) * 100}%`,
  paddingLeft: props.gutter ? `${props.gutter / 2}px` : undefined,
  paddingRight: props.gutter ? `${props.gutter / 2}px` : undefined,
}))
</script>

<template>
  <div class="ls-col" :style="style"><slot /></div>
</template>

<style scoped>
.ls-col { box-sizing: border-box; }
</style>