<script setup lang="ts">
import { computed } from 'vue'

/**
 * LsNpsInput · 净推荐值打分
 * 0~10 分制；用户调研。
 */
const props = withDefaults(defineProps<{
  modelValue?: number | null
  lowLabel?: string
  highLabel?: string
  disabled?: boolean
}>(), { modelValue: null, lowLabel: '不推荐', highLabel: '强烈推荐', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: number): void
  (e: 'change', v: number): void
}>()

const scores = computed(() => Array.from({ length: 11 }, (_, i) => i))

const segment = computed(() => {
  if (props.modelValue === null) return ''
  if (props.modelValue <= 6) return 'detractor'
  if (props.modelValue <= 8) return 'passive'
  return 'promoter'
})

function pick(v: number) {
  if (props.disabled) return
  emit('update:modelValue', v)
  emit('change', v)
}
</script>

<template>
  <div class="ls-nps" :class="{ 'ls-nps--disabled': disabled }">
    <div class="ls-nps__grid">
      <button
        v-for="s in scores"
        :key="s"
        class="ls-nps__cell"
        :class="{ 'ls-nps__cell--on': s === modelValue }"
        type="button"
        :disabled="disabled"
        @click="pick(s)"
      >{{ s }}</button>
    </div>
    <div class="ls-nps__meta" :class="`ls-nps__meta--${segment}`">
      <span class="ls-nps__low">{{ lowLabel }}</span>
      <span v-if="segment" class="ls-nps__seg">{{ segment === 'detractor' ? '贬损者' : segment === 'passive' ? '被动者' : '推荐者' }}</span>
      <span class="ls-nps__high">{{ highLabel }}</span>
    </div>
  </div>
</template>

<style scoped>
.ls-nps { margin: 12px 0; max-width: 560px; }
.ls-nps--disabled { opacity: .5; pointer-events: none; }

.ls-nps__grid {
  display: grid;
  grid-template-columns: repeat(11, 1fr);
  gap: 4px;
}

.ls-nps__cell {
  aspect-ratio: 1 / 1.2;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  color: var(--text);
  font-size: 12px;
  font-weight: 600;
  font-family: inherit;
  cursor: pointer;
  font-variant-numeric: tabular-nums;
  transition: all .15s ease;
}
.ls-nps__cell:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-nps__cell--on {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}

.ls-nps__meta {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: 8px;
  font-size: 11px;
  color: var(--muted);
  transition: color .35s ease;
}
.ls-nps__seg {
  font-weight: 700;
  letter-spacing: .04em;
}
.ls-nps__meta--detractor .ls-nps__seg { color: var(--error); }
.ls-nps__meta--passive .ls-nps__seg { color: var(--warning); }
.ls-nps__meta--promoter .ls-nps__seg { color: var(--success); }
</style>