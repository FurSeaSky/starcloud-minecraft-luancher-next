<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsMaskedText · 脱敏文本
 * 手机号、证件、银行卡。
 */
const props = withDefaults(defineProps<{
  text: string
  visible?: number
  mask?: string
}>(), { visible: 3, mask: '*' })

const masked = computed(() => {
  const t = props.text
  if (!t || t.length <= props.visible * 2) return t
  const head = t.slice(0, props.visible)
  const tail = t.slice(-props.visible)
  return `${head}${props.mask.repeat(Math.max(3, t.length - props.visible * 2))}${tail}`
})
</script>

<template>
  <span class="ls-mt">{{ masked }}</span>
</template>

<style scoped>
.ls-mt { font-variant-numeric: tabular-nums; letter-spacing: .03em; }
</style>