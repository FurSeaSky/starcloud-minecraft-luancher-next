<script setup lang="ts">
/**
 * LsPricingCard · 价格套餐卡
 * 定价页。
 */
export interface LsPricingFeature { label: string; included: boolean }

withDefaults(defineProps<{
  name?: string
  price?: string
  unit?: string
  description?: string
  features?: LsPricingFeature[]
  highlighted?: boolean
  actionText?: string
}>(), {
  name: '', price: '', unit: '/月', description: '', features: () => [],
  highlighted: false, actionText: '选择套餐',
})

const emit = defineEmits<{ (e: 'select'): void }>()
</script>

<template>
  <div class="ls-pc" :class="{ 'ls-pc--hl': highlighted }">
    <h3 v-if="name" class="ls-pc__name">{{ name }}</h3>
    <div v-if="price" class="ls-pc__price">
      <span class="ls-pc__amount">{{ price }}</span>
      <span class="ls-pc__unit">{{ unit }}</span>
    </div>
    <p v-if="description" class="ls-pc__desc">{{ description }}</p>
    <ul v-if="features.length" class="ls-pc__list">
      <li v-for="(f, i) in features" :key="i" class="ls-pc__feat" :class="{ 'ls-pc__feat--off': !f.included }">
        <span class="ls-pc__mark">{{ f.included ? '✓' : '✗' }}</span>{{ f.label }}
      </li>
    </ul>
    <button class="ls-pc__btn" :class="{ 'ls-pc__btn--hl': highlighted }" type="button" @click="emit('select')">
      {{ actionText }}
    </button>
  </div>
</template>

<style scoped>
.ls-pc {
  display: flex; flex-direction: column; padding: 24px 20px;
  background: var(--card); border: 1px solid var(--border); border-radius: 4px;
}
.ls-pc--hl { border-color: var(--side, var(--core)); box-shadow: 0 8px 28px var(--shadow); }
.ls-pc__name { margin: 0 0 10px; font-size: 14px; font-weight: 700; color: var(--heading); }
.ls-pc__price { display: flex; align-items: baseline; gap: 4px; margin-bottom: 8px; }
.ls-pc__amount { font-size: 30px; font-weight: 800; color: var(--heading); font-variant-numeric: tabular-nums; }
.ls-pc__unit { font-size: 13px; color: var(--muted); }
.ls-pc__desc { margin: 0 0 16px; font-size: 12.5px; color: var(--muted); }
.ls-pc__list { list-style: none; margin: 0 0 20px; padding: 0; display: flex; flex-direction: column; gap: 8px; }
.ls-pc__feat { display: flex; align-items: center; gap: 8px; font-size: 13px; color: var(--text); }
.ls-pc__feat--off { color: var(--muted); opacity: .6; }
.ls-pc__mark { width: 16px; text-align: center; color: var(--side-text, var(--text)); }
.ls-pc__feat--off .ls-pc__mark { color: var(--muted); }
.ls-pc__btn {
  margin-top: auto; padding: 10px 16px; font-family: inherit; font-size: 13.5px; font-weight: 600;
  border-radius: 3px; cursor: pointer; background: transparent; color: var(--side-text, var(--text));
  border: 1px solid var(--side, var(--core)); transition: opacity .2s ease;
}
.ls-pc__btn:hover { opacity: .85; }
.ls-pc__btn--hl { background: var(--side, var(--core)); color: var(--on-side); }
</style>