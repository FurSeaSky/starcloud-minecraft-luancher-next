<script setup lang="ts">
import { computed } from 'vue'
import LsDatePicker from './LsDatePicker.vue'
import LsTimePicker from './LsTimePicker.vue'

/**
 * LsDateTimePicker · 日期+时间组合
 * 定时任务、活动开始时间。值格式 YYYY-MM-DD HH:mm。
 */
const props = withDefaults(defineProps<{
  modelValue: string
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'change', v: string): void
}>()

const date = computed(() => props.modelValue.split(' ')[0] ?? '')
const time = computed(() => props.modelValue.split(' ')[1] ?? '')

function setDate(d: string) {
  const next = `${d} ${time.value || '09:00'}`
  emit('update:modelValue', next)
  emit('change', next)
}
function setTime(t: string) {
  const next = `${date.value || '2026-01-01'} ${t}`
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <div class="ls-dtp">
    <LsDatePicker :model-value="date" :disabled="disabled" placeholder="日期" @update:model-value="setDate" />
    <LsTimePicker :model-value="time" :disabled="disabled" placeholder="时间" @update:model-value="setTime" />
  </div>
</template>

<style scoped>
.ls-dtp { display: flex; align-items: center; gap: 10px; margin: 10px 0; flex-wrap: wrap; }
</style>