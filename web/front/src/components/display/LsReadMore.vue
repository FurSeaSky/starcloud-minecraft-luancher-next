<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsReadMore · 长文展开/收起
 * 商品描述。
 */
const props = withDefaults(defineProps<{
  text: string
  max?: number
  labelMore?: string
  labelLess?: string
}>(), { max: 120, labelMore: '展开', labelLess: '收起' })

const expanded = ref(false)
const clamp = computed(() => !expanded.value && props.text.length > props.max)
const shown = computed(() => clamp.value ? `${props.text.slice(0, props.max)}…` : props.text)
</script>

<template>
  <p class="ls-rm">
    <span class="ls-rm__text">{{ shown }}</span>
    <button v-if="text.length > max" class="ls-rm__btn" type="button" @click="expanded = !expanded">
      {{ expanded ? labelLess : labelMore }}
    </button>
  </p>
</template>

<style scoped>
.ls-rm { margin: 0; font-size: 13px; line-height: 1.7; color: var(--text); }
.ls-rm__btn { border: none; background: none; padding: 0; margin-left: 4px; font-family: inherit; font-size: 13px; font-weight: 600; color: var(--side-text, var(--text)); cursor: pointer; }
</style>