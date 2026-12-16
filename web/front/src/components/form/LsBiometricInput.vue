<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsBiometricInput · 指纹/人脸验证入口
 * 支付、安全校验；优先 WebAuthn，否则降级提示。
 */
const props = withDefaults(defineProps<{
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'success'): void
  (e: 'fail', msg: string): void
}>()

const state = ref<'idle' | 'busy' | 'done'>('idle')

function supported(): boolean {
  return typeof window !== 'undefined'
    && typeof PublicKeyCredential !== 'undefined'
}

async function verify() {
  if (props.disabled || state.value === 'busy') return
  if (!supported()) {
    emit('fail', '当前环境不支持生物识别')
    return
  }
  state.value = 'busy'
  try {
    await window.navigator.credentials.get({
      publicKey: {
        challenge: new Uint8Array(32),
        allowCredentials: [],
        timeout: 30000,
        userVerification: 'required',
      },
    })
    state.value = 'done'
    emit('success')
  } catch {
    state.value = 'idle'
    emit('fail', '验证未完成或已取消')
  }
}
</script>

<template>
  <button
    class="ls-bio"
    :class="[`ls-bio--${state}`, { 'ls-bio--disabled': disabled }]"
    type="button"
    :disabled="disabled"
    @click="verify"
  >
    <i class="ls-bio__glyph">{{ state === 'done' ? '✓' : '☝' }}</i>
    <span class="ls-bio__text">
      {{ state === 'busy' ? '验证中…' : state === 'done' ? '验证通过' : '生物识别验证' }}
    </span>
  </button>
</template>

<style scoped>
.ls-bio {
  display: inline-flex;
  align-items: center;
  gap: 10px;
  padding: 10px 20px;
  border-radius: 4px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  font-family: inherit;
  font-size: 13px;
  font-weight: 600;
  cursor: pointer;
  transition: all .18s var(--motion-ease, cubic-bezier(.4, 0, .2, 1));
}
.ls-bio:hover:not(:disabled) { border-color: var(--side, var(--core)); }
.ls-bio--disabled { opacity: .5; cursor: not-allowed; }
.ls-bio--done { border-color: var(--success); color: var(--success); }

.ls-bio__glyph {
  font-style: normal;
  font-size: 18px;
  line-height: 1;
}
.ls-bio__text { transition: color .35s ease; }
</style>