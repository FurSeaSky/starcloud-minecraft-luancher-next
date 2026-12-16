<script setup lang="ts">
/**
 * LsPdfViewer · PDF 预览
 * 合同、文档。使用浏览器内嵌 PDF 能力。
 */
withDefaults(defineProps<{
  src: string
  height?: number
  toolbar?: boolean
}>(), { height: 600, toolbar: true })
</script>

<template>
  <div class="ls-pdf" :style="{ height: `${height}px` }">
    <iframe
      class="ls-pdf__frame"
      :src="src"
      :title="`${toolbar ? '' : 'PDF 预览'}`"
    />
  </div>
</template>

<style scoped>
.ls-pdf { width: 100%; overflow: hidden; border: 1px solid var(--border); border-radius: 4px; background: var(--card); }
.ls-pdf__frame { width: 100%; height: 100%; border: none; }
</style>