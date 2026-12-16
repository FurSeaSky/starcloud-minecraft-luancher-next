<script setup lang="ts">
import { computed, ref } from 'vue'

/**
 * LsMentionInput · @提及多值输入
 * 协作评论、IM 输入。
 */
export interface LsMentionUser {
  id: string | number
  name: string
}

const props = withDefaults(defineProps<{
  modelValue: string
  users?: LsMentionUser[]
  placeholder?: string
  disabled?: boolean
}>(), { users: () => [], placeholder: '@ 提及用户', disabled: false })

const emit = defineEmits<{
  (e: 'update:modelValue', v: string): void
  (e: 'mention', u: LsMentionUser): void
}>()

const open = ref(false)

const query = computed(() => {
  const m = props.modelValue.match(/@([^\s@]*)$/)
  return m ? m[1].toLowerCase() : null
})

const matches = computed(() => {
  if (query.value === null) return []
  return props.users
    .filter(u => u.name.toLowerCase().includes(query.value ?? ''))
    .slice(0, 6)
})

function onInput(ev: Event) {
  const v = (ev.target as HTMLTextAreaElement).value
  emit('update:modelValue', v)
  open.value = /@[^\s@]*$/.test(v)
}

function pick(u: LsMentionUser) {
  const next = props.modelValue.replace(/@([^\s@]*)$/, `@${u.name} `)
  emit('update:modelValue', next)
  emit('mention', u)
  open.value = false
}
</script>

<template>
  <div class="ls-mention">
    <textarea
      class="ls-mention__area"
      :value="modelValue"
      :placeholder="placeholder"
      :disabled="disabled"
      rows="3"
      @input="onInput"
    />
    <ul v-if="open && matches.length" class="ls-mention__panel">
      <li
        v-for="u in matches"
        :key="u.id"
        class="ls-mention__opt"
        @mousedown.prevent="pick(u)"
      >
        {{ u.name }}
      </li>
    </ul>
  </div>
</template>

<style scoped>
.ls-mention {
  position: relative;
  margin: 10px 0;
}

.ls-mention__area {
  width: 100%;
  box-sizing: border-box;
  padding: 10px 12px;
  font-size: 13.5px;
  font-family: inherit;
  line-height: 1.7;
  border-radius: 3px;
  border: 1px solid var(--border);
  background: var(--card);
  color: var(--text);
  resize: vertical;
  min-height: 68px;
  transition: border-color .2s ease, background .35s ease, color .35s ease;
}
.ls-mention__area:focus { outline: none; border-color: var(--side, var(--core)); }
.ls-mention__area::placeholder { color: var(--muted); opacity: .6; }

.ls-mention__panel {
  position: absolute;
  z-index: 20;
  top: calc(100% + 4px);
  left: 0;
  min-width: 200px;
  margin: 0;
  padding: 4px;
  list-style: none;
  border: 1px solid var(--border);
  border-radius: 3px;
  background: var(--card);
  box-shadow: 0 8px 28px var(--shadow);
}

.ls-mention__opt {
  padding: 7px 12px;
  font-size: 13px;
  color: var(--text);
  border-radius: 3px;
  cursor: pointer;
  transition: color .35s ease, background .15s ease;
}
.ls-mention__opt:hover { background: var(--side, var(--core)); color: var(--on-side); }
</style>