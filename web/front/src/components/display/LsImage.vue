<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from 'vue'

/**
 * LsImage · 带懒加载/预览的图片
 * 内容图、封面图。
 */
withDefaults(defineProps<{
  src: string
  alt?: string
  ratio?: string
  lazy?: boolean
  preview?: boolean
}>(), { alt: '', ratio: '', lazy: true, preview: false })

const emit = defineEmits<{ (e: 'preview', src: string): void }>()

const el = ref<HTMLElement | null>(null)
const loaded = ref(false)
let obs: IntersectionObserver | null = null

onMounted(() => {
  if (!loaded.value) {
    if ('IntersectionObserver' in window) {
      obs = new IntersectionObserver((entries) => {
        if (entries.some(e => e.isIntersecting)) {
          loaded.value = true
          obs?.disconnect()
        }
      })
      if (el.value) obs.observe(el.value)
    } else {
      loaded.value = true
    }
  }
})
onBeforeUnmount(() => obs?.disconnect())
</script>

<template>
  <figure
    ref="el"
    class="ls-img"
    :style="{ aspectRatio: ratio || undefined }"
  >
    <img
      v-if="!lazy || loaded"
      class="ls-img__el"
      :src="src"
      :alt="alt"
      :style="preview ? 'cursor: zoom-in' : undefined"
      @click="preview && emit('preview', src)"
    >
    <span v-else class="ls-img__ph">▤</span>
  </figure>
</template>

<style scoped>
.ls-img { margin: 0; width: 100%; overflow: hidden; border-radius: 3px; background: var(--bg-deep); }
.ls-img__el { width: 100%; height: 100%; object-fit: cover; display: block; }
.ls-img__ph { display: flex; align-items: center; justify-content: center; width: 100%; height: 100%; min-height: 80px; color: var(--muted); font-size: 24px; }
</style>