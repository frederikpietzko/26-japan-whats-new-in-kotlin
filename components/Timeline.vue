<!--
  A horizontal timeline: one gradient rail, a dot per milestone, the "when"
  above the rail and a title (plus at most one line of text) below it. Used
  where the order in time is the point (Kotlin's history, the release train,
  the JDK versions) and a list would hide it.

  items: [{ when, title, sub?, accent? }]   accent: the milestone to look at
  scale: CSS zoom of the whole timeline (it is rem-based), default 1.25
  offset: space above the timeline in rem, so a lone timeline can sit mid-slide
-->
<script setup lang="ts">
interface Item {
  when: string
  title: string
  sub?: string
  accent?: boolean
}

withDefaults(defineProps<{ items: Item[], scale?: number, offset?: number }>(), { scale: 1.25, offset: 3.2 })
</script>

<template>
  <div class="dg timeline" :style="{ gridTemplateColumns: `repeat(${items.length}, minmax(0, 1fr))`, zoom: scale, marginTop: `${offset}rem` }">
    <div v-for="item in items" :key="item.when + item.title" class="tl-item" :class="{ accent: item.accent }">
      <div class="tl-when dg-gradient-text">{{ item.when }}</div>
      <div class="tl-rail"><span class="tl-dot" /></div>
      <div class="tl-title">{{ item.title }}</div>
      <div v-if="item.sub" class="dg-sub">{{ item.sub }}</div>
    </div>
  </div>
</template>

<style scoped>
.timeline {
  display: grid;
  align-items: start;
}

.tl-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 0.55rem;
  padding: 0 0.6rem;
  text-align: center;
}

.tl-when {
  font-size: 1.7rem;
  font-weight: 800;
  line-height: 1.1;
}

/* Each item draws its share of the rail, so the line runs from the first dot
   to the last without a separately positioned element. */
/* Fixed height, as tall as the accent dot: the line sits at 50% of the rail,
   so a taller rail under the bigger accent dot would push its share down. */
.tl-rail {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  width: calc(100% + 1.2rem);
  height: 1.5rem;
  margin: 0.3rem 0;
}

.tl-rail::before {
  content: '';
  position: absolute;
  top: 50%;
  left: 0;
  right: 0;
  height: 3px;
  transform: translateY(-50%);
  background: var(--dg-gradient);
}

.tl-item:first-child .tl-rail::before { left: 50%; }
.tl-item:last-child .tl-rail::before { right: 50%; }

.tl-dot {
  position: relative;
  width: 1.15rem;
  height: 1.15rem;
  border-radius: 50%;
  border: 3px solid var(--dg-purple);
  background: var(--dg-surface);
}

.tl-item.accent .tl-dot {
  width: 1.5rem;
  height: 1.5rem;
  border-color: transparent;
  background: var(--dg-gradient);
  box-shadow: 0 0 1.2rem color-mix(in srgb, var(--dg-pink) 55%, transparent);
}

.tl-title {
  font-size: 1.15rem;
  font-weight: 800;
  line-height: 1.2;
  text-wrap: balance;
}

.tl-item .dg-sub {
  text-wrap: balance;
}
</style>
