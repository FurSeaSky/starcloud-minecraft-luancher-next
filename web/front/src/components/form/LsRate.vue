<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsRate · 星级打分
 * 评价采集、评分展示；只读时用于评分展示。
 */
const props = withDefaults(defineProps<{
  modelValue?: number
  max?: number
  disabled?: boolean
  readonly?: boolean
  /** 自定义字符，默认星号 */
  char?: string
}>(), { modelValue: 0, max: 5, disabled: false, readonly: false, char: '★' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'change', v: number): void
}>()

const stars = computed(() => Array.from({ length: props.max }, (_, i) => i + 1))

function pick(v: number) {
  if (props.disabled || props.readonly) return
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-rate" :class="{ 'ls-rate--readonly': readonly }">
    <button
      v-for="s in stars"
      :key="s"
      class="ls-rate__star"
      :class="{ 'ls-rate__star--on': s <= Math.round(modelValue) }"
      type="button"
      :disabled="disabled || readonly"
      :tabindex="readonly ? -1 : 0"
      @click="pick(s)"
    >{{ char }}</button>
    <span v-if="modelValue > 0" class="ls-rate__value">{{ modelValue }}/{{ max }}</span>
  </div>
</template>

<style scoped>
.ls-rate {
  display: inline-flex;
  align-items: center;
  gap: 2px;
  margin: 8px 0;
}
.ls-rate--readonly { pointer-events: none; }

.ls-rate__star {
  border: none;
  background: transparent;
  padding: 0;
  font-size: 20px;
  line-height: 1;
  color: var(--border);
  cursor: pointer;
  transition: color .15s ease, transform .15s ease;
}
.ls-rate__star:hover:not(:disabled) { transform: scale(1.12); }
.ls-rate__star--on { color: var(--gold-soft, var(--gold-text)); }
.ls-rate__star:disabled { cursor: default; }

.ls-rate__value {
  margin-left: 8px;
  font-size: 12.5px;
  font-weight: 600;
  color: var(--muted);
  font-variant-numeric: tabular-nums;
  transition: color .35s ease;
}
</style>