<script setup lang="ts">
/**
 * LsMenuButton · 汉堡菜单按钮
 * 移动端导航。
 */
withDefaults(defineProps<{
  open?: boolean
  disabled?: boolean
  label?: string
}>(), { open: false, disabled: false, label: '菜单' })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <button
    class="ls-mb"
    :class="{ 'ls-mb--open': open }"
    type="button"
    :disabled="disabled"
    :aria-label="label"
    :aria-expanded="open"
    @click="emit('click', $event)"
  >
    <span class="ls-mb__bar" />
    <span class="ls-mb__bar" />
    <span class="ls-mb__bar" />
  </button>
</template>

<style scoped>
.ls-mb {
  display: inline-flex; flex-direction: column; align-items: center; justify-content: center;
  gap: 4px; width: 34px; height: 34px; background: transparent;
  border: 1px solid var(--border); border-radius: 3px; cursor: pointer;
  transition: border-color .15s ease;
}
.ls-mb:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-mb:disabled { opacity: .45; cursor: not-allowed; }
.ls-mb__bar { width: 16px; height: 2px; border-radius: 1px; background: var(--text); transition: transform .2s ease; }
.ls-mb--open .ls-mb__bar:nth-child(1) { transform: translateY(6px) rotate(45deg); }
.ls-mb--open .ls-mb__bar:nth-child(2) { opacity: 0; }
.ls-mb--open .ls-mb__bar:nth-child(3) { transform: translateY(-6px) rotate(-45deg); }
</style>