<script setup lang="ts">
import { lsMessages, LsMessage } from './message'

/**
 * LsMessageHost · 浮层消息宿主
 * 由 message.ts 挂载到 body，直接消费共享队列 lsMessages；不直接使用。
 */
const ICONS: Record<string, string> = {
  success: '✓',
  warning: '!',
  error: '✕',
  info: 'i',
}
</script>

<template>
  <TransitionGroup name="ls-msg" tag="div" class="ls-msg-stack">
    <div
      v-for="m in lsMessages"
      :key="m.id"
      class="ls-msg"
      :class="`ls-msg--${m.type}`"
      role="status"
      @click="LsMessage.remove(m.id)"
    >
      <i class="ls-msg__icon">{{ ICONS[m.type] }}</i>
      <div class="ls-msg__body">
        <p v-if="m.title" class="ls-msg__title">{{ m.title }}</p>
        <p class="ls-msg__content" :class="{ 'ls-msg__content--solo': !m.title }">{{ m.content }}</p>
      </div>
    </div>
  </TransitionGroup>
</template>

<style scoped>
.ls-msg-stack {
  position: fixed;
  top: 28px;
  left: 50%;
  transform: translateX(-50%);
  z-index: 3000;
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 10px;
  pointer-events: none;
}

.ls-msg {
  pointer-events: auto;
  display: flex;
  align-items: flex-start;
  gap: 10px;
  min-width: 220px;
  max-width: 420px;
  padding: 12px 18px;
  border-radius: 999px;
  background: var(--card);
  border: 1px solid var(--border);
  box-shadow: 0 6px 24px var(--shadow);
  cursor: pointer;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}

.ls-msg__icon {
  flex-shrink: 0;
  width: 17px; height: 17px;
  margin-top: 1px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 10px;
  font-weight: 700;
  font-style: normal;
  color: var(--card);
  transition: color .35s ease;
}
:global(html.dark) .ls-msg__icon { color: #232730; }

.ls-msg--success .ls-msg__icon { background: var(--success); }
.ls-msg--warning .ls-msg__icon { background: var(--warning); }
.ls-msg--error   .ls-msg__icon { background: var(--error); }
.ls-msg--info    .ls-msg__icon { background: var(--info); }

.ls-msg__body { flex: 1; min-width: 0; }
.ls-msg__title {
  margin: 0;
  font-size: 13px;
  font-weight: 700;
  color: var(--heading);
  transition: color .35s ease;
}
.ls-msg__content {
  margin: 0;
  font-size: 12.5px;
  line-height: 1.6;
  color: var(--text);
  transition: color .35s ease;
}
.ls-msg__content--solo { font-weight: 600; }

/* 过渡：自上而下浮入 */
.ls-msg-enter-active,
.ls-msg-leave-active { transition: opacity .25s ease, transform .25s var(--motion-ease, cubic-bezier(.4, 0, .2, 1)); }
.ls-msg-enter-from { opacity: 0; transform: translateY(-14px) scale(.96); }
.ls-msg-leave-to { opacity: 0; transform: translateY(-8px) scale(.98); }
.ls-msg-leave-active { position: absolute; }
</style>
