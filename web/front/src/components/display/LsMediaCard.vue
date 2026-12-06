<script setup lang="ts">
/**
 * LsMediaCard · 图文卡片
 * 内容流。
 */
withDefaults(defineProps<{
  src?: string
  title?: string
  description?: string
  meta?: string
}>(), { src: '', title: '', description: '', meta: '' })
</script>

<template>
  <article class="ls-mc">
    <div v-if="src" class="ls-mc__media">
      <img class="ls-mc__img" :src="src" :alt="title">
    </div>
    <div class="ls-mc__body">
      <h3 v-if="title" class="ls-mc__title">{{ title }}</h3>
      <p v-if="description" class="ls-mc__desc">{{ description }}</p>
      <span v-if="meta" class="ls-mc__meta">{{ meta }}</span>
    </div>
  </article>
</template>

<style scoped>
.ls-mc {
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
  overflow: hidden; transition: box-shadow .2s ease;
}
.ls-mc:hover { box-shadow: 0 8px 28px var(--shadow); }
.ls-mc__media { width: 100%; aspect-ratio: 16 / 9; overflow: hidden; background: var(--bg-deep); }
.ls-mc__img { width: 100%; height: 100%; object-fit: cover; display: block; }
.ls-mc__body { padding: 14px; }
.ls-mc__title { margin: 0 0 6px; font-size: 15px; font-weight: 700; color: var(--heading); }
.ls-mc__desc { margin: 0 0 8px; font-size: 13px; color: var(--muted); line-height: 1.6; }
.ls-mc__meta { font-size: 12px; color: var(--muted); opacity: .8; }
</style>