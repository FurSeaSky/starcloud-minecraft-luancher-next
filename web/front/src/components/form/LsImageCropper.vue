<script setup lang="ts">
import { onMounted, ref } from 'vue'

/**
 * LsImageCropper · 图片裁剪
 * 头像、封面裁切；拖拽裁剪框后导出。
 */
const props = withDefaults(defineProps<{
  src: string
  /** 裁剪框边长（px） */
  size?: number
  disabled?: boolean
}>(), { size: 160, disabled: false })

const emit = defineEmits<{
  (e: 'crop', dataUrl: string): void
}>()

const wrap = ref<HTMLElement | null>(null)
const img = ref<HTMLImageElement | null>(null)
const imgEl = new Image()
const pos = ref({ x: 0, y: 0 })

onMounted(() => {
  imgEl.src = props.src
})

function onDrag(ev: PointerEvent) {
  if (props.disabled) return
  const el = wrap.value
  if (!el) return
  const rect = el.getBoundingClientRect()
  pos.value = {
    x: Math.max(0, Math.min(ev.clientX - rect.left - props.size / 2, rect.width - props.size)),
    y: Math.max(0, Math.min(ev.clientY - rect.top - props.size / 2, rect.height - props.size)),
  }
}

function doCrop() {
  const canvas = document.createElement('canvas')
  canvas.width = props.size
  canvas.height = props.size
  const ctx = canvas.getContext('2d')
  const rendered = img.value
  if (!ctx || !rendered || !imgEl.naturalWidth) return
  const scaleX = imgEl.naturalWidth / (rendered.offsetWidth || 1)
  const scaleY = imgEl.naturalHeight / (rendered.offsetHeight || 1)
  ctx.drawImage(
    imgEl,
    pos.value.x * scaleX,
    pos.value.y * scaleY,
    props.size * scaleX,
    props.size * scaleY,
    0, 0,
    props.size,
    props.size,
  )
  emit('crop', canvas.toDataURL('image/png'))
}
</script>

<template>
  <div class="ls-crop" :class="{ 'ls-crop--disabled': disabled }">
    <div
      ref="wrap"
      class="ls-crop__stage"
      :style="{ height: `${size + 40}px` }"
      @pointerdown="onDrag"
      @pointermove="onDrag"
    >
      <img ref="img" class="ls-crop__img" :src="src" alt="裁剪源图">
      <div
        class="ls-crop__frame"
        :style="{
          width: `${size}px`,
          height: `${size}px`,
          transform: `translate(${pos.x}px, ${pos.y}px)`,
        }"
      />
    </div>
    <button class="ls-crop__btn" type="button" :disabled="disabled" @click="doCrop">裁剪</button>
  </div>
</template>

<style scoped>
.ls-crop { margin: 12px 0; }
.ls-crop--disabled { opacity: .55; pointer-events: none; }

.ls-crop__stage {
  position: relative;
  overflow: hidden;
  border: 1px solid var(--border);
  border-radius: 4px;
  background: var(--bg-deep);
  touch-action: none;
  cursor: crosshair;
}

.ls-crop__img {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  max-width: 100%;
  max-height: 100%;
  object-fit: contain;
  pointer-events: none;
}

.ls-crop__frame {
  position: absolute;
  left: 0;
  top: 0;
  border: 2px solid var(--side, var(--core));
  box-shadow: 0 0 0 9999px color-mix(in srgb, var(--bg-deep) 60%, transparent);
  transition: none;
}

.ls-crop__btn {
  margin-top: 8px;
  font-family: inherit;
  font-size: 12.5px;
  font-weight: 600;
  padding: 7px 18px;
  border-radius: 3px;
  border: 1px solid var(--side, var(--core));
  background: var(--side, var(--core));
  color: var(--on-side);
  cursor: pointer;
  transition: opacity .15s ease;
}
.ls-crop__btn:hover:not(:disabled) { opacity: .88; }
</style>