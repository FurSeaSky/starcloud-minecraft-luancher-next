<script setup lang="ts">
/**
 * LsFormList · 动态增删表单项组
 * 多联系人、多规格录入。
 */
export interface LsFormRow {
  id: number
  [key: string]: unknown
}

const props = withDefaults(defineProps<{
  modelValue: LsFormRow[]
  min?: number
  max?: number
  addLabel?: string
}>(), { min: 0, max: Infinity, addLabel: '添加一项' })

const emit = defineEmits<{
  (e: 'update:modelValue', v: LsFormRow[]): void
  (e: 'change', v: LsFormRow[]): void
}>()

let seq = 0

function add() {
  if (props.modelValue.length >= props.max) return
  seq += 1
  const next = [...props.modelValue, { id: Date.now() + seq }]
  emit('update:modelValue', next)
  emit('change', next)
}
function remove(index: number) {
  if (props.modelValue.length <= props.min) return
  const next = props.modelValue.filter((_, i) => i !== index)
  emit('update:modelValue', next)
  emit('change', next)
}
function update(index: number, patch: Partial<LsFormRow>) {
  const next = props.modelValue.map((row, i) => i === index ? { ...row, ...patch } : row)
  emit('update:modelValue', next)
  emit('change', next)
}
</script>

<template>
  <div class="ls-fl">
    <div v-for="(row, i) in modelValue" :key="row.id" class="ls-fl__row">
      <div class="ls-fl__body">
        <slot :row="row" :index="i" :update="update" :remove="remove" />
      </div>
      <button
        v-if="modelValue.length > min"
        class="ls-fl__remove"
        type="button"
        @click="remove(i)"
      >✕</button>
    </div>
    <button
      v-if="modelValue.length < max"
      class="ls-fl__add"
      type="button"
      @click="add"
    >＋ {{ addLabel }}</button>
  </div>
</template>

<style scoped>
.ls-fl { margin: 10px 0; }

.ls-fl__row {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  padding: 12px;
  border: 1px solid var(--border);
  border-radius: 4px;
  background: var(--card);
  margin-bottom: 8px;
  transition: background .35s ease, border-color .35s ease;
}

.ls-fl__body { flex: 1; min-width: 0; }

.ls-fl__remove {
  flex: none;
  width: 26px;
  height: 26px;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  color: var(--muted);
  font-size: 12px;
  cursor: pointer;
  transition: all .15s ease;
}
.ls-fl__remove:hover { border-color: var(--error); color: var(--error); }

.ls-fl__add {
  font-family: inherit;
  font-size: 12.5px;
  font-weight: 600;
  padding: 8px 16px;
  border: 1px dashed var(--border);
  border-radius: 4px;
  background: transparent;
  color: var(--side-text, var(--text));
  cursor: pointer;
  transition: all .15s ease;
}
.ls-fl__add:hover { border-color: var(--side, var(--core)); }
</style>