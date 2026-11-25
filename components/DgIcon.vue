<!--
  A named Carbon icon for the diagram components. Slidev resolves icons as
  static `<carbon-* />` tags at compile time, which a generic component cannot
  do for an icon name it receives as a prop - so the icons the diagrams use are
  imported once here and looked up by name.
-->
<script setup lang="ts">
import { computed } from 'vue'
import AiResults from '~icons/carbon/ai-results'
import Analytics from '~icons/carbon/analytics'
import Api from '~icons/carbon/api'
import Application from '~icons/carbon/application'
import Book from '~icons/carbon/book'
import Bot from '~icons/carbon/bot'
import Branch from '~icons/carbon/branch'
import Building from '~icons/carbon/building'
import Catalog from '~icons/carbon/catalog'
import ChartLine from '~icons/carbon/chart-line'
import ChartNetwork from '~icons/carbon/chart-network'
import Chat from '~icons/carbon/chat'
import Checkmark from '~icons/carbon/checkmark-outline'
import Close from '~icons/carbon/close-outline'
import Cloud from '~icons/carbon/cloud'
import Code from '~icons/carbon/code'
import Construction from '~icons/carbon/construction'
import Cube from '~icons/carbon/cube'
import Database from '~icons/carbon/data-base'
import Debug from '~icons/carbon/debug'
import DecisionTree from '~icons/carbon/decision-tree'
import Document from '~icons/carbon/document'
import Edit from '~icons/carbon/edit'
import Education from '~icons/carbon/education'
import Enterprise from '~icons/carbon/enterprise'
import Events from '~icons/carbon/events'
import Filter from '~icons/carbon/filter'
import Flash from '~icons/carbon/flash'
import Flow from '~icons/carbon/flow'
import Folder from '~icons/carbon/folder'
import GatewayApi from '~icons/carbon/gateway-api'
import HelpDesk from '~icons/carbon/help-desk'
import Hourglass from '~icons/carbon/hourglass'
import Identification from '~icons/carbon/identification'
import Idea from '~icons/carbon/idea'
import Laptop from '~icons/carbon/laptop'
import Layers from '~icons/carbon/layers'
import ListChecked from '~icons/carbon/list-checked'
import Locked from '~icons/carbon/locked'
import MagicWand from '~icons/carbon/magic-wand'
import Meter from '~icons/carbon/meter'
import Microscope from '~icons/carbon/microscope'
import ModelAlt from '~icons/carbon/model-alt'
import Money from '~icons/carbon/money'
import Network from '~icons/carbon/network-3'
import ParentChild from '~icons/carbon/parent-child'
import Password from '~icons/carbon/password'
import Query from '~icons/carbon/query'
import Receipt from '~icons/carbon/receipt'
import Recording from '~icons/carbon/recording'
import Renew from '~icons/carbon/renew'
import Report from '~icons/carbon/report'
import Review from '~icons/carbon/review'
import Rule from '~icons/carbon/rule'
import Scales from '~icons/carbon/scales'
import Search from '~icons/carbon/search'
import Security from '~icons/carbon/security'
import Send from '~icons/carbon/send'
import SettingsAdjust from '~icons/carbon/settings-adjust'
import StopSign from '~icons/carbon/stop-sign'
import Tag from '~icons/carbon/tag'
import Task from '~icons/carbon/task'
import Terminal from '~icons/carbon/terminal'
import TextLinkAnalysis from '~icons/carbon/text-link-analysis'
import Time from '~icons/carbon/time'
import ToolKit from '~icons/carbon/tool-kit'
import TreeViewAlt from '~icons/carbon/tree-view-alt'
import User from '~icons/carbon/user'
import UserMultiple from '~icons/carbon/user-multiple'
import View from '~icons/carbon/view'
import Warning from '~icons/carbon/warning-alt'

const icons: Record<string, unknown> = {
  'ai-results': AiResults,
  'analytics': Analytics,
  'api': Api,
  'application': Application,
  'book': Book,
  'bot': Bot,
  'branch': Branch,
  'building': Building,
  'catalog': Catalog,
  'chart-line': ChartLine,
  'chart-network': ChartNetwork,
  'chat': Chat,
  'check': Checkmark,
  'close': Close,
  'cloud': Cloud,
  'code': Code,
  'construction': Construction,
  'cube': Cube,
  'database': Database,
  'debug': Debug,
  'decision-tree': DecisionTree,
  'document': Document,
  'edit': Edit,
  'education': Education,
  'enterprise': Enterprise,
  'events': Events,
  'filter': Filter,
  'flash': Flash,
  'flow': Flow,
  'folder': Folder,
  'gateway': GatewayApi,
  'help-desk': HelpDesk,
  'hourglass': Hourglass,
  'identification': Identification,
  'idea': Idea,
  'laptop': Laptop,
  'layers': Layers,
  'list-checked': ListChecked,
  'locked': Locked,
  'magic-wand': MagicWand,
  'meter': Meter,
  'microscope': Microscope,
  'model': ModelAlt,
  'money': Money,
  'network': Network,
  'parent-child': ParentChild,
  'password': Password,
  'query': Query,
  'receipt': Receipt,
  'recording': Recording,
  'renew': Renew,
  'report': Report,
  'review': Review,
  'rule': Rule,
  'scales': Scales,
  'search': Search,
  'security': Security,
  'send': Send,
  'settings': SettingsAdjust,
  'stop': StopSign,
  'tag': Tag,
  'task': Task,
  'terminal': Terminal,
  'text-link': TextLinkAnalysis,
  'time': Time,
  'tool': ToolKit,
  'tree': TreeViewAlt,
  'user': User,
  'users': UserMultiple,
  'view': View,
  'warning': Warning,
}

const props = defineProps<{ name: string }>()
const icon = computed(() => icons[props.name])
</script>

<template>
  <component :is="icon" v-if="icon" class="dg-icon" />
  <span v-else class="dg-icon" :title="`unknown icon ${name}`">?</span>
</template>
