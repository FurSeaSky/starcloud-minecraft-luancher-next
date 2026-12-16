<script setup lang="ts">
/**
 * LsRow · 栅格行
 * 24 栅格。
 */
withDefaults(defineProps<{
  gutter?: number
  align?: 'start' | 'center' | 'end' | 'stretch'
  justify?: 'start' | 'center' | 'end' | 'between' | 'around'
}>(), { gutter: 0, align: 'stretch', justify: 'start' })
</script>

<template>
  <div class="ls-row" :class="`ls-row--${align} ls-row--${justify}`" :style="gutter ? { marginLeft: `${-gutter / 2}px`, marginRight: `${-gutter / 2}px` } : undefined">
    <slot />
  </div>
</template>

<style scoped>
.ls-row { display: flex; flex-wrap: wrap; }
.ls-row--start { align-items: flex-start; }
.ls-row--center { align-items: center; }
.ls-row--end { align-items: flex-end; }
.ls-row--stretch { align-items: stretch; }
.ls-row--between { justify-content: space-between; }
.ls-row--around { justify-content: space-around; }
.ls-row--center.ls-row--center { justify-content: center; }
.ls-row--end.ls-row--end { justify-content: flex-end; }
</style>