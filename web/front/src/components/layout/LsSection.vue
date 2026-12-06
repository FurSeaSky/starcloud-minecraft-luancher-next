<script setup lang="ts">
/**
 * LsSection · 区块容器
 */
withDefaults(defineProps<{
  title?: string
  desc?: string
}>(), { title: '', desc: '' })
</script>

<template>
  <section class="ls-section">
    <header v-if="title || desc || $slots.header" class="ls-section__head">
      <slot name="header">
        <h3 v-if="title" class="ls-section__title">{{ title }}</h3>
        <p v-if="desc" class="ls-section__desc">{{ desc }}</p>
      </slot>
    </header>
    <div class="ls-section__body"><slot /></div>
  </section>
</template>

<style scoped>
.ls-section { display: flex; flex-direction: column; gap: 12px; }
.ls-section__title { margin: 0; font-size: 15px; color: var(--heading); }
.ls-section__desc { margin: 4px 0 0; font-size: 12.5px; color: var(--muted); }
</style>