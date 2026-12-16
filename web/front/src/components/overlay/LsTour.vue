<script setup lang="ts">
import { ref, computed } from 'vue'

/**
 * LsTour · 分步引导
 * 新手引导。
 */
export interface LsTourStep { title: string; desc: string; target?: string }

const props = withDefaults(defineProps<{
  steps?: LsTourStep[]
  open?: boolean
}>(), { steps: () => [], open: false })

const emit = defineEmits<{
  (e: 'update:open', v: boolean): void
  (e: 'finish'): void
  (e: 'close'): void
}>()

const index = ref(0)
const step = computed(() => props.steps[index.value])
const isLast = computed(() => index.value >= props.steps.length - 1)

function next() {
  if (isLast.value) { emit('finish'); emit('update:open', false); index.value = 0 }
  else index.value++
}
function prev() { if (index.value > 0) index.value-- }
function close() { emit('close'); emit('update:open', false); index.value = 0 }
</script>

<template>
  <Teleport to="body">
    <Transition name="ls-tour">
      <div v-if="open" class="ls-tour-mask" @click.self="close">
        <div class="ls-tour">
          <h4 class="ls-tour__title">{{ step?.title }}</h4>
          <p class="ls-tour__desc">{{ step?.desc }}</p>
          <div class="ls-tour__foot">
            <span class="ls-tour__count">{{ index + 1 }} / {{ steps.length }}</span>
            <div class="ls-tour__actions">
              <button v-if="index > 0" class="ls-tour__btn" type="button" @click="prev">上一步</button>
              <button class="ls-tour__btn ls-tour__btn--primary" type="button" @click="next">{{ isLast ? '完成' : '下一步' }}</button>
            </div>
          </div>
          <button class="ls-tour__close" type="button" aria-label="跳过" @click="close">×</button>
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.ls-tour-mask { position: fixed; inset: 0; z-index: 2200; background: rgba(20, 20, 26, .55); display: flex; align-items: center; justify-content: center; }
.ls-tour { position: relative; width: 380px; max-width: 90vw; padding: 22px; background: var(--card); border: 1px solid var(--border); border-radius: 6px; box-shadow: 0 20px 56px var(--shadow); }
.ls-tour__title { margin: 0 0 8px; font-size: 16px; color: var(--heading); }
.ls-tour__desc { margin: 0 0 18px; font-size: 13.5px; color: var(--text); }
.ls-tour__foot { display: flex; align-items: center; justify-content: space-between; }
.ls-tour__count { font-size: 12px; color: var(--muted); }
.ls-tour__actions { display: flex; gap: 8px; }
.ls-tour__btn { padding: 7px 16px; font-family: inherit; font-size: 13px; font-weight: 600; border-radius: 3px; cursor: pointer; background: transparent; color: var(--muted); border: 1px solid var(--border); }
.ls-tour__btn--primary { background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-tour__close { position: absolute; top: 10px; right: 12px; border: none; background: transparent; color: var(--muted); cursor: pointer; font-size: 16px; padding: 0; }
.ls-tour-enter-active, .ls-tour-leave-active { transition: opacity .2s ease; }
.ls-tour-enter-from, .ls-tour-leave-to { opacity: 0; }
</style>