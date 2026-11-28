---
layout: intro
class: section-intro
---

# Tooling for agents

## The IDE as a tool

<!--
- Most of you already have a coding agent in the terminal
- Without the IDE it sees text: grep, then a full Gradle build to find out what broke
- Two slides: how agents reach IntelliJ, then Kotlin knowledge for agents
-->

---
class: diagram-slide
---

# Three ways in

<CardGrid :columns="3" :scale="1.5" :cards="[
  { title: 'MCP server', body: 'tools of a running IntelliJ IDEA: problems, symbols, rename, run configurations', icon: 'application', tag: '2025.2+' },
  { title: 'Kotlin LSP', body: 'headless, for VS Code and terminal agents; Gradle and Maven projects', icon: 'code', tag: 'Alpha' },
  { title: 'IDE CLI', body: 'IntelliJ code insight as shell commands, works with JVM + Gradle today', icon: 'terminal', tag: 'new', variant: 'accent' },
]" />

<!--
- Say it: the agent gets the same answers the IDE has: types, usages, real errors
- MCP server: built into every IntelliJ-based IDE since 2025.2
  - get_file_problems, search_symbol, rename_refactoring, build_project, execute_run_configuration
  - Needs the IDE running next to the agent
- Kotlin LSP: Alpha, brew install JetBrains/utils/kotlin-lsp, VS Code extension "Kotlin by JetBrains"
- IDE CLI: the agent calls IntelliJ like any other command line tool, no IDE window
  - JVM projects built with Gradle today, which is most of this room
- Inside the IDE: AI Assistant runs Junie, Claude Code, Codex and any ACP agent
-->

---
class: code-slide
---

# Docs and skills

```bash
claude mcp add --transport http kotlinlang https://mcp.kotlinlang.org/mcp

npx skills add Kotlin/kotlin-agent-skills
```

<!--
- Say it: agents know the Kotlin of their training cutoff, not 2.5
- kotlinlang docs MCP server: current docs, also for Codex (codex mcp add)
  - kotlinlang.org/llms.txt for everything else
- Kotlin agent skills, from JetBrains:
  - Java to Kotlin migration, JPA entity mapping (kotlin-backend-jpa-entity-mapping)
  - The JPA skill knows the kotlin-jpa and backing field rules from earlier
-->
