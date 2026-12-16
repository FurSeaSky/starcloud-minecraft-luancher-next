<script setup lang="ts">
import { isLight, changeLight } from '../../assets/theme'

/**
 * LsThemeSwitcher · 主题/明暗切换
 * 个性化设置。
 */
withDefaults(defineProps<{
  size?: 'sm' | 'md'
  disabled?: boolean
}>(), { size: 'md', disabled: false })

const emit = defineEmits<{
  (e: 'toggle', light: boolean): void
}>()

function toggle() {
  const next = !isLight.value
  changeLight(next)
  emit('toggle', next)
}
</script>

<template>
  <button
    class="ls-ts"
    :class="[`ls-ts--${size}`, { 'ls-ts--dark': !isLight }]"
    type="button"
    :disabled="disabled"
    role="switch"
    :aria-checked="!isLight"
    @click="toggle"
  >
    <span class="ls-ts__track">
      <span class="ls-ts__thumb">{{ isLight ? '☀' : '☾' }}</span>
    </span>
  </button>
</template>

<style scoped>
.ls-ts { padding: 0; border: none; background: transparent; cursor: pointer; font-family: inherit; }
.ls-ts:disabled { opacity: .5; cursor: not-allowed; }
.ls-ts__track {
  position: relative; display: inline-flex; align-items: center; border-radius: 999px;
  transition: background .3s ease;
}
.ls-ts--sm .ls-ts__track { width: 44px; height: 24px; }
.ls-ts--md .ls-ts__track { width: 56px; height: 30px; }
.ls-ts__track { background: var(--bg-deep); border: 1px solid var(--border); }
.ls-ts__thumb {
  position: absolute; left: 2px; display: flex; align-items: center; justify-content: center;
  border-radius: 50%; background: var(--card); box-shadow: 0 1px 4px var(--shadow);
  transition: transform .3s ease; font-size: 12px;
}
.ls-ts--sm .ls-ts__thumb { width: 18px; height: 18px; }
.ls-ts--md .ls-ts__thumb { width: 24px; height: 24px; }
.ls-ts--dark .ls-ts__thumb { transform: translateX(100%); }
.ls-ts--sm.ls-ts--dark .ls-ts__thumb { transform: translateX(20px); }
.ls-ts--md.ls-ts--dark .ls-ts__thumb { transform: translateX(26px); }
</style>