<script setup lang="ts">
/**
 * LsTextSelectBox · 可选中文本的展示/输入框
 * 需复制、选词的内容展示。
 */
withDefaults(defineProps<{
  label?: string
  readonly?: boolean
  disabled?: boolean
}>(), { label: '', readonly: true, disabled: false })
</script>

<template>
  <div class="ls-tsb" :class="{ 'ls-tsb--disabled': disabled }">
    <span v-if="label" class="ls-tsb__label">{{ label }}</span>
    <div class="ls-tsb__box">
      <span class="ls-tsb__text"><slot /></span>
    </div>
  </div>
</template>

<style scoped>
.ls-tsb { margin: 10px 0; }

.ls-tsb__label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  margin-bottom: 5px;
  letter-spacing: .02em;
  transition: color .35s ease;
}
.ls-tsb--disabled { opacity: .55; }

.ls-tsb__box {
  padding: 10px 12px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--bg-deep);
  transition: background .35s ease, border-color .35s ease;
}

.ls-tsb__text {
  font-size: 13px;
  line-height: 1.7;
  color: var(--text);
  user-select: text;
  white-space: pre-wrap;
  word-break: break-word;
  transition: color .35s ease;
}
</style>