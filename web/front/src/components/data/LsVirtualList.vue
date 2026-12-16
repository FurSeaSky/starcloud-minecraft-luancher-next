<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsVirtualList · 虚拟长列表
 * 海量列表。
 */
const props = withDefaults(defineProps<{
  items: unknown[]
  itemHeight?: number
  height?: number
  overscan?: number
}>(), { itemHeight: 40, height: 400, overscan: 5 })

const scrollTop = ref(0)
const start = computed(() => Math.max(0, Math.floor(scrollTop.value / props.itemHeight) - props.overscan))
const end = computed(() => Math.min(props.items.length, Math.ceil((scrollTop.value + props.height) / props.itemHeight) + props.overscan))
const visible = computed(() => props.items.slice(start.value, end.value))
const totalHeight = computed(() => props.items.length * props.itemHeight)

function onScroll(ev: Event) {
  scrollTop.value = (ev.target as HTMLElement).scrollTop
}
</script>

<template>
  <div class="ls-vl" :style="{ height: `${height}px` }" @scroll="onScroll">
    <div class="ls-vl__spacer" :style="{ height: `${totalHeight}px` }">
      <div class="ls-vl__content" :style="{ transform: `translateY(${start * itemHeight}px)` }">
        <div
          v-for="(it, i) in visible"
          :key="start + i"
          class="ls-vl__row"
          :style="{ height: `${itemHeight}px` }"
        >
          <slot :item="it" :index="start + i">{{ it }}</slot>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.ls-vl { overflow-y: auto; position: relative; border: 1px solid var(--border); border-radius: 4px; }
.ls-vl__spacer { position: relative; width: 100%; }
.ls-vl__content { position: absolute; top: 0; left: 0; right: 0; }
.ls-vl__row { display: flex; align-items: center; box-sizing: border-box; padding: 0 12px; border-bottom: 1px solid var(--border); }
</style>