<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsLazyLoad · 懒加载封装
 * 进入视口后挂载子内容。
 */
const props = withDefaults(defineProps<{
  disabled?: boolean
  rootMargin?: string
}>(), { disabled: false, rootMargin: '120px' })

const mounted = ref(props.disabled)
const el = ref<HTMLElement | null>(null)
let observer: IntersectionObserver | null = null

onMounted(() => {
  if (mounted.value) return
  observer = new IntersectionObserver((entries) => {
    if (entries[0].isIntersecting) {
      mounted.value = true
      observer?.disconnect()
    }
  }, { rootMargin: props.rootMargin })
  if (el.value) observer.observe(el.value)
})
onBeforeUnmount(() => observer?.disconnect())
</script>

<template>
  <div ref="el" class="ls-ll">
    <slot v-if="mounted" />
    <slot v-else name="placeholder" />
  </div>
</template>

<style scoped>
.ls-ll { min-height: 1px; }
</style>