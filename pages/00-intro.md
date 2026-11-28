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

# State of Kotlin 2026

<CardGrid :columns="3" :scale="1.45" :cards="[
  { title: '8.1M', body: 'Kotlin developers worldwide, estimated', icon: 'users' },
  { title: '50%+', body: 'use Kotlin for backend work', icon: 'cloud' },
  { title: '61%', body: 'of backend Kotlin developers use Spring', icon: 'enterprise' },
  { title: '51%', body: 'of backend Kotlin developers use Ktor', icon: 'network' },
  { title: '8×', body: 'Kotlin adoption in Spring Boot 2 → 3 migrations', icon: 'chart-line', variant: 'accent' },
  { title: '70%', body: 'of new backend adopters already had Spring', icon: 'renew' },
]" />

<!--
- Say it: half of all Kotlin developers write backend code, and most of them next to Spring
- Source: kotlinlang.org/state-of-kotlin-2026, IDE data plus the survey
- Spring and Ktor add up to more than 100%: many teams use both
- 8x: projects that migrated Spring Boot 2 to 3 adopted Kotlin eight times more often than teams that stayed
  - Spring Boot 4 is the next migration moment; we come back to it in the JVM section
- Strategic Spring partnership since 2025, security and support policy for the stdlib since 2026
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
