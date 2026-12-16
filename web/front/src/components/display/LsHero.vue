<script setup lang="ts">
/**
 * LsHero · 首屏大区块
 * 落地页。
 */
withDefaults(defineProps<{
  title?: string
  subtitle?: string
  align?: 'left' | 'center'
}>(), { title: '', subtitle: '', align: 'center' })
</script>

<template>
  <section class="ls-hero" :class="`ls-hero--${align}`">
    <h1 v-if="title" class="ls-hero__title">{{ title }}</h1>
    <p v-if="subtitle" class="ls-hero__subtitle">{{ subtitle }}</p>
    <div class="ls-hero__actions"><slot /></div>
  </section>
</template>

<style scoped>
.ls-hero { padding: 56px 24px; }
.ls-hero--center { text-align: center; }
.ls-hero__title { margin: 0 0 14px; font-size: 34px; font-weight: 800; color: var(--heading); line-height: 1.2; }
.ls-hero__subtitle { margin: 0; font-size: 16px; color: var(--muted); max-width: 560px; line-height: 1.7; }
.ls-hero--center .ls-hero__subtitle { margin-inline: auto; }
.ls-hero__actions { margin-top: 24px; display: flex; gap: 12px; }
.ls-hero--center .ls-hero__actions { justify-content: center; }
</style>