<script setup lang="ts">
import LsSwitch from '../base/LsSwitch.vue'

/**
 * LsSwitchGroup · 开关分组
 * 设置项批量管理。
 */
export interface LsSwitchItem {
  key: string
  label: string
  desc?: string
  disabled?: boolean
}

const props = withDefaults(defineProps<{
  modelValue: Record<string, boolean>
  items: LsSwitchItem[]
}>(), { items: () => [] })

const emit = defineEmits<{
  (e: 'update:modelValue', v: Record<string, boolean>): void
  (e: 'change', key: string, value: boolean): void
}>()

function set(key: string, value: boolean) {
  const next = { ...props.modelValue, [key]: value }
  emit('update:modelValue', next)
  emit('change', key, value)
}
</script>

<template>
  <div class="ls-sw-group">
    <div
      v-for="item in items"
      :key="item.key"
      class="ls-sw-group__row"
      :class="{ 'ls-sw-group__row--disabled': item.disabled }"
    >
      <div class="ls-sw-group__main">
        <span class="ls-sw-group__label">{{ item.label }}</span>
        <span v-if="item.desc" class="ls-sw-group__desc">{{ item.desc }}</span>
      </div>
      <LsSwitch
        :model-value="!!modelValue[item.key]"
        :disabled="item.disabled"
        @update:model-value="set(item.key, $event)"
      />
    </div>
  </div>
</template>

<style scoped>
.ls-sw-group {
  margin: 10px 0;
  background: var(--card);
  border: 1px solid var(--border);
  border-radius: 4px;
  overflow: hidden;
  transition: background var(--motion-switch-fade, .15s) ease, border-color .35s ease;
}

.ls-sw-group__row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 12px;
  padding: 12px 16px;
}
.ls-sw-group__row + .ls-sw-group__row { border-top: 1px solid var(--border); }
.ls-sw-group__row--disabled { opacity: .55; }

.ls-sw-group__main { flex: 1; min-width: 0; display: flex; flex-direction: column; gap: 2px; }
.ls-sw-group__label {
  font-size: 13.5px;
  font-weight: 600;
  color: var(--text);
  transition: color .35s ease;
}
.ls-sw-group__desc {
  font-size: 12px;
  line-height: 1.6;
  color: var(--muted);
  transition: color .35s ease;
}
</style>