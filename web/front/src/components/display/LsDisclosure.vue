<script setup lang="ts">
/**
 * LsDisclosure · 详情展开（受控）
 * 更多信息、隐藏内容。
 */
const props = withDefaults(defineProps<{
  open: boolean
  summary: string
  labelOpen?: string
  labelClosed?: string
}>(), { labelOpen: '收起', labelClosed: '展开' })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void }>()

function toggle() {
  emit('update:open', !props.open)
}
</script>

<template>
  <div class="ls-dis">
    <button class="ls-dis__head" type="button" @click="toggle">
      <span>{{ summary }}</span>
      <span class="ls-dis__btn">{{ open ? labelOpen : labelClosed }} {{ open ? '▴' : '▾' }}</span>
    </button>
    <Transition name="ls-dis-fade">
      <div v-if="open" class="ls-dis__body"><slot /></div>
    </Transition>
  </div>
</template>

<style scoped>
.ls-dis { border: 1px solid var(--border); border-radius: 4px; background: var(--card); overflow: hidden; }
.ls-dis__head { display: flex; align-items: center; justify-content: space-between; width: 100%; padding: 12px 14px; background: none; border: none; cursor: pointer; font-family: inherit; font-size: 13.5px; font-weight: 600; color: var(--heading); }
.ls-dis__btn { font-size: 12px; font-weight: 600; color: var(--side-text, var(--text)); }
.ls-dis__body { padding: 0 14px 14px; font-size: 13px; color: var(--text); }
.ls-dis-fade-enter-active, .ls-dis-fade-leave-active { transition: opacity .2s ease; }
.ls-dis-fade-enter-from, .ls-dis-fade-leave-to { opacity: 0; }
</style>