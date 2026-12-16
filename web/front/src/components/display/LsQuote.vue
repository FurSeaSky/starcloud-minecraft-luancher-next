<script setup lang="ts">
/**
 * LsQuote · 引用块
 * 引用内容。
 */
withDefaults(defineProps<{
  cite?: string
}>(), { cite: '' })
</script>

<template>
  <blockquote class="ls-quote">
    <slot />
    <footer v-if="cite" class="ls-quote__cite">— {{ cite }}</footer>
  </blockquote>
</template>

<style scoped>
.ls-quote {
  margin: 14px 0; padding: 12px 16px; border-left: 3px solid var(--side, var(--core));
  background: var(--bg-deep); border-radius: 0 3px 3px 0; color: var(--text); font-style: italic;
}
.ls-quote__cite { margin-top: 8px; font-size: 12.5px; font-style: normal; color: var(--muted); }
</style>