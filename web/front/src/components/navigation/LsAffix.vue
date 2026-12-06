<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsAffix · 吸顶/固钉
 * 滚动到偏移后固定。
 */
const props = withDefaults(defineProps<{
  offset?: number
}>(), { offset: 0 })

const fixed = ref(false)
function onScroll() { fixed.value = window.scrollY > props.offset }
onMounted(() => window.addEventListener('scroll', onScroll, { passive: true }))
onBeforeUnmount(() => window.removeEventListener('scroll', onScroll))
</script>

<template>
  <div class="ls-affix" :class="{ 'ls-affix--fixed': fixed }">
    <slot />
  </div>
</template>

<style scoped>
.ls-affix--fixed { position: fixed; top: 0; left: 0; right: 0; z-index: 80; }
</style>