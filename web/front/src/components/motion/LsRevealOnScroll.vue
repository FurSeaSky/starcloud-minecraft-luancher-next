<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsRevealOnScroll · 滚动显隐
 */
const props = withDefaults(defineProps<{
  once?: boolean
}>(), { once: true })

const visible = ref(false)
const el = ref<HTMLElement | null>(null)
let observer: IntersectionObserver | null = null

onMounted(() => {
  observer = new IntersectionObserver((entries) => {
    entries.forEach((e) => {
      if (e.isIntersecting) {
        visible.value = true
        if (props.once) observer?.unobserve(e.target)
      } else if (!props.once) {
        visible.value = false
      }
    })
  }, { threshold: 0.15 })
  if (el.value) observer.observe(el.value)
})
onBeforeUnmount(() => observer?.disconnect())
</script>

<template>
  <div ref="el" class="ls-ros" :class="{ 'ls-ros--visible': visible }"><slot /></div>
</template>

<style scoped>
.ls-ros { opacity: 0; transform: translateY(16px); transition: opacity .5s ease, transform .5s ease; }
.ls-ros--visible { opacity: 1; transform: translateY(0); }
</style>