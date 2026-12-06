<script setup lang="ts">
/**
 * LsInspector · 属性检查器
 * 属性面板。
 */
withDefaults(defineProps<{
  title?: string
}>(), { title: '属性' })
</script>

<template>
  <div class="ls-insp">
    <header class="ls-insp__head">
      <h4 class="ls-insp__title">{{ title }}</h4>
      <slot name="actions" />
    </header>
    <div class="ls-insp__body"><slot /></div>
  </div>
</template>

<style scoped>
.ls-insp { display: flex; flex-direction: column; height: 100%; background: var(--card); border: 1px solid var(--border); border-radius: 4px; overflow: hidden; }
.ls-insp__head { display: flex; align-items: center; justify-content: space-between; padding: 12px 14px; border-bottom: 1px solid var(--border); }
.ls-insp__title { margin: 0; font-size: 13.5px; font-weight: 700; color: var(--heading); }
.ls-insp__body { flex: 1; padding: 14px; overflow-y: auto; font-size: 13px; color: var(--text); }
</style>