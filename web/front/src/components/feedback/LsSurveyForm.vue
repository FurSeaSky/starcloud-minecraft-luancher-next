<script setup lang="ts">
import { ref, computed } from 'vue'

/**
 * LsSurveyForm · 调查问卷
 * 单选问卷。
 */
export interface LsSurveyQuestion { id: string | number; title: string; options: string[] }

const props = withDefaults(defineProps<{
  questions?: LsSurveyQuestion[]
  submitLabel?: string
}>(), { questions: () => [], submitLabel: '提交问卷' })

const emit = defineEmits<{ (e: 'submit', answers: Record<string | number, string>): void }>()
const answers = ref<Record<string | number, string>>({})

const done = computed(() => props.questions.every(q => answers.value[q.id]))
function submit() {
  if (done.value) emit('submit', { ...answers.value })
}
</script>

<template>
  <div class="ls-sf">
    <div v-for="q in questions" :key="q.id" class="ls-sf__q">
      <h4 class="ls-sf__qt">{{ q.title }}</h4>
      <div class="ls-sf__opts">
        <label v-for="opt in q.options" :key="opt" class="ls-sf__opt">
          <input v-model="answers[q.id]" type="radio" :name="String(q.id)" :value="opt">
          <span>{{ opt }}</span>
        </label>
      </div>
    </div>
    <button class="ls-sf__submit" type="button" :disabled="!done" @click="submit">{{ submitLabel }}</button>
  </div>
</template>

<style scoped>
.ls-sf { display: flex; flex-direction: column; gap: 18px; }
.ls-sf__qt { margin: 0 0 8px; font-size: 14px; color: var(--heading); }
.ls-sf__opts { display: flex; flex-direction: column; gap: 6px; }
.ls-sf__opt { display: flex; align-items: center; gap: 8px; font-size: 13px; color: var(--text); cursor: pointer; }
.ls-sf__opt input { accent-color: var(--side, var(--core)); }
.ls-sf__submit { align-self: flex-start; padding: 9px 20px; font-family: inherit; font-size: 13.5px; font-weight: 600; border-radius: 3px; cursor: pointer; background: var(--side, var(--core)); color: var(--on-side); border: none; }
.ls-sf__submit:disabled { opacity: .45; cursor: not-allowed; }
</style>