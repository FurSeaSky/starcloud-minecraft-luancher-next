<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsFlex · Flex 容器
 * 快捷排布。
 */
const props = withDefaults(defineProps<{
  direction?: 'row' | 'column'
  align?: 'start' | 'center' | 'end' | 'stretch'
  justify?: 'start' | 'center' | 'end' | 'between' | 'around'
  gap?: number
  wrap?: boolean
}>(), { direction: 'row', align: 'stretch', justify: 'start', gap: 0, wrap: false })

const style = computed(() => ({
  flexDirection: props.direction,
  alignItems: props.align,
  justifyContent: props.justify,
  flexWrap: props.wrap ? 'wrap' : 'nowrap',
  gap: props.gap ? `${props.gap}px` : undefined,
}))
</script>

<template>
  <div class="ls-flex" :style="style"><slot /></div>
</template>

<style scoped>
.ls-flex { display: flex; }
</style>