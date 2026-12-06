<script setup lang="ts">
import LsCascader from './LsCascader.vue'
import type { LsCascaderOption } from './LsCascader.vue'

/**
 * LsRegionPicker · 省市区三级选择
 * 地址录入。
 */
const REGIONS: LsCascaderOption[] = [
  {
    value: 'guangdong', label: '广东省',
    children: [
      { value: 'shenzhen', label: '深圳市', children: [
        { value: 'nanshan', label: '南山区' },
        { value: 'futian', label: '福田区' },
        { value: 'baoan', label: '宝安区' },
      ] },
      { value: 'guangzhou', label: '广州市', children: [
        { value: 'tianhe', label: '天河区' },
        { value: 'yuexiu', label: '越秀区' },
      ] },
    ],
  },
  {
    value: 'zhejiang', label: '浙江省',
    children: [
      { value: 'hangzhou', label: '杭州市', children: [
        { value: 'xihu', label: '西湖区' },
        { value: 'binjiang', label: '滨江区' },
      ] },
      { value: 'ningbo', label: '宁波市', children: [
        { value: 'haishu', label: '海曙区' },
      ] },
    ],
  },
]

withDefaults(defineProps<{
  modelValue: (string | number)[]
  disabled?: boolean
}>(), { disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: (string | number)[]): void
  (e: 'change', v: (string | number)[]): void
}>()
</script>

<template>
  <LsCascader
    :model-value="modelValue"
    :options="REGIONS"
    :disabled="disabled"
    placeholder="请选择省市区"
    @update:model-value="emit('update:modelValue', $event)"
    @change="emit('change', $event)"
  />
</template>