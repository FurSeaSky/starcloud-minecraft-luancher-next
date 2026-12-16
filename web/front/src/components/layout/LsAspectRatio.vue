<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsAspectRatio · 固定宽高比容器
 */
const props = withDefaults(defineProps<{
  ratio?: number
}>(), { ratio: 1 })

const style = computed(() => ({ aspectRatio: String(props.ratio) }))
</script>

<template>
  <div class="ls-ar" :style="style"><slot /></div>
</template>

<style scoped>
.ls-ar { position: relative; width: 100%; }
</style>