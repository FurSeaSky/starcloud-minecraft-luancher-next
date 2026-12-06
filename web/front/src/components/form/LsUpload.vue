<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsUpload · 选文件/拖拽上传
 * 头像、附件、图片上传。
 */
export interface LsUploadedFile {
  name: string
  size: number
  type: string
  url?: string
}

const props = withDefaults(defineProps<{
  accept?: string
  multiple?: boolean
  disabled?: boolean
  /** 图片类预览 */
  preview?: boolean
}>(), { accept: '', multiple: false, disabled: false, preview: false })

const emit = defineEmits<{
  (e: 'change', files: LsUploadedFile[]): void
}>()

const inputRef = ref<HTMLInputElement | null>(null)
const dragging = ref(false)
const files = ref<LsUploadedFile[]>([])

function open() {
  if (!props.disabled) inputRef.value?.click()
}

function handleFiles(list: FileList | null) {
  if (!list) return
  const next: LsUploadedFile[] = Array.from(list).map(f => {
    const item: LsUploadedFile = { name: f.name, size: f.size, type: f.type }
    if (props.preview && f.type.startsWith('image/')) item.url = URL.createObjectURL(f)
    return item
  })
  files.value = props.multiple ? [...files.value, ...next] : next
  emit('change', files.value)
}

function onDrop(ev: DragEvent) {
  dragging.value = false
  if (props.disabled) return
  handleFiles(ev.dataTransfer?.files ?? null)
}
</script>

<template>
  <div
    class="ls-upload"
    :class="{ 'ls-upload--drag': dragging, 'ls-upload--disabled': disabled }"
    @click="open"
    @dragover.prevent="dragging = true"
    @dragleave.prevent="dragging = false"
    @drop.prevent="onDrop"
  >
    <input
      ref="inputRef"
      class="ls-upload__native"
      type="file"
      :accept="accept"
      :multiple="multiple"
      :disabled="disabled"
      @change="handleFiles(($event.target as HTMLInputElement).files)"
    >
    <div v-if="preview && files.length" class="ls-upload__previews">
      <img
        v-for="(f, i) in files"
        :key="i"
        class="ls-upload__preview"
        :src="f.url"
        :alt="f.name"
      >
    </div>
    <div class="ls-upload__hint">
      <span class="ls-upload__icon">⇧</span>
      <span class="ls-upload__text">点击选择或拖拽文件到此处</span>
      <span v-if="!preview && files.length" class="ls-upload__count">{{ files.length }} 个文件</span>
    </div>
  </div>
</template>

<style scoped>
.ls-upload {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 10px;
  padding: 26px;
  border: 1.5px dashed var(--border);
  border-radius: 4px;
  background: var(--bg-deep);
  cursor: pointer;
  margin: 12px 0;
  transition: border-color .2s ease, background .35s ease;
}
.ls-upload:hover { border-color: var(--side, var(--core)); }
.ls-upload--drag { border-color: var(--side, var(--core)); background: color-mix(in srgb, var(--side, var(--core)) 6%, var(--bg-deep)); }
.ls-upload--disabled { opacity: .55; pointer-events: none; }

.ls-upload__native {
  width: 0;
  height: 0;
  opacity: 0;
  position: absolute;
}

.ls-upload__previews {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  justify-content: center;
}
.ls-upload__preview {
  width: 64px;
  height: 64px;
  object-fit: cover;
  border-radius: 4px;
  border: 1px solid var(--border);
}

.ls-upload__hint {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 6px;
}
.ls-upload__icon {
  font-size: 22px;
  color: var(--muted);
  transform: rotate(-90deg);
  display: inline-block;
}
.ls-upload__text {
  font-size: 12.5px;
  color: var(--muted);
  transition: color .35s ease;
}
.ls-upload__count {
  font-size: 11.5px;
  font-weight: 700;
  color: var(--side-text, var(--text));
}
</style>