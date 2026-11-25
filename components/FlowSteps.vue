<!--
  A left-to-right pipeline: boxes joined by labelled arrows. Used wherever a
  slide argues "this happens, then this" (an ingestion pipeline, a hook
  timeline, a spec workflow) instead of a numbered list.

  steps:  [{ title, sub?, icon?, chips?: string[], code?: boolean, variant? }]
          variant: accent | green | danger | plain | ghost
  arrows: optional labels for the arrows between steps
-->
<script setup lang="ts">
interface Step {
  title: string
  sub?: string
  icon?: string
  chips?: string[]
  code?: boolean
  variant?: string
}

const props = withDefaults(defineProps<{
  steps: Step[]
  arrows?: string[]
  /** CSS grid track of each step box, e.g. `1fr` or `minmax(0, 1fr)`. */
  track?: string
  /** Applied as CSS zoom: the boxes use rem units, so the whole pipeline scales. */
  scale?: number
}>(), { arrows: () => [], track: 'minmax(0, 1fr)', scale: 1.25 })

const columns = props.steps.map(() => props.track).join(' auto ')
</script>

<template>
  <div class="dg flow-steps" :style="{ gridTemplateColumns: columns, zoom: scale }">
    <template v-for="(step, index) in steps" :key="step.title">
      <div v-if="index > 0" class="dg-arrow">
        <span class="dg-arrow-label">{{ arrows[index - 1] ?? '' }}</span>
        <span class="dg-arrow-shaft" />
      </div>
      <section class="dg-box" :class="step.variant">
        <header class="dg-head">
          <DgIcon v-if="step.icon" :name="step.icon" />
          <span>{{ step.title }}</span>
        </header>
        <div v-if="step.sub" class="dg-sub">{{ step.sub }}</div>
        <div v-if="step.chips?.length" class="flow-chips">
          <span v-for="chip in step.chips" :key="chip" class="dg-chip" :class="{ code: step.code }">{{ chip }}</span>
        </div>
      </section>
    </template>
  </div>
</template>

<style scoped>
.flow-steps {
  display: grid;
  align-items: stretch;
  gap: 0.6rem;
  margin-top: 1.8rem;
}

.flow-steps > .dg-arrow {
  align-self: center;
  min-width: 3.6rem;
}

.flow-steps .dg-box {
  min-height: 8rem;
}

.flow-steps .dg-sub {
  font-size: 1rem;
}

.flow-chips {
  display: flex;
  flex-direction: column;
  gap: 0.45rem;
  margin-top: 0.2rem;
}

.flow-chips .dg-chip {
  white-space: normal;
}
</style>
