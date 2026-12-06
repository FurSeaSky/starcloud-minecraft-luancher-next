<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsPasswordInput · 密码输入
 * 带显隐切换；登录、改密。
 */
withDefaults(defineProps<{
  modelValue: string
  label?: string
  placeholder?: string
  disabled?: boolean
}>(), { label: '', placeholder: '••••••••', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'enter', v: string): void
}>()

const visible = ref(false)

function onInput(ev: Event) {
  emit('update:modelValue', (ev.target as HTMLInputElement).value)
}
function onKeydown(ev: KeyboardEvent) {
  if (ev.key === 'Enter') emit('enter', (ev.target as HTMLInputElement).value)
}
</script>

<template>
  <div class="ls-pwd">
    <label v-if="label" class="ls-pwd__label">{{ label }}</label>
    <div class="ls-pwd__box">
      <input
        class="ls-pwd__input"
        :type="visible ? 'text' : 'password'"
        :value="modelValue"
        :placeholder="placeholder"
        :disabled="disabled"
        @input="onInput"
        @keydown="onKeydown"
      >
      <button
        class="ls-pwd__toggle"
        type="button"
        tabindex="-1"
        :aria-label="visible ? '隐藏' : '显示'"
        @click="visible = !visible"
      >
        <i class="ls-pwd__eye" :class="{ 'ls-pwd__eye--off': !visible }" />
      </button>
    </div>
  </div>
</template>

<style scoped>
.ls-pwd { margin: 12px 0; }

.ls-pwd__label {
  display: block;
  font-size: 12px;
  font-weight: 600;
  color: var(--muted);
  margin-bottom: 5px;
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-pwd__box {
  position: relative;
  display: flex;
  align-items: center;
}

.ls-pwd__input {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 38px 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-pwd__input::placeholder { color: var(--muted); opacity: .6; }
.ls-pwd__input:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-pwd__input:disabled { opacity: .5; cursor: not-allowed; }

.ls-pwd__toggle {
  position: absolute;
  right: 6px;
  top: 50%;
  transform: translateY(-50%);
  width: 26px;
  height: 26px;
  border: none;
  border-radius: 3px;
  background: transparent;
  color: var(--muted);
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: color .2s ease, background .2s ease;
}
.ls-pwd__toggle:hover { background: var(--bg-deep); color: var(--text); }

.ls-pwd__eye {
  width: 14px;
  height: 9px;
  border: 1.5px solid currentColor;
  border-radius: 50% / 55%;
  position: relative;
  display: block;
}
.ls-pwd__eye::after {
  content: '';
  position: absolute;
  left: 50%;
  top: 50%;
  width: 5px;
  height: 5px;
  border-radius: 50%;
  background: currentColor;
  transform: translate(-50%, -50%);
}
.ls-pwd__eye--off::after { background: transparent; }
.ls-pwd__eye--off::before {
  content: '';
  position: absolute;
  left: -2px;
  right: -2px;
  top: 50%;
  height: 1.5px;
  background: currentColor;
  transform: rotate(-45deg);
}
.ls-pwd__eye--off { opacity: .55; }
</style>