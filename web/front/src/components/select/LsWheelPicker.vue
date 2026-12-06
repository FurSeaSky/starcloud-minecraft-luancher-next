<script setup lang="ts">
import { onMounted, ref } from 'vue'

/**
 * LsWheelPicker · 滚轮式选项
 * 移动端选数值/时间。
 */
const ITEM_H = 34

const props = withDefaults(defineProps<{
  columns: string[][]
  modelValue: (string | number)[]
  disabled?: boolean
}>(), { columns: () => [], disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[]): void
  (e: 'change', v: (string | number)[]): void
}>()

const cols = ref<HTMLDivElement[]>([])
const selected = ref<number[]>(props.columns.map((col, i) => {
  const idx = col.indexOf(String(props.modelValue[i]))
  return idx >= 0 ? idx : 0
}))

function onScroll(ci: number) {
  const el = cols.value[ci]
  if (!el) return
  const idx = Math.round(el.scrollTop / ITEM_H)
  if (idx >= 0 && idx < props.columns[ci].length) {
    selected.value[ci] = idx
    emit('update:modelValue', props.columns.map((c, i) => c[selected.value[i]] ?? ''))
    emit('change', props.columns.map((c, i) => c[selected.value[i]] ?? ''))
  }
}
function setCol(el: HTMLDivElement | null, ci: number) {
  if (el) cols.value[ci] = el
}
onMounted(() => {
  cols.value.forEach((el, ci) => {
    if (el) el.scrollTop = selected.value[ci] * ITEM_H
  })
})
</script>

<template>
  <div class="ls-wheel" :class="{ 'ls-wheel--disabled': disabled }">
    <div
      v-for="(col, ci) in columns"
      :key="ci"
      class="ls-wheel__col"
      :style="{ height: `${ITEM_H * 5}px` }"
    >
      <div
        :ref="(el) => setCol(el as HTMLDivElement | null, ci)"
        class="ls-wheel__scroll"
        @scroll="onScroll(ci)"
      >
        <div
          v-for="(item, ii) in col"
          :key="ii"
          class="ls-wheel__item"
          :class="{ 'ls-wheel__item--on': selected[ci] === ii }"
        >{{ item }}</div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.ls-wheel {
  display: flex; gap: 10px; margin: 12px 0; padding: 10px;
  border: 1px solid var(--border); border-radius: 4px; background: var(--card);
}
.ls-wheel--disabled { opacity: .5; pointer-events: none; }
.ls-wheel__col {
  flex: 1; min-width: 0; position: relative; overflow: hidden;
  border-radius: 3px; background: var(--bg-deep);
}
.ls-wheel__col::before, .ls-wheel__col::after {
  content: ''; position: absolute; left: 0; right: 0; height: 20%; z-index: 1; pointer-events: none;
}
.ls-wheel__col::before { top: 0; background: linear-gradient(var(--card), transparent); }
.ls-wheel__col::after { bottom: 0; background: linear-gradient(transparent, var(--card)); }
.ls-wheel__scroll {
  height: 100%; overflow-y: scroll; scroll-snap-type: y mandatory; padding: 68px 0;
  scrollbar-width: none;
}
.ls-wheel__scroll::-webkit-scrollbar { display: none; }
.ls-wheel__item {
  height: 34px; display: flex; align-items: center; justify-content: center;
  font-size: 14px; color: var(--muted); scroll-snap-align: center;
  transition: color .15s ease, font-weight .15s ease;
}
.ls-wheel__item--on { color: var(--heading); font-weight: 700; }
</style>