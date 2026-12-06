<script setup lang="ts">
/**
 * LsFormStep · 分步表单容器
 * 多步注册、向导式配置。
 */
export interface LsFormStepDef {
  title: string
  desc?: string
}

const props = withDefaults(defineProps<{
  steps: LsFormStepDef[]
  current?: number
  disabled?: boolean
}>(), { steps: () => [], current: 0, disabled: false })

const emit = defineEmits<{
  (e: 'update:current', v: number): void
  (e: 'step', v: number): void
}>()

function go(i: number) {
  if (props.disabled || i < 0 || i >= props.steps.length) return
  emit('update:current', i)
  emit('step', i)
}
</script>

<template>
  <div class="ls-fstep" :class="{ 'ls-fstep--disabled': disabled }">
    <div class="ls-fstep__track">
      <template v-for="(s, i) in steps" :key="i">
        <button
          class="ls-fstep__node"
          :class="{ 'ls-fstep__node--on': i === current, 'ls-fstep__node--done': i < current }"
          type="button"
          :disabled="disabled"
          @click="go(i)"
        >
          <i class="ls-fstep__dot">{{ i < current ? '✓' : i + 1 }}</i>
          <span class="ls-fstep__meta">
            <span class="ls-fstep__title">{{ s.title }}</span>
            <span v-if="s.desc" class="ls-fstep__desc">{{ s.desc }}</span>
          </span>
        </button>
        <span v-if="i < steps.length - 1" class="ls-fstep__line" :class="{ 'ls-fstep__line--on': i < current }" />
      </template>
    </div>
    <div class="ls-fstep__body"><slot :index="current" :step="steps[current]" /></div>
  </div>
</template>

<style scoped>
.ls-fstep { margin: 14px 0; }
.ls-fstep--disabled { opacity: .6; pointer-events: none; }

.ls-fstep__track {
  display: flex;
  align-items: flex-start;
}

.ls-fstep__node {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
  border: none;
  background: transparent;
  font-family: inherit;
  cursor: pointer;
  padding: 0;
  min-width: 0;
}
.ls-fstep__dot {
  width: 26px;
  height: 26px;
  border-radius: 50%;
  border: 1.5px solid var(--border);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  font-style: normal;
  font-weight: 700;
  color: var(--muted);
  background: var(--card);
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-fstep__node--on .ls-fstep__dot {
  background: var(--side, var(--core));
  border-color: var(--side, var(--core));
  color: var(--on-side);
}
.ls-fstep__node--done .ls-fstep__dot {
  background: var(--success);
  border-color: var(--success);
  color: var(--on-side);
}

.ls-fstep__meta {
  display: flex;
  flex-direction: column;
  gap: 2px;
  text-align: center;
}
.ls-fstep__title {
  font-size: 12px;
  font-weight: 600;
  color: var(--text);
  transition: color .35s ease;
}
.ls-fstep__desc {
  font-size: 10.5px;
  color: var(--muted);
  transition: color .35s ease;
}

.ls-fstep__line {
  flex: 1;
  height: 2px;
  margin-top: 12px;
  background: var(--border);
  transition: background .2s ease;
}
.ls-fstep__line--on { background: var(--success); }

.ls-fstep__body { margin-top: 16px; }
</style>