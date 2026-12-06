<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsSpace · 间距容器
 * 统一子元素间距。
 */
const props = withDefaults(defineProps<{
  size?: number
  direction?: 'horizontal' | 'vertical'
  align?: 'start' | 'center' | 'end'
}>(), { size: 8, direction: 'horizontal', align: 'center' })

const style = computed(() => ({
  flexDirection: (props.direction === 'horizontal' ? 'row' : 'column') as 'row' | 'column',
  alignItems: props.align,
  gap: `${props.size}px`,
}))
</script>

<template>
  <div class="ls-space" :style="style"><slot /></div>
</template>

<style scoped>
.ls-space { display: flex; }
</style>