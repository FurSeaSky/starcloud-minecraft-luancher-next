<script setup lang="ts">
import { ref, computed, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsCarousel · 轮播
 */
const props = withDefaults(defineProps<{
  items?: string[]
  autoplay?: boolean
  interval?: number
  showDots?: boolean
}>(), { items: () => [], autoplay: false, interval: 3000, showDots: true })

const index = ref(0)
const count = computed(() => props.items.length)

function prev() { index.value = (index.value - 1 + count.value) % count.value }
function next() { index.value = (index.value + 1) % count.value }
function go(i: number) { index.value = i }

let timer: number | undefined
onMounted(() => {
  if (props.autoplay && count.value > 1) timer = window.setInterval(next, props.interval)
})
onBeforeUnmount(() => { if (timer) window.clearInterval(timer) })
</script>

<template>
  <div class="ls-car">
    <div class="ls-car__track" :style="{ transform: `translateX(-${index * 100}%)` }">
      <div v-for="(it, i) in items" :key="i" class="ls-car__slide">
        <img v-if="it" :src="it" class="ls-car__img" alt="">
      </div>
    </div>
    <button v-if="count > 1" class="ls-car__btn ls-car__btn--prev" type="button" @click="prev">‹</button>
    <button v-if="count > 1" class="ls-car__btn ls-car__btn--next" type="button" @click="next">›</button>
    <div v-if="showDots && count > 1" class="ls-car__dots">
      <button
        v-for="(_, i) in items"
        :key="i"
        class="ls-car__dot"
        :class="{ 'ls-car__dot--active': i === index }"
        type="button"
        @click="go(i)"
      />
    </div>
  </div>
</template>

<style scoped>
.ls-car { position: relative; overflow: hidden; border-radius: 4px; }
.ls-car__track { display: flex; transition: transform .4s ease; }
.ls-car__slide { flex: none; width: 100%; }
.ls-car__img { display: block; width: 100%; height: 220px; object-fit: cover; }
.ls-car__btn { position: absolute; top: 50%; transform: translateY(-50%); width: 32px; height: 32px; border: none; border-radius: 50%; background: rgba(0, 0, 0, .4); color: #fff; cursor: pointer; font-size: 20px; }
.ls-car__btn--prev { left: 10px; }
.ls-car__btn--next { right: 10px; }
.ls-car__dots { position: absolute; bottom: 10px; left: 0; right: 0; display: flex; justify-content: center; gap: 6px; }
.ls-car__dot { width: 8px; height: 8px; border: none; border-radius: 50%; background: rgba(255, 255, 255, .5); cursor: pointer; padding: 0; }
.ls-car__dot--active { background: #fff; }
</style>