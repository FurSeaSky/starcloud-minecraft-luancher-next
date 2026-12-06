<script setup lang="ts">
/**
 * LsProductCard · 商品卡
 * 电商列表。
 */
withDefaults(defineProps<{
  src?: string
  name?: string
  price?: string
  originalPrice?: string
  badge?: string
}>(), { src: '', name: '', price: '', originalPrice: '', badge: '' })

const emit = defineEmits<{ (e: 'click', ev: MouseEvent): void }>()
</script>

<template>
  <article class="ls-pdc" @click="emit('click', $event)">
    <div class="ls-pdc__media">
      <img v-if="src" class="ls-pdc__img" :src="src" :alt="name">
      <span v-if="badge" class="ls-pdc__badge">{{ badge }}</span>
    </div>
    <div class="ls-pdc__body">
      <h3 v-if="name" class="ls-pdc__name">{{ name }}</h3>
      <div class="ls-pdc__price">
        <span v-if="price" class="ls-pdc__cur">{{ price }}</span>
        <span v-if="originalPrice" class="ls-pdc__orig">{{ originalPrice }}</span>
      </div>
    </div>
  </article>
</template>

<style scoped>
.ls-pdc { background: var(--card); border: 1px solid var(--border); border-radius: 4px; overflow: hidden; cursor: pointer; transition: box-shadow .2s ease; }
.ls-pdc:hover { box-shadow: 0 8px 28px var(--shadow); }
.ls-pdc__media { position: relative; width: 100%; aspect-ratio: 1; background: var(--bg-deep); }
.ls-pdc__img { width: 100%; height: 100%; object-fit: cover; display: block; }
.ls-pdc__badge { position: absolute; top: 8px; left: 8px; padding: 2px 8px; font-size: 11px; font-weight: 700; color: #fff; background: #ef4444; border-radius: 3px; }
.ls-pdc__body { padding: 10px 12px; }
.ls-pdc__name { margin: 0 0 6px; font-size: 13.5px; font-weight: 600; color: var(--heading); overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.ls-pdc__price { display: flex; align-items: baseline; gap: 8px; }
.ls-pdc__cur { font-size: 15px; font-weight: 800; color: var(--side-text, var(--text)); font-variant-numeric: tabular-nums; }
.ls-pdc__orig { font-size: 12px; color: var(--muted); text-decoration: line-through; }
</style>