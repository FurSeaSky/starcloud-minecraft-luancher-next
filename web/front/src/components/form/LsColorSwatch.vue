<script setup lang="ts">
/**
 * LsColorSwatch · 颜色小色块
 * 配色展示、色值预览。
 */
withDefaults(defineProps<{
  color: string
  size?: string
  /** 是否可点击选中 */
  active?: boolean
  disabled?: boolean
}>(), { size: '1.5rem', active: false, disabled: false })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-swatch"
    :class="{ 'ls-swatch--active': active }"
    type="button"
    :disabled="disabled"
    :style="{ width: size, height: size, background: color }"
    :aria-label="color"
    @click="emit('click', $event)"
  />
</template>

<style scoped>
.ls-swatch {
  flex: none;
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 0;
  cursor: pointer;
  transition: transform .15s ease, box-shadow .2s ease, border-color .2s ease;
}
.ls-swatch:hover:not(:disabled) { transform: scale(1.1); }
.ls-swatch:disabled { opacity: .4; cursor: not-allowed; }
.ls-swatch--active {
  box-shadow: 0 0 0 2px var(--card), 0 0 0 4px var(--side, var(--core));
  border-color: transparent;
}
</style>