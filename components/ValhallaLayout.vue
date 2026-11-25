<!--
  The Valhalla argument as a memory picture: the same `Array<Money>` laid out
  twice. Left, today's Kotlin value class: every element is a pointer to its own
  heap object. Right, a JVM value class (JEP 401): no identity, so the JVM may
  store the fields inline in the array. Values are illustrative; the shape is
  the point.
-->
<script setup lang="ts">
const values = [
  { amount: '10.00', currency: 'EUR' },
  { amount: '5.00', currency: 'USD' },
  { amount: '0', currency: 'JPY' },
]
</script>

<template>
  <div class="dg valhalla">
    <section class="dg-box plain">
      <header class="dg-head">Kotlin value class today</header>
      <div class="dg-label">Array&lt;Money&gt;</div>
      <div class="cells">
        <div v-for="v in values" :key="v.amount" class="cell pointer"><span class="dot" /></div>
      </div>
      <div class="cells arrows">
        <div v-for="v in values" :key="v.amount" class="dg-varrow" />
      </div>
      <div class="cells heap">
        <div v-for="(v, i) in values" :key="v.amount" class="obj" :style="{ marginTop: `${[0, 1.4, 0.6][i]}rem` }">
          <span class="header">header</span>
          <span class="dg-chip code">{{ v.amount }}</span>
          <span class="dg-chip code">{{ v.currency }}</span>
        </div>
      </div>
      <div class="dg-sub">one heap object per value, reached through a pointer</div>
    </section>

    <section class="dg-box accent">
      <header class="dg-head">With Valhalla <span class="dg-chip hot">JEP 401</span></header>
      <div class="dg-label">Array&lt;Money&gt;</div>
      <div class="cells flat">
        <div v-for="v in values" :key="v.amount" class="cell inline">
          <span class="dg-chip code">{{ v.amount }}</span>
          <span class="dg-chip code">{{ v.currency }}</span>
        </div>
      </div>
      <div class="dg-sub">no identity, so the JVM can flatten the fields into the array</div>
    </section>
  </div>
</template>

<style scoped>
.valhalla {
  display: grid;
  grid-template-columns: 1fr 1fr;
  align-items: start;
  gap: 2rem;
  margin-top: 1.4rem;
  zoom: 1.45;
}

.valhalla .dg-box {
  gap: 0.75rem;
}

.cells {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 0.5rem;
}

.cell {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 0.3rem;
  min-height: 2.8rem;
  border-radius: 0.5rem;
  border: 1.5px solid color-mix(in srgb, var(--dg-purple) 45%, transparent);
  background: color-mix(in srgb, var(--dg-purple) 6%, var(--dg-surface));
}

.cell.inline {
  padding: 0.4rem;
}

.cell.inline .dg-chip,
.obj .dg-chip {
  padding: 0.3rem 0.45rem;
  font-size: 0.85rem;
}

.dot {
  width: 0.7rem;
  height: 0.7rem;
  border-radius: 50%;
  background: var(--dg-gradient);
}

.arrows .dg-varrow {
  min-height: 2rem;
}

.heap {
  align-items: start;
  min-height: 6rem;
}

.obj {
  display: flex;
  flex-direction: column;
  align-items: stretch;
  gap: 0.25rem;
  padding: 0.45rem;
  border-radius: 0.5rem;
  border: 1.5px dashed color-mix(in srgb, var(--dg-ink) 35%, transparent);
  background: var(--dg-surface);
}

.header {
  font-size: 0.7rem;
  font-weight: 700;
  letter-spacing: 0.06em;
  text-transform: uppercase;
  text-align: center;
  opacity: 0.55;
}

.flat {
  gap: 0;
}

.flat .cell {
  border-radius: 0;
}

.flat .cell:first-child { border-radius: 0.5rem 0 0 0.5rem; }
.flat .cell:last-child { border-radius: 0 0.5rem 0.5rem 0; }
.flat .cell + .cell { border-left-width: 0; }
</style>
