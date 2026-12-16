<script setup lang="ts">
/**
 * LsLoadingOverlay · 加载遮罩
 * 阻塞式加载。
 */
withDefaults(defineProps<{
  visible?: boolean
  label?: string
}>(), { visible: false, label: '加载中…' })
</script>

<template>
  <div v-if="visible" class="ls-lo">
    <span class="ls-lo__ring" />
    <span v-if="label" class="ls-lo__label">{{ label }}</span>
  </div>
</template>

<style scoped>
.ls-lo {
  position: absolute; inset: 0; display: flex; flex-direction: column; align-items: center; justify-content: center; gap: 12px;
  background: var(--bg); z-index: 120; border-radius: inherit;
}
.ls-lo__ring { width: 28px; height: 28px; border: 3px solid var(--border); border-top-color: var(--side, var(--core)); border-radius: 50%; animation: ls-lo-spin .8s linear infinite; }
.ls-lo__label { font-size: 13px; color: var(--muted); }
@keyframes ls-lo-spin { to { transform: rotate(360deg); } }
</style>