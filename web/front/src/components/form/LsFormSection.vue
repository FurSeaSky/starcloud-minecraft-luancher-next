<script setup lang="ts">
import { ref } from 'vue'

/**
 * LsFormSection · 表单分组标题 + 折叠
 * 长表单分段。
 */
const props = withDefaults(defineProps<{
  title: string
  /** 默认是否展开 */
  open?: boolean
}>(), { open: true })

const isOpen = ref(props.open)
</script>

<template>
  <section class="ls-fs">
    <button class="ls-fs__head" type="button" @click="isOpen = !isOpen">
      <span class="ls-fs__title">{{ title }}</span>
      <i class="ls-fs__arrow" :class="{ 'ls-fs__arrow--open': isOpen }" />
    </button>
    <Transition name="ls-fs-collapse">
      <div v-if="isOpen" class="ls-fs__body"><slot /></div>
    </Transition>
  </section>
</template>

<style scoped>
.ls-fs {
  border: 1px solid var(--border);
  border-radius: 4px;
  margin: 10px 0;
  overflow: hidden;
  background: var(--card);
  transition: background .35s ease, border-color .35s ease;
}

.ls-fs__head {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 10px;
  padding: 12px 16px;
  border: none;
  background: transparent;
  font-family: inherit;
  cursor: pointer;
  text-align: left;
}
.ls-fs__head:hover { background: var(--bg-deep); }

.ls-fs__title {
  font-size: 13px;
  font-weight: 700;
  color: var(--heading);
  letter-spacing: .02em;
  transition: color .35s ease;
}

.ls-fs__arrow {
  width: 8px;
  height: 8px;
  border-right: 1.5px solid var(--muted);
  border-bottom: 1.5px solid var(--muted);
  transform: rotate(45deg);
  transition: transform .2s ease;
}
.ls-fs__arrow--open { transform: rotate(225deg); }

.ls-fs__body { padding: 4px 16px 16px; }

.ls-fs-collapse-enter-active,
.ls-fs-collapse-leave-active {
  transition: opacity .2s ease;
}
.ls-fs-collapse-enter-from,
.ls-fs-collapse-leave-to { opacity: 0; }
</style>