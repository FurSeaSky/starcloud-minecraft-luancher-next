<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsCollapse · 折叠面板
 * FAQ、设置分组。
 */
const props = withDefaults(defineProps<{
  title?: string
  open?: boolean
  disabled?: boolean
}>(), { title: '', open: false, disabled: false })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void }>()

const local = ref(props.open)
function toggle() {
  if (props.disabled) return
  local.value = !local.value
  emit('update:open', local.value)
}
</script>

<template>
  <div class="ls-col" :class="{ 'ls-col--open': local, 'ls-col--disabled': disabled }">
    <button class="ls-col__head" type="button" :disabled="disabled" @click="toggle">
      <span class="ls-col__title">{{ title }}</span>
      <span class="ls-col__arrow">▾</span>
    </button>
    <Transition name="ls-col-fade">
      <div v-if="local" class="ls-col__body">
        <slot />
      </div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-col { border: 1px solid var(--border); border-radius: 4px; background: var(--card); }
.ls-col--disabled { opacity: .5; }
.ls-col__head {
  display: flex; align-items: center; justify-content: space-between; gap: 12px;
  width: 100%; padding: 12px 14px; background: none; border: none; cursor: pointer; font-family: inherit;
}
.ls-col__title { font-size: 13.5px; font-weight: 600; color: var(--heading); }
.ls-col__arrow { color: var(--muted); transition: transform .25s ease; }
.ls-col--open .ls-col__arrow { transform: rotate(180deg); }
.ls-col__body { padding: 0 14px 14px; font-size: 13px; color: var(--text); }
.ls-col-fade-enter-active, .ls-col-fade-leave-active { transition: opacity .2s ease; }
.ls-col-fade-enter-from, .ls-col-fade-leave-to { opacity: 0; }
</style>