---
class: diagram-slide
kodee: heart
---

# Kotlin turns 15

<Timeline :items="[
  { when: '2011', title: 'Project Kotlin', sub: 'unveiled at the JVM Language Summit' },
  { when: '2016', title: 'Kotlin 1.0', sub: 'stable, backwards compatible' },
  { when: '2017', title: 'Spring 5 + Android', sub: 'first-class support' },
  { when: '2019', title: 'Android Kotlin-first', sub: 'default for new code' },
  { when: '2024', title: 'Kotlin 2.0', sub: 'K2 compiler' },
  { when: '2026', title: '15 years', sub: 'and 2.5 on the way', accent: true },
]" :scale="1.5" :offset="8" />

<!--
- July 2011: JetBrains shows Project Kotlin at the JVM Language Summit
- 2016: 1.0, the start of the compatibility promise
- 2017: Spring Framework 5 and Android make it mainstream, also on the server
- 2024: K2, the compiler everything in this talk is built on
-->

---
class: diagram-slide
---

# Release train

<Timeline :items="[
  { when: '2.3.0', title: 'Dec 2025', sub: 'Java 25, return value checker' },
  { when: '2.3.20', title: 'Mar 2026', sub: 'kotlin-jpa, Maven defaults' },
  { when: '2.4.0', title: 'Jul 2026', sub: 'context parameters, backing fields' },
  { when: '2.4.20', title: 'Sep 2026', sub: 'when → invokedynamic' },
  { when: '2.5.0', title: 'Dec 2026', sub: 'Java 28, checks on by default', accent: true },
]" :scale="1.5" :offset="4.5" />

<div class="dg ladder">
  <span class="dg-chip muted">Experimental</span>
  <span class="dg-arrow"><span class="dg-arrow-shaft" /></span>
  <span class="dg-chip">Alpha</span>
  <span class="dg-arrow"><span class="dg-arrow-shaft" /></span>
  <span class="dg-chip hot">Beta</span>
  <span class="dg-arrow"><span class="dg-arrow-shaft" /></span>
  <span class="dg-chip green">Stable</span>
</div>

<!--
- Language release every six months (x.0), tooling release in between (x.20)
- Four minor releases since 2.0; this talk covers the 2026 ones
- Features climb the ladder: flag first, then Alpha, Beta, Stable
- Beta is new: the step between Alpha and Stable
-->
