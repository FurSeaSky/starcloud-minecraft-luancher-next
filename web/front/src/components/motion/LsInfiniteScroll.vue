<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsInfiniteScroll · 无限滚动
 */
const props = withDefaults(defineProps<{
  loading?: boolean
  finished?: boolean
  rootMargin?: string
}>(), { loading: false, finished: false, rootMargin: '120px' })

const emit = defineEmits<{ (e: 'load'): void }>()
const sentinel = ref<HTMLElement | null>(null)
let observer: IntersectionObserver | null = null

onMounted(() => {
  observer = new IntersectionObserver((entries) => {
    if (entries[0].isIntersecting && !props.loading && !props.finished) emit('load')
  }, { rootMargin: props.rootMargin })
  if (sentinel.value) observer.observe(sentinel.value)
})
onBeforeUnmount(() => observer?.disconnect())
</script>

<template>
  <div class="ls-is">
    <slot />
    <div ref="sentinel" class="ls-is__sentinel">
      <span v-if="loading">加载中…</span>
      <span v-else-if="finished">没有更多了</span>
    </div>
  </div>
</template>

<style scoped>
.ls-is__sentinel { padding: 12px; text-align: center; font-size: 12.5px; color: var(--muted); }
</style>