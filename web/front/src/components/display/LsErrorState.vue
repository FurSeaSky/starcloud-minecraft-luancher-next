<script setup lang="ts">
/**
 * LsErrorState · 错误/网络异常状态
 * 加载失败。
 */
withDefaults(defineProps<{
  title?: string
  description?: string
  retryText?: string
}>(), { title: '出错了', description: '加载失败，请稍后重试', retryText: '重试' })

const emit = defineEmits<{ (e: 'retry'): void }>()
</script>

<template>
  <div class="ls-es">
    <span class="ls-es__icon">⚠</span>
    <p class="ls-es__title">{{ title }}</p>
    <p class="ls-es__desc">{{ description }}</p>
    <button class="ls-es__btn" type="button" @click="emit('retry')">{{ retryText }}</button>
  </div>
</template>

<style scoped>
.ls-es { display: flex; flex-direction: column; align-items: center; justify-content: center; padding: 40px 20px; text-align: center; }
.ls-es__icon { font-size: 34px; color: #ef4444; }
.ls-es__title { margin: 12px 0 4px; font-size: 14px; font-weight: 600; color: var(--heading); }
.ls-es__desc { margin: 0 0 16px; font-size: 12.5px; color: var(--muted); }
.ls-es__btn {
  padding: 8px 18px; font-family: inherit; font-size: 13px; font-weight: 600;
  border-radius: 3px; cursor: pointer; background: var(--side, var(--core)); color: var(--on-side); border: none;
  transition: opacity .2s ease;
}
.ls-es__btn:hover { opacity: .88; }
</style>