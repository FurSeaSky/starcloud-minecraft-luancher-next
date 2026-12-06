<script setup lang="ts">
/**
 * LsAccordionPanel · 可折叠面板
 */
withDefaults(defineProps<{
  title?: string
  open?: boolean
}>(), { title: '', open: false })

const emit = defineEmits<{ (e: 'update:open', v: boolean): void }>()
</script>

<template>
  <div class="ls-ap">
    <button class="ls-ap__head" type="button" @click="emit('update:open', !open)">
      <span>{{ title }}</span>
      <span class="ls-ap__arrow" :class="{ 'ls-ap__arrow--open': open }">▸</span>
    </button>
    <div v-show="open" class="ls-ap__body"><slot /></div>
  </div>
</template>

<style scoped>
.ls-ap { border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-ap__head { display: flex; align-items: center; justify-content: space-between; width: 100%; padding: 12px 16px; font-family: inherit; font-size: 14px; color: var(--heading); background: var(--bg-deep); border: none; cursor: pointer; }
.ls-ap__arrow { transition: transform .2s ease; color: var(--muted); }
.ls-ap__arrow--open { transform: rotate(90deg); }
.ls-ap__body { padding: 14px 16px; }
</style>