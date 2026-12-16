<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsText · 文字
 * 把设计系统的排版层级组件化；文案由使用方注入。
 */
const props = withDefaults(defineProps<{
  /** 排版层级 */
  variant?: 'h1' | 'h2' | 'h3' | 'body' | 'label' | 'stat' | 'stat-gold'
  /** 实际渲染的标签；缺省时按 variant 推导 */
  as?: string
}>(), { variant: 'body', as: '' })

const Tag = computed(() => props.as || ({
  h1: 'h1', h2: 'h2', h3: 'h3',
  body: 'p', label: 'span', stat: 'div', 'stat-gold': 'div',
} as Record<string, string>)[props.variant] || 'span')
</script>

<template>
  <component :is="Tag" class="ls-text" :class="`ls-text--${variant}`">
    <slot />
  </component>
</template>

<style scoped>
.ls-text { margin: 0; transition: color .35s ease; }

.ls-text--h1 {
  font-size: 30px;
  font-weight: 700;
  line-height: 1.3;
  letter-spacing: -0.01em;
  color: var(--heading);
}
.ls-text--h2 { font-size: 17px; font-weight: 600; color: var(--heading); }
.ls-text--h3 {
  font-size: 12px;
  font-weight: 700;
  letter-spacing: .12em;
  text-transform: uppercase;
  color: var(--muted);
}
.ls-text--body { font-size: 14.5px; line-height: 1.85; color: var(--text); }
.ls-text--label {
  font-size: 11px;
  font-weight: 600;
  letter-spacing: .18em;
  text-transform: uppercase;
  color: var(--muted);
}
.ls-text--stat {
  font-size: 30px;
  font-weight: 700;
  letter-spacing: -0.02em;
  color: var(--heading);
}
.ls-text--stat-gold {
  font-size: 30px;
  font-weight: 700;
  letter-spacing: -0.02em;
  color: var(--gold-text);
}
</style>
