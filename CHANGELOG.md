# Changelog — Hub Device Grapher

All notable user-facing changes to **Hub Device Grapher** (`rcHubDeviceGraph`) are documented in this file.

## [1.3.4] - 2026-12-28

### Changed

- Made custom metric title inputs inside **Child Graph -> Visible Graphs and Display Order** expand fluidly across available row width (`min-width: 14rem`) so long device and capability labels remain readable without clipping.
- Updated the 3-column summary KPI grid (`lg:col-4`) and PrimeVue dropdown triggers for clean text fit across `1280px` laptop and desktop screens.

### Fixed

- Uploading or importing historical CSV/JSON metric records for the current calendar day now increments `dataRevision` immediately so browser IndexedDB caches refresh without requiring a manual cache clear.
- Keyed Child Graph in-memory static bundle caches by both Child and Parent bundle versions for seamless rolling HPM upgrades.

## [1.3.3] - 2026-12-27

### Added

- **Hub Footprint, Memory & Storage and Troubleshooting & Data Preservation Guides**: Added detailed storage, RAM, CPU, flash-wear, HPM upgrade, and File Manager data-preservation documentation in `README.md`.

### Changed

- **Renamed to Hub Device Grapher**: Renamed **Hub Device Graphing** to **Hub Device Grapher** (aligning naming across the `Hub *er` suite) while preserving the `rcHubDeviceGraph` namespace, all HPM UUIDs, Child Graphs, OAuth dashboard shortlinks, and dedicated `rc_device_metrics_*` Hubitat File Manager archives seamlessly on upgrade.

## [1.3.2] - 2026-12-17

### Added

- **Live Accordion Summary Badges, UI2 Back Navigation & Page Guides**: Added live `.rc-meta-pill` summary badges across all Parent Configuration and Child Graph accordions, unified UI2 primary-blue back arrows, and added multi-page `docs/` user guides with screenshots.

### Changed

- **Faster Multi-Week/Month Child Graph Loading**: Added direct `O(N)` primitive-array columnar downsampling (`5m`/`15m`/`60m`), visible-stream `&keys=` payload projection, and parallel `/api/filesBatch` prefetching to dramatically cut Child Graph load and cold-render times.

## [1.3.1] - 2026-12-15

### Changed

- **Lower Hub Polling Overhead**: Optimized 1-minute live device sampling and metadata caching to scan only active capability groups, reducing CPU work on hubs with large device pools.
- **Hubitat UI2 Alignment & Pre-Paint Dark Theme Embeds**: Standardized UI2 typography (`Roboto`), control heights, non-truncating metadata pills, Chart.js axis/legend fonts, and pre-paint `auto` dark-theme boot on standalone **Fullscreen** and **SVG** dashboard embeds.
- **Nordic Alphabetical Sorting (`A–Z, æ, ø, å`) & SPA Cleanup**: Alphabetized editor dropdowns and device/type/room selectors with Nordic locale sorting, added explicit UTF-8 charset headers across all API responses, and improved parent/child in-app navigation cleanup.

## [1.3.0] - 2026-12-10

### Changed

- **Faster Multi-Month Graph Loading & Instant Repeat Opens**: Multi-week and multi-month graphs now load and redraw dramatically faster with progressive chart rendering, local browser day caching, and live incremental updates without re-downloading full daily history.
- **Sortable Hubitat UI2 Live Values Table & Smoother Navigation**: Upgraded **Live Values** to a sortable Hubitat UI2 table (sorted alphabetically by default across Device/Stream, Type, Room, and Live Value), refined nested Graph Settings sub-accordions, and improved one-click and keyboard navigation between the main dashboard, settings, and child Graphs.

### Fixed

- **Reverse-Proxy, Hub Login Security & SPA Reliability**: Improved standalone **Fullscreen** and **SVG** dashboard embeds behind reverse proxies, hardened Hub Login Security handling and `403` endpoint privilege separation, eliminated browser listener accumulation across Hubitat SPA transitions, retired legacy pre-v1.2 shims and legacy JSON array parsers, and protected CSV exports against spreadsheet formula injection.

## [1.2.2] - 2026-12-07

### Changed

- **Cleaner Help Popovers & Dialogs**: Upgraded inline **(?)** tooltips, the **Overview & Quick Guide** popover, and confirmation modals to native Hubitat UI2 overlay and dialog styling with keyboard dismissal and improved light/dark contrast.

### Fixed

- **Refined Responsive Toolbars, Dropdowns & Toggle Spacing**: Wrapped device-picker toolbars cleanly on smaller screens without clipping labels, standardized compact filter/sort dropdowns and search inputs, and improved spacing between toggle switches and device icons.

## [1.2.1] - 2026-12-06

### Changed

- **Hubitat 12h/24h Clock & Regional Date Alignment**: Graph timelines, hover tooltips, SVG exports, and dashboard `Last Read` times now automatically follow your Hubitat **12-hour / 24-hour** time format and your browser's **DD/MM** or **MM/DD** date order.
- **Consistent Regional Thousand & Decimal Separators**: Aligned weekly storage estimates (`KB`) and aggregated binary duty-cycle (`%`) axis labels and tooltips with your browser's thousand and decimal formatting.

### Fixed

- **Large Raw Time-Range Reliability**: Hardened Y-axis range calculations for smooth, reliable rendering across multi-month `Raw (1m)` views.

## [1.2.0] - 2026-12-04

### Added

- **Dashboard Pause / Resume Toggle**: Added one-click collection and Graph pause/resume controls directly on the main dashboard.
- **Interactive Overview & Quick Guide**: Added a top-bar **Overview & Quick Guide** and inline **(?)** help popups across settings and Graph controls.

### Changed

- **Faster Navigation & Modular Packaging**: Added one-click back navigation from child Graphs, nested Graph Settings sections, weekly storage usage estimates, and modular `#include` library bundle packaging for faster page loads and compilation.
- **Child Sub-App Rename**: Renamed child sub-app display title from *View* to *Graph* while preserving existing HPM UUIDs and OAuth tokens for seamless in-place upgrades.

## [1.0.0] - 2026-11-30

### Added

- **Initial Public HPM Release**: Long-term local graphing across 25 Hubitat numeric and binary device/sensor capabilities with Hybrid Event + 1-minute collection, Hubitat history backfill, non-destructive smoothing, interactive Fullscreen and `2x` HiDPI SVG dashboard views, shortlink and URL-parameter overrides, and Hubitat UI2 light/dark theme styling.
