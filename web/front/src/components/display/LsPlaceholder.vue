<script setup lang="ts">
/**
 * LsPlaceholder · 通用占位块
 * 待填充区域。
 */
withDefaults(defineProps<{
  text?: string
  height?: string
  dashed?: boolean
}>(), { text: '', height: '120px', dashed: true })
</script>

<template>
  <div class="ls-ph" :class="{ 'ls-ph--dashed': dashed }" :style="{ height }">
    <span v-if="text" class="ls-ph__text">{{ text }}</span>
    <slot v-else />
  </div>
</template>

<style scoped>
.ls-ph {
  display: flex; align-items: center; justify-content: center; width: 100%;
  background: var(--bg-deep); border-radius: 3px; color: var(--muted);
}
.ls-ph--dashed { border: 1px dashed var(--border); }
.ls-ph__text { font-size: 13px; }
</style>