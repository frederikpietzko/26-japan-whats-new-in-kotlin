<!--
  A grid of short statement cards: the replacement for a bullet list when a
  slide has to show several parallel things (reviewer focuses, tool families).
  Each card is an icon, a short title and at most one line of text.

  cards:   [{ title, body?, icon?, tag?, variant? }]
           variant: accent | green | danger | plain | ghost
  columns: number of columns (default 3)
-->
<script setup lang="ts">
interface Card {
  title: string
  body?: string
  icon?: string
  tag?: string
  variant?: string
}

withDefaults(defineProps<{ cards: Card[], columns?: number, scale?: number }>(), { columns: 3, scale: 1.3 })
</script>

<template>
  <div class="dg card-grid" :style="{ gridTemplateColumns: `repeat(${columns}, minmax(0, 1fr))`, zoom: scale }">
    <section v-for="card in cards" :key="card.title" class="dg-box" :class="card.variant">
      <header class="dg-head">
        <DgIcon v-if="card.icon" :name="card.icon" />
        <span>{{ card.title }}</span>
        <span v-if="card.tag" class="dg-chip card-tag">{{ card.tag }}</span>
      </header>
      <div v-if="card.body" class="dg-sub">{{ card.body }}</div>
    </section>
  </div>
</template>

<style scoped>
.card-grid {
  display: grid;
  gap: 1.1rem;
  margin-top: 1.8rem;
}

.card-grid .dg-box {
  min-height: 7.5rem;
  padding: 1.1rem 1.2rem;
  gap: 0.6rem;
}

.card-grid .dg-head { font-size: 1.35rem; }
.card-grid .dg-sub { font-size: 1.05rem; }

.card-tag {
  margin-left: auto;
  padding: 0.25rem 0.55rem;
  font-size: 0.75rem;
}
</style>
