<script setup lang="ts">
import { isLight, changeLight } from '@/assets/theme'
import LsPillButton from '@/components/base/LsPillButton.vue'

/**
 * DemoSwitches · Demo 页全局开关
 * 亮暗主题切换 + 倾诉/包容状态切换（两者正交）。
 */
defineProps<{ side: 'speak' | 'hold' }>()
const emit = defineEmits<{ (e: 'update:side', v: 'speak' | 'hold'): void }>()
</script>

<template>
  <div class="demo-switches">
    <div class="demo-switches__row">
      <LsPillButton
        variant="ghost"
        :active="side === 'speak'"
        @click="emit('update:side', 'speak')"
      >倾诉</LsPillButton>
      <LsPillButton
        variant="ghost"
        :active="side === 'hold'"
        @click="emit('update:side', 'hold')"
      >包容</LsPillButton>
    </div>
    <button
      class="demo-switches__theme"
      type="button"
      @click="changeLight(!isLight)"
    >
      <i class="demo-switches__icon" :class="{ 'demo-switches__icon--dark': !isLight }" />
      {{ isLight ? '亮' : '暗' }}
    </button>
  </div>
</template>

<style scoped>
.demo-switches {
  position: fixed;
  top: 20px;
  right: 20px;
  z-index: 1200;
  display: flex;
  align-items: center;
  gap: 8px;
}

.demo-switches__row {
  display: flex;
  gap: 6px;
  padding: 4px;
  border-radius: 999px;
  background: var(--card);
  border: 1px solid var(--border);
  box-shadow: 0 2px 10px var(--shadow);
}

.demo-switches__theme {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 9px 16px;
  border-radius: 999px;
  background: var(--card);
  border: 1px solid var(--border);
  color: var(--text);
  font-size: 12.5px;
  font-weight: 600;
  font-family: inherit;
  letter-spacing: .04em;
  cursor: pointer;
  box-shadow: 0 2px 10px var(--shadow);
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease, color .35s ease;
}
.demo-switches__theme:hover { opacity: .9; }

.demo-switches__icon {
  width: 14px; height: 14px;
  border-radius: 50%;
  border: 2px solid currentColor;
  transition: all .35s ease;
}
.demo-switches__icon--dark {
  border: none;
  background: currentColor;
  box-shadow: -4px -3px 0 -1px var(--card);
}
</style>
