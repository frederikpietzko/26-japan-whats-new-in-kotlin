import { defineRoutesSetup } from '@slidev/types'

/**
 * slidev-theme-kotlin 0.14.1 swaps the presenter route for its tap remote on
 * every touch device. The remote only makes sense when the deck is served by
 * `slidev-kotlin-present` (which marks its pages with
 * `window.__slidevKotlinPresent`); on GitHub Pages a phone got a bare notes
 * view instead of Slidev's presenter with the current slide, the next slide,
 * the timer and the controls. Deck setups run after the theme's, so this keeps
 * the remote under its server and restores Slidev's presenter everywhere else.
 */
export default defineRoutesSetup((routes) => {
  const presenter = routes.find(route => route.name === 'presenter')
  if (!presenter)
    return routes
  const themed = presenter.component
  presenter.component = () => {
    const servedByPresent = typeof window !== 'undefined'
      && !!(window as Window & { __slidevKotlinPresent?: unknown }).__slidevKotlinPresent
    if (servedByPresent && typeof themed === 'function')
      return (themed as () => Promise<unknown>)()
    return import('@slidev/client/pages/presenter.vue')
  }
  return routes
})
