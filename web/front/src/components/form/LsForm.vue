<script setup lang="ts">
/**
 * LsForm · 表单容器
 * 统一间距与提交语义；配合 LsFormItem 使用。
 */
withDefaults(defineProps<{
  disabled?: boolean
  /** 是否横向标签布局 */
  inline?: boolean
}>(), { disabled: false, inline: false })

const emit = defineEmits<{ (e: 'submit'): void }>()
</script>

<template>
  <form class="ls-form" :class="{ 'ls-form--inline': inline }" @submit.prevent="emit('submit')">
    <fieldset class="ls-form__fieldset" :disabled="disabled">
      <slot />
    </fieldset>
  </form>
</template>

<style scoped>
.ls-form {
  margin: 16px 0;
  width: 100%;
}
.ls-form--inline .ls-form__fieldset {
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
  gap: 4px 16px;
}
.ls-form__fieldset {
  border: none;
  padding: 0;
  margin: 0;
  min-width: 0;
}
.ls-form__fieldset:disabled { opacity: .6; }
</style>