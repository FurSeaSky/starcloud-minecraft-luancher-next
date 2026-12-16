<script setup lang="ts">
/**
 * LsStepWizard · 分步向导
 * 多步表单。
 */
export interface LsWizardStep { key: string; label: string; desc?: string }

const props = withDefaults(defineProps<{
  steps?: LsWizardStep[]
  current?: number
  nextLabel?: string
  prevLabel?: string
  finishLabel?: string
}>(), { steps: () => [], current: 0, nextLabel: '下一步', prevLabel: '上一步', finishLabel: '完成' })

const emit = defineEmits<{
  (e: 'update:current', v: number): void
  (e: 'finish'): void
}>()

const isLast = () => props.current >= props.steps.length - 1
function next() {
  if (isLast()) { emit('finish'); return }
  emit('update:current', props.current + 1)
}
function prev() { emit('update:current', Math.max(0, props.current - 1)) }
</script>

<template>
  <div class="ls-sw">
    <div class="ls-sw__header">
      <span
        v-for="(s, i) in steps"
        :key="s.key"
        class="ls-sw__step"
        :class="{ 'ls-sw__step--active': i === current, 'ls-sw__step--done': i < current }"
      >
        <span class="ls-sw__dot">{{ i < current ? '✓' : i + 1 }}</span>
        <span class="ls-sw__label">{{ s.label }}</span>
      </span>
    </div>
    <div class="ls-sw__body">
      <slot :index="current" :step="steps[current]" />
    </div>
    <div class="ls-sw__footer">
      <button class="ls-sw__btn ls-sw__btn--ghost" type="button" :disabled="current === 0" @click="prev">{{ prevLabel }}</button>
      <button class="ls-sw__btn ls-sw__btn--primary" type="button" @click="next">{{ isLast() ? finishLabel : nextLabel }}</button>
    </div>
  </div>
</template>

<style scoped>
.ls-sw { border: 1px solid var(--border); border-radius: 4px; padding: 16px; }
.ls-sw__header { display: flex; gap: 8px; margin-bottom: 16px; flex-wrap: wrap; }
.ls-sw__step { display: inline-flex; align-items: center; gap: 6px; }
.ls-sw__dot {
  width: 22px; height: 22px; border-radius: 50%; display: flex; align-items: center; justify-content: center;
  font-size: 12px; font-weight: 700; color: var(--muted); background: var(--bg-deep); border: 1px solid var(--border);
}
.ls-sw__step--done .ls-sw__dot { color: var(--on-side); background: var(--side, var(--core)); border-color: transparent; }
.ls-sw__step--active .ls-sw__dot { color: var(--side-text, var(--text)); border-color: var(--side, var(--core)); }
.ls-sw__label { font-size: 13px; font-weight: 600; color: var(--text); }
.ls-sw__body { min-height: 60px; }
.ls-sw__footer { display: flex; justify-content: space-between; gap: 10px; margin-top: 16px; }
.ls-sw__btn { padding: 8px 18px; font-family: inherit; font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; }
.ls-sw__btn:disabled { opacity: .45; cursor: not-allowed; }
.ls-sw__btn--ghost { background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-sw__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
</style>