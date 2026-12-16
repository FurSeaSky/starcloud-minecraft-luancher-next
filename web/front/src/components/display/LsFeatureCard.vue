<script setup lang="ts">
/**
 * LsFeatureCard · 特性介绍卡
 * 产品介绍。
 */
withDefaults(defineProps<{
  icon?: string
  title?: string
  description?: string
}>(), { icon: '', title: '', description: '' })
</script>

<template>
  <div class="ls-fc">
    <span v-if="icon" class="ls-fc__icon">{{ icon }}</span>
    <h3 v-if="title" class="ls-fc__title">{{ title }}</h3>
    <p v-if="description" class="ls-fc__desc">{{ description }}</p>
  </div>
</template>

<style scoped>
.ls-fc {
  padding: 22px 18px; text-align: center; background: var(--card);
  border: 1px solid var(--border); border-radius: 4px;
  transition: box-shadow .2s ease, border-color .2s ease;
}
.ls-fc:hover { border-color: var(--side, var(--core)); box-shadow: 0 8px 28px var(--shadow); }
.ls-fc__icon {
  width: 44px; height: 44px; margin: 0 auto 12px; display: flex; align-items: center; justify-content: center;
  border-radius: 4px; background: var(--side-soft, var(--bg-deep)); color: var(--side-text, var(--text)); font-size: 20px;
}
.ls-fc__title { margin: 0 0 8px; font-size: 15px; font-weight: 700; color: var(--heading); }
.ls-fc__desc { margin: 0; font-size: 13px; color: var(--muted); line-height: 1.6; }
</style>