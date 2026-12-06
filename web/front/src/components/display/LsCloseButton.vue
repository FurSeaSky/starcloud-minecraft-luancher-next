<script setup lang="ts">
/**
 * LsCloseButton · 关闭按钮
 * 弹层、标签关闭。
 */
withDefaults(defineProps<{
  size?: 'sm' | 'md'
  disabled?: boolean
  label?: string
}>(), { size: 'md', disabled: false, label: '关闭' })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-xb"
    :class="`ls-xb--${size}`"
    type="button"
    :disabled="disabled"
    :aria-label="label"
    @click="emit('click', $event)"
  >
    <span class="ls-xb__x" aria-hidden="true" />
  </button>
</template>

<style scoped>
.ls-xb {
  position: relative; display: inline-flex; align-items: center; justify-content: center;
  background: transparent; border: none; border-radius: 3px; cursor: pointer; color: var(--muted);
  transition: background .15s ease, color .15s ease;
}
.ls-xb:hover:not(:disabled) { background: var(--bg-deep); color: var(--text); }
.ls-xb:disabled { opacity: .45; cursor: not-allowed; }
.ls-xb--sm { width: 22px; height: 22px; }
.ls-xb--md { width: 28px; height: 28px; }
.ls-xb__x { position: relative; width: 60%; height: 60%; }
.ls-xb__x::before, .ls-xb__x::after {
  content: ''; position: absolute; top: 50%; left: 50%; width: 100%; height: 1.5px;
  background: currentColor; border-radius: 1px;
}
.ls-xb__x::before { transform: translate(-50%, -50%) rotate(45deg); }
.ls-xb__x::after { transform: translate(-50%, -50%) rotate(-45deg); }
</style>