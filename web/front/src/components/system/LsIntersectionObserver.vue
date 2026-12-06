<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsIntersectionObserver · 可见性监听封装
 */
const props = withDefaults(defineProps<{
  root?: Element | null
  rootMargin?: string
  threshold?: number | number[]
  once?: boolean
}>(), { root: null, rootMargin: '0px', threshold: 0, once: false })

const emit = defineEmits<{ (e: 'enter', entry: IntersectionObserverEntry): void; (e: 'leave', entry: IntersectionObserverEntry): void }>()
const el = ref<HTMLElement | null>(null)
const visible = ref(false)
let entry = ref<IntersectionObserverEntry | null>(null)
let observer: IntersectionObserver | null = null

onMounted(() => {
  observer = new IntersectionObserver((entries) => {
    const e = entries[0]
    entry.value = e
    visible.value = e.isIntersecting
    if (e.isIntersecting) emit('enter', e)
    else emit('leave', e)
    if (props.once && e.isIntersecting) observer?.disconnect()
  }, { root: props.root ?? undefined, rootMargin: props.rootMargin, threshold: props.threshold })
  if (el.value) observer.observe(el.value)
})
onBeforeUnmount(() => observer?.disconnect())
</script>

<template>
  <div ref="el" class="ls-io"><slot :visible="visible" :entry="entry" /></div>
</template>

<style scoped>
.ls-io { display: contents; }
</style>