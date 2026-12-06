<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsRatingScale · 刻度式评分
 * 问卷、量表；连续刻度单选。
 */
const props = withDefaults(defineProps<{
  modelValue?: number
  min?: number
  max?: number
  /** 两端文案 */
  lowLabel?: string
  highLabel?: string
  disabled?: boolean
}>(), { modelValue: 0, min: 0, max: 10, lowLabel: '', highLabel: '', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'change', v: number): void
}>()

const points = computed(() => Array.from({ length: props.max - props.min + 1 }, (_, i) => props.min + i))

function pick(v: number) {
  if (props.disabled) return
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-rs" :class="{ 'ls-rs--disabled': disabled }">
    <div class="ls-rs__scale">
      <button
        v-for="p in points"
        :key="p"
        class="ls-rs__point"
        :class="{ 'ls-rs__point--on': p === modelValue }"
        type="button"
        :disabled="disabled"
        @click="pick(p)"
      >
        <i class="ls-rs__mark" :class="{ 'ls-rs__mark--on': p === modelValue }" />
        <span class="ls-rs__num">{{ p }}</span>
      </button>
    </div>
    <div v-if="lowLabel || highLabel" class="ls-rs__labels">
      <span class="ls-rs__low">{{ lowLabel }}</span>
      <span class="ls-rs__high">{{ highLabel }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-rs { margin: 12px 0; }
.ls-rs--disabled { opacity: .5; pointer-events: none; }

.ls-rs__scale {
  display: flex;
  align-items: center;
  gap: 0;
  background: var(--bg-deep);
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 8px;
}

.ls-rs__point {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 4px;
  border: none;
  background: transparent;
  cursor: pointer;
  padding: 0;
  font-family: inherit;
}
.ls-rs__point:hover .ls-rs__num { color: var(--side-text, var(--text)); }

.ls-rs__mark {
  width: 14px;
  height: 14px;
  border: 1.5px solid var(--border);
  border-radius: 50%;
  background: var(--card);
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-rs__mark--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  box-shadow: 0 0 0 2px color-mix(in srgb, var(--side, var(--core)) 22%, transparent);
}

.ls-rs__num {
  font-size: 10.5px;
  font-weight: 600;
  color: var(--muted);
  font-variant-numeric: tabular-nums;
  transition: color .2s ease;
}
.ls-rs__point--on .ls-rs__num { color: var(--side-text, var(--text)); }

.ls-rs__labels {
  display: flex;
  justify-content: space-between;
  margin-top: 6px;
}
.ls-rs__low,
.ls-rs__high {
  font-size: 11px;
  color: var(--muted);
  transition: color .35s ease;
}
</style>