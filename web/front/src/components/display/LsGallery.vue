<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsGallery · 图集网格+放大预览
 * 相册、图集。
 */
export interface LsGalleryImage { src: string; alt?: string }

withDefaults(defineProps<{
  images?: LsGalleryImage[]
  columns?: number
}>(), { images: () => [], columns: 3 })

const active = ref(-1)
</script>

<template>
  <div class="ls-gal">
    <div class="ls-gal__grid" :style="{ gridTemplateColumns: `repeat(${columns}, 1fr)` }">
      <button
        v-for="(img, i) in images"
        :key="i"
        class="ls-gal__cell"
        type="button"
        @click="active = i"
      >
        <img class="ls-gal__img" :src="img.src" :alt="img.alt || ''">
      </button>
    </div>
    <Transition name="ls-gal-fade">
      <div v-if="active >= 0" class="ls-gal__lightbox" @click.self="active = -1">
        <img class="ls-gal__full" :src="images[active].src" :alt="images[active].alt || ''">
        <button class="ls-gal__close" type="button" @click="active = -1">×</button>
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-gal__grid { display: grid; gap: 6px; }
.ls-gal__cell { padding: 0; border: none; background: var(--bg-deep); border-radius: 3px; overflow: hidden; cursor: pointer; }
.ls-gal__img { width: 100%; aspect-ratio: 1; object-fit: cover; display: block; }
.ls-gal__lightbox {
  position: fixed; inset: 0; z-index: 1000; display: flex; align-items: center; justify-content: center;
  background: rgba(0, 0, 0, .8);
}
.ls-gal__full { max-width: 90vw; max-height: 90vh; border-radius: 4px; }
.ls-gal__close {
  position: absolute; top: 20px; right: 24px; width: 40px; height: 40px; font-size: 24px;
  border: none; border-radius: 50%; background: rgba(255, 255, 255, .2); color: #fff; cursor: pointer;
}
.ls-gal-fade-enter-active, .ls-gal-fade-leave-active { transition: opacity .2s ease; }
.ls-gal-fade-enter-from, .ls-gal-fade-leave-to { opacity: 0; }
</style>