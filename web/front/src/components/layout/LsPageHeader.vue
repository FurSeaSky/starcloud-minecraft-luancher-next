<script setup lang="ts">
/**
 * LsPageHeader · 页头
 */
withDefaults(defineProps<{
  title?: string
  subtitle?: string
}>(), { title: '', subtitle: '' })
</script>

<template>
  <header class="ls-ph">
    <div class="ls-ph__info">
      <h2 class="ls-ph__title">{{ title }}</h2>
      <p v-if="subtitle" class="ls-ph__subtitle">{{ subtitle }}</p>
    </div>
    <div v-if="$slots.actions" class="ls-ph__actions"><slot name="actions" /></div>
  </header>
</template>

<style scoped>
.ls-ph { display: flex; align-items: center; justify-content: space-between; gap: 16px; padding: 16px 0; }
.ls-ph__title { margin: 0; font-size: 20px; color: var(--heading); }
.ls-ph__subtitle { margin: 4px 0 0; font-size: 13px; color: var(--muted); }
.ls-ph__actions { display: flex; gap: 10px; }
</style>