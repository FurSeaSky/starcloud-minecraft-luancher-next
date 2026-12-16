<script setup lang="ts">
/**
 * LsField · 表单行
 * 标签与控件分列对齐：说明文案在左，交互在右。
 * 只做布局，不接管状态；需要错误提示时用 LsInput 自带的 status/message。
 */
withDefaults(defineProps<{
  label: string
  /** 补充说明，解释该项为什么要改，而不是重复标签 */
  hint?: string
  /** 竖排：控件需要整行宽度时使用 */
  stacked?: boolean
}>(), { hint: '', stacked: false })
</script>

<template>
  <div class="ls-field-row" :class="{ 'ls-field-row--stacked': stacked }">
    <div class="ls-field-row__label">
      <span class="ls-field-row__title">{{ label }}</span>
      <span v-if="hint" class="ls-field-row__hint">{{ hint }}</span>
    </div>
    <div class="ls-field-row__control">
      <slot />
    </div>
  </div>
</template>

<style scoped>
.ls-field-row {
  display: grid;
  grid-template-columns: minmax(0, 1fr) minmax(0, 1.1fr);
  align-items: center;
  gap: var(--space-comfortable);
  padding: var(--space-regular) 0;
  border-bottom: 1px solid var(--border);
}
.ls-field-row:last-child { border-bottom: none; }

.ls-field-row--stacked {
  grid-template-columns: minmax(0, 1fr);
  align-items: stretch;
  gap: var(--space-compact);
}

.ls-field-row__label {
  display: flex;
  flex-direction: column;
  gap: var(--space-tight);
  min-width: 0;
}

.ls-field-row__title {
  font-size: 13.5px;
  font-weight: 600;
  color: var(--heading);
  transition: color .35s ease;
}

.ls-field-row__hint {
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}

.ls-field-row__control {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: var(--space-compact);
  min-width: 0;
}
.ls-field-row--stacked .ls-field-row__control { justify-content: stretch; }

@media (max-width: 720px) {
  .ls-field-row { grid-template-columns: minmax(0, 1fr); }
  .ls-field-row__control { justify-content: flex-start; }
}
</style>
