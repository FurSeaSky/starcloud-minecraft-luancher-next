<script setup lang="ts">
/**
 * LsCard · 卡片
 * 左侧竖向色带继承状态容器的 --side（或金色）。
 */
withDefaults(defineProps<{
  /** 左侧色带颜色来源 */
  accent?: 'side' | 'gold' | 'none'
  title?: string
}>(), { accent: 'side', title: '' })
</script>

<template>
  <div class="ls-card" :class="[`ls-card--${accent}`]">
    <header v-if="title || $slots.header" class="ls-card__head">
      <slot name="header">
        <h2 class="ls-card__title">{{ title }}</h2>
      </slot>
    </header>
    <div class="ls-card__body">
      <slot />
    </div>
  </div>
</template>

<style scoped>
.ls-card {
  position: relative;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 4px;
  padding: 22px 24px 22px 28px;
  margin: 18px 0;
  box-shadow: 0 1px 3px var(--shadow);
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease, box-shadow .35s ease;
}
.ls-card::before {
  content: '';
  position: absolute;
  left: 0; top: 20px; bottom: 20px;
  width: 3px;
  border-radius: 0 3px 3px 0;
  background: var(--side, var(--core));
  transition: background var(--motion-switch-fade, .15s) ease;
}
.ls-card--gold::before { background: var(--gold-text); }
.ls-card--none::before { display: none; }

.ls-card__head { margin-bottom: 10px; }
.ls-card__title {
  font-size: 16px;
  font-weight: 600;
  color: var(--heading);
  margin: 0;
  transition: color .35s ease;
}
.ls-card__body { font-size: 14px; line-height: 1.75; color: var(--text); }
</style>
