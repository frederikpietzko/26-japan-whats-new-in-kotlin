<!--
  The roadmap of the upcoming releases as columns of chips, one column per
  release, each chip coloured by the stability level the feature reaches in that
  release. Replaces a table, which would be unreadable from the back row.

  releases: [{ version, when, items: [{ name, level }] }]
            level: stable | beta | alpha | experimental
-->
<script setup lang="ts">
interface Item {
  name: string
  level: 'stable' | 'beta' | 'alpha' | 'experimental'
}

interface Release {
  version: string
  when: string
  items: Item[]
}

withDefaults(defineProps<{ releases: Release[], scale?: number }>(), { scale: 1.2 })

const levels = ['stable', 'beta', 'alpha', 'experimental'] as const
</script>

<template>
  <div class="dg release-plan" :style="{ zoom: scale }">
    <div class="columns" :style="{ gridTemplateColumns: `repeat(${releases.length}, minmax(0, 1fr))` }">
      <section v-for="release in releases" :key="release.version" class="dg-box">
        <header class="dg-head">
          <span class="dg-gradient-text">{{ release.version }}</span>
          <span class="when">{{ release.when }}</span>
        </header>
        <div class="items">
          <span v-for="item in release.items" :key="item.name" class="dg-chip" :class="item.level">
            {{ item.name }}
          </span>
        </div>
      </section>
    </div>
    <div class="legend">
      <span v-for="level in levels" :key="level" class="dg-chip" :class="level">{{ level }}</span>
    </div>
  </div>
</template>

<style scoped>
.release-plan {
  margin-top: 1.4rem;
}

.columns {
  display: grid;
  gap: 1.2rem;
  align-items: stretch;
}

.dg-head {
  justify-content: space-between;
  font-size: 1.5rem;
}

.when {
  font-size: 0.95rem;
  font-weight: 600;
  opacity: 0.65;
}

.items {
  display: flex;
  flex-direction: column;
  gap: 0.45rem;
}

.items .dg-chip {
  justify-content: flex-start;
  white-space: normal;
  text-align: left;
}

.dg-chip.stable {
  border-color: color-mix(in srgb, var(--dg-green) 60%, transparent);
  background: color-mix(in srgb, var(--dg-green) 14%, transparent);
}

.dg-chip.beta {
  border-color: transparent;
  color: #fff;
  background: var(--dg-gradient);
}

.dg-chip.alpha {
  border-color: color-mix(in srgb, var(--dg-purple) 55%, transparent);
  background: color-mix(in srgb, var(--dg-purple) 10%, transparent);
}

.dg-chip.experimental {
  border-style: dashed;
  opacity: 0.75;
}

.legend {
  display: flex;
  justify-content: center;
  gap: 0.6rem;
  margin-top: 1rem;
}

.legend .dg-chip {
  font-size: 0.85rem;
  padding: 0.3rem 0.6rem;
}
</style>
