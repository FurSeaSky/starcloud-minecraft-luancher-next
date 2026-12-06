<script setup lang="ts">
/**
 * LsPopoverCard · 悬停卡片
 * 富内容提示。
 */
withDefaults(defineProps<{
  title?: string
  width?: string
}>(), { title: '', width: '260px' })
</script>

<template>
  <div class="ls-pc">
    <div class="ls-pc__trigger"><slot name="trigger" /></div>
    <div class="ls-pc__card" :style="{ width }">
      <div v-if="title" class="ls-pc__title">{{ title }}</div>
      <div class="ls-pc__body"><slot /></div>
    </div>
  </div>
</template>

<style scoped>
.ls-pc { position: relative; display: inline-block; }
.ls-pc__trigger { cursor: pointer; }
.ls-pc__card {
  position: absolute; z-index: 1400; top: calc(100% + 8px); left: 0; padding: 14px;
  background: var(--card); border: 1px solid var(--border); border-radius: 6px; box-shadow: 0 16px 40px var(--shadow);
  opacity: 0; pointer-events: none; transition: opacity .15s ease;
}
.ls-pc:hover .ls-pc__card { opacity: 1; pointer-events: auto; }
.ls-pc__title { margin-bottom: 8px; font-size: 14px; font-weight: 700; color: var(--heading); }
.ls-pc__body { font-size: 13px; color: var(--text); }
</style>