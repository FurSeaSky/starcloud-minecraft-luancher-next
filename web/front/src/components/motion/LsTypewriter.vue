<script setup lang="ts">
import { ref, watch, onMounted, onBeforeUnmount } from 'vue'

/**
 * LsTypewriter · 打字机
 */
const props = withDefaults(defineProps<{
  text?: string
  speed?: number
  loop?: boolean
}>(), { text: '', speed: 80, loop: false })

const out = ref('')
let timer: number | undefined

function run() {
  out.value = ''
  let i = 0
  const type = () => {
    if (i <= props.text.length) {
      out.value = props.text.slice(0, i)
      i++
      timer = window.setTimeout(type, props.speed)
    } else if (props.loop) {
      timer = window.setTimeout(run, 1200)
    }
  }
  type()
}

onMounted(run)
watch(() => props.text, run)
onBeforeUnmount(() => { if (timer) window.clearTimeout(timer) })
</script>

<template>
  <span class="ls-tw">{{ out }}<span class="ls-tw__cursor">|</span></span>
</template>

<style scoped>
.ls-tw__cursor { animation: ls-tw-blink 1s step-end infinite; color: var(--side, var(--core)); }
@keyframes ls-tw-blink { 50% { opacity: 0; } }
</style>