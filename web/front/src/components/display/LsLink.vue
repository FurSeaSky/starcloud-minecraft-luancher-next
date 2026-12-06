<script setup lang="ts">
/**
 * LsLink · 链接
 * 跳转、外部链接。
 */
withDefaults(defineProps<{
  href: string
  external?: boolean
  underline?: boolean
}>(), { external: false, underline: true })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <a
    class="ls-link"
    :class="{ 'ls-link--no-u': !underline }"
    :href="href"
    :target="external ? '_blank' : undefined"
    :rel="external ? 'noopener noreferrer' : undefined"
    @click="emit('click', $event)"
  >
    <slot />
    <span v-if="external" class="ls-link__ext">↗</span>
  </a>
</template>

<style scoped>
.ls-link { color: var(--side-text, var(--text)); font-weight: 600; text-decoration: underline; text-underline-offset: 3px; cursor: pointer; }
.ls-link:hover { opacity: .82; }
.ls-link--no-u { text-decoration: none; }
.ls-link__ext { margin-left: 2px; font-size: 11px; }
</style>