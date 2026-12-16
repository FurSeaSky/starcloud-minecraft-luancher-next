<script setup lang="ts">
import { onMounted, onBeforeUnmount, ref } from 'vue'

/**
 * LsScrollSpy · 滚动监听
 * 高亮当前滚动到的区块。
 */
const props = withDefaults(defineProps<{
  ids?: string[]
  offset?: number
}>(), { ids: () => [], offset: 80 })

const emit = defineEmits<{ (e: 'change', id: string): void }>()
const active = ref('')

function onScroll() {
  let cur = ''
  for (const id of props.ids) {
    const el = document.getElementById(id)
    if (el && el.getBoundingClientRect().top <= props.offset) cur = id
  }
  if (cur && cur !== active.value) { active.value = cur; emit('change', cur) }
}

onMounted(() => window.addEventListener('scroll', onScroll, { passive: true }))
onBeforeUnmount(() => window.removeEventListener('scroll', onScroll))
</script>

<template>
  <div class="ls-ss"><slot :active="active" /></div>
</template>

<style scoped>
.ls-ss { display: contents; }
</style>