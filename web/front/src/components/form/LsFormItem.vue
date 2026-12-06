<script setup lang="ts">
import LsErrorText from './LsErrorText.vue'
import LsHelperText from './LsHelperText.vue'
import LsLabel from './LsLabel.vue'

/**
 * LsFormItem · 标签 + 控件 + 校验错误布局
 * 所有需要校验的表单项。
 */
withDefaults(defineProps<{
  label?: string
  required?: boolean
  /** 校验错误文案 */
  error?: string
  /** 辅助说明文案 */
  helper?: string
  /** 标签宽度（px） */
  labelWidth?: number
}>(), { label: '', required: false, error: '', helper: '', labelWidth: undefined })
</script>

<template>
  <div class="ls-fi" :class="{ 'ls-fi--error': !!error }">
    <div class="ls-fi__label" :style="labelWidth ? { width: `${labelWidth}px` } : undefined">
      <LsLabel :required="required">
        <template v-if="label">{{ label }}</template>
      </LsLabel>
    </div>
    <div class="ls-fi__main">
      <div class="ls-fi__control"><slot /></div>
      <LsErrorText v-if="error" :show="true">{{ error }}</LsErrorText>
      <LsHelperText v-else-if="helper">{{ helper }}</LsHelperText>
    </div>
  </div>
</template>

<style scoped>
.ls-fi {
  display: flex;
  align-items: flex-start;
  gap: 16px;
  margin: 10px 0;
}

.ls-fi__label {
  flex: none;
  min-width: 72px;
  display: flex;
  align-items: center;
  padding-top: 8px;
}

.ls-fi__main {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.ls-fi__control { display: flex; align-items: center; gap: 8px; }

@media (max-width: 720px) {
  .ls-fi { flex-direction: column; gap: 6px; }
  .ls-fi__label { padding-top: 0; }
}
</style>