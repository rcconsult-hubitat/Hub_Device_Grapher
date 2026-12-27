[← Back to Overview](../README.md) · [Main Dashboard](main-page.md) · **Child Graphs & Dashboard Embedding** · [Configuration & Collection Settings](configuration.md)

# Child Graphs & Dashboard Embedding — Hub Device Graphing

Each saved **Hub Device Graphing Graph** is an independent child app with its own layout, stream selection, colors, interactive Chart.js editor, standalone **Fullscreen** page, and `2x` HiDPI **SVG** endpoint. Changes you make inside a Graph auto-save immediately in the background—no manual save button required.

![Hub Device Graphing Child Graph Editor](images/child-graph-editor.png)

---

## Navigation & Live Summary Badges

- **UI2 Blue Back Arrow (`← Back to Hub Device Graphing`)**: Located in the top Hubitat app header next to the Graph's title, taking you straight back to the [Main Dashboard](main-page.md) in one click.
- **5 Collapsible Accordions with Live `.rc-meta-pill` Badges**: All three top-level accordions (**Graph Settings**, **Preview**, and **Fullscreen and SVG Image URLs**) plus both nested sub-accordions inside **Graph Settings** (**General Settings** and **Visible Graphs and Display Order**) display live summary pills that update dynamically as you adjust settings:
  - **Graph Settings**: e.g., `Latest Month · 1h Avg · 6 / 24 graphs`
  - **General Settings**: e.g., `Latest Month · 1h Avg · Smooth: Off · Y-Axis: Adjusted · 2 Columns`
  - **Visible Graphs and Display Order**: e.g., `6 / 24 visible`
  - **Preview**: e.g., `6 graphs · 2026-11-18 – 2026-12-17`
  - **Fullscreen and SVG Image URLs**: e.g., `4 URLs Ready · App #412`

![Hub Device Graphing Child Graph Settings](images/child-graph-settings.png)

---

## 1. Graph Settings

### A. General Settings (12 Controls)

Every control includes an inline **`?` help icon** explaining its behavior and takes effect immediately in **Preview** and on Shortlink-embedded dashboards:

| Setting | Options / Format | Default | Description |
| :--- | :--- | :--- | :--- |
| **Graph Name** | Free text (up to 100 chars) | Auto-named (`Graph #N`) | Updates the child app's display name in Hubitat's **Apps** list, on the Main Dashboard, and in Graph headers. |
| **Date Range** | `Latest Day`, `Latest Week`, `Latest Month`, `Latest Year`, `Specific Date Range...` | `Latest Month` | Chooses which recorded daily `.json` / `.json.gz` device archives to load. Selecting `Specific Date Range...` reveals inline **From** and **To** date dropdowns. |
| **View Granularity** | `Raw (1m)`, `5-Minute Average`, `15-Minute Average`, `1-Hour Average` | `1-Hour Average` | Controls time-bucket aggregation. `Raw (1m)` plots every 1-minute sample; `5m`, `15m`, and `60m` aggregate numeric readings and calculate binary duty-cycle percentages (`0%–100%`). |
| **Graph Smoothing** | `Off (Raw Data)`, `Light`, `Medium`, `High` | `Off (Raw Data)` | Non-destructive visual curve smoothing for numeric streams (`Light` ~7m despike, `Medium` ~15m draft filter, `High` ~30–45m trend filter). Stored raw readings and Min/Max/Avg badges are never altered. |
| **Y-Axis Scaling** | `Adjusted Range (±10%)`, `Full Range` | `Adjusted Range (±10%)` | `Adjusted Range` frames `±10%` around visible min/max values (clamping `%` streams cleanly within `0–100%`); `Full Range` anchors numeric Y-axes at `0`. |
| **Graph Titles** | `Show Titles`, `Hide Titles` | `Show Titles` | Shows or hides the title header above each chart card. |
| **Min / Max / Avg Stats** | `Show Stats`, `Hide Stats` | `Show Stats` | Shows or hides summary badges (`Max`, `Min`, and `Avg` on numeric charts; `<Active> %`, `Events`, and `Last` state on binary charts). |
| **Crosshair / Synchronized Scrubbing** | `Enabled (Sync All Tooltips & Crosshairs)`, `Disabled` | `Enabled` | Hovering or scrubbing over any chart draws a vertical time crosshair and displays synchronized tooltips across **all visible charts** at that exact timestamp. |
| **Theme** | `Auto (Follow Hubitat / System)`, `Dark`, `Light` | `Auto` | Matches your Hubitat UI2 / OS light or dark mode automatically (with pre-paint dark-theme boot on standalone embeds to prevent white flashes), or forces `Light` or `Dark`. |
| **Graph Zoom & Pan** | `Disabled`, `Enabled` | `Disabled` | Enables mouse-wheel / pinch zooming and click-drag panning along the time axis on Preview and Fullscreen charts, adding a per-chart **Reset Zoom** button whenever zoomed in. |
| **Columns** | `1 Column (Stacked)` to `10 Columns` | `1 Column (Stacked)` | Arranges visible graphs into a responsive multi-column grid (`1` to `10` side-by-side columns per row). |
| **Graph Height** | CSS length (`px`, `%`, `vh`, `rem`, `em`) | `320px` | Sets per-chart canvas height (minimum `100px`). Supports tapping or holding the **Up / Down** arrow keys to step values smoothly. |

---

### B. Visible Graphs and Display Order

Choose which collected device streams appear in this Graph, customize their appearance, and arrange their exact display order:

- **Filter & Sort Toolbar**:
  - **Types Multi-Select**: Filter the stream list by one or more device capability types (with quick `Only` selection).
  - **Rooms Multi-Select**: Filter streams by Hubitat Room (`All Rooms`, specific rooms, or `No Room`).
  - **Sort Selector**: Order streams by **Sort: Custom** (manual drag order), **Sort: Name**, **Sort: Room**, or **Sort: Type** (all alphabetical options use Nordic-aware `A–Z, æ, ø, å` sorting).
  - **Instant Search**: Type in **Filter by type, name, or room...** to narrow large device lists immediately.
  - **Reset to Default**: Restores default visibility, titles, `#RRGGBB` colors, and display order for this Graph.
- **Per-Stream Controls**:
  - **Visibility Switch**: Toggle individual device streams on or off for this Graph without affecting data collection or other Graphs.
  - **Custom Title Input**: Rename any chart header (for example, shortening `Living Room Multisensor - Temperature` to `Living Room`).
  - **Color Swatch (`#RRGGBB`)**: Click the color picker on any row to choose a custom hex line/fill color.
  - **Type & Room Metadata Pills**: Right-aligned pills show each stream's capability type and assigned Hubitat Room.
- **Two Ways to Drag-and-Drop (`⠿`)**:
  1. Drag the **`⠿` grip handle** on any row inside **Visible Graphs and Display Order**.
  2. Or drag the **`⠿` grip handle** in the upper-left corner of any rendered chart card **directly inside the Preview grid** to rearrange multi-column layouts visually.

---

## 2. Preview & Smart Binary Visualization

The **Preview** accordion (expanded by default) renders your live charts using the exact layout, theme, smoothing, and column grid that standalone Fullscreen and SVG embeds will display:

- **Smart Binary Stepped vs. Duty-Cycle Charts**:
  - At **`Raw (1m)`** granularity, binary devices (contact sensors, motion sensors, switches, locks, valves, water sensors, presence, thermostat operating state, etc.) plot crisp **stepped state timelines** labeled directly with their active/inactive states (`Open / Closed`, `Active / Inactive`, `On / Off`, `Wet / Dry`, etc.).
  - At **`5-Minute`**, **`15-Minute`**, and **`1-Hour`** granularities, binary streams automatically transition to **`0%–100%` duty-cycle curves**, revealing what percentage of each interval a door stood open, a room had motion, or a heater/switch ran.
  - Binary summary badges report **Active %** (overall duty cycle across the window), **Events** (activation/transition count), and **Last** (most recent state).
- **Live Incremental Polling & Regional Formatting**:
  - Open Preview and Fullscreen views automatically fetch new 1-minute readings in the background (pausing when the browser tab is hidden) without re-downloading historical daily archives.
  - Timelines, hover tooltips, and SVG axes automatically honor your Hubitat **`12h` / `24h` clock** and your browser's **`DD/MM` or `MM/DD`** date order and thousand/decimal separators.
  - Long time ranges (>1,000 points) use peak-preserving **LTTB** downsampling so spikes and minimums remain visually accurate.

---

## 3. Fullscreen and SVG Image URLs (Dashboard Embedding)

Expand **Fullscreen and SVG Image URLs** at the bottom of the Graph editor to copy ready-to-embed links with one-click **Copy** buttons. Both **SVG** (`2x` HiDPI vector image, ideal for Hubitat Dashboard Image tiles, HD+, SharpTools, and wall tablets) and **Fullscreen** (interactive HTML/Chart.js page with synchronized crosshairs, tooltips, and optional zoom/pan) are provided in two formats:

### Mode 1: Compact Shortlink URLs (`?id=<childId>`) — *Recommended*

```text
http://hubitat.local/apps/api/<childId>/svg?id=<childId>&access_token=<YOUR_TOKEN>
http://hubitat.local/apps/api/<childId>/fullscreen?id=<childId>&access_token=<YOUR_TOKEN>
```

- Loads all saved settings dynamically from child Graph `<childId>`.
- Whenever you change date ranges, colors, streams, smoothing, or columns in the Graph editor, **every dashboard using the Shortlink updates automatically** without editing dashboard tile URLs.

### Mode 2: Parameterized Override URLs (Omit `id=`)

```text
http://hubitat.local/apps/api/<childId>/svg?metrics=s_42_temperature,s_42_humidity&preset=week&granularity=15&smoothing=light&cols=2&theme=dark&access_token=<YOUR_TOKEN>
http://hubitat.local/apps/api/<childId>/fullscreen?metrics=s_42_temperature,s_42_humidity&preset=month&granularity=60&zoom=true&syncScrub=true&access_token=<YOUR_TOKEN>
```

- When `id` is omitted, query parameters override the Graph's saved settings directly in the URL—allowing a single child Graph to serve multiple differently styled dashboard tiles.

### Complete URL Parameter Reference

| URL Parameter | Accepted Values | Default | Applies To | Description |
| :--- | :--- | :--- | :--- | :--- |
| `access_token` | Child Graph OAuth token *(required)* | — | Fullscreen & SVG | Authenticates read-only dashboard access to this child Graph (never grants write/editor access). |
| `id` | Child App ID *(optional)* | — | Fullscreen & SVG | Enables **Shortlink mode**, loading all saved settings from the Graph. Omit `id` to use the query overrides below. |
| `metrics` | Comma-separated stream keys | — *(required when `id` omitted)* | Fullscreen & SVG | Stream keys to plot in display order (format: `s_<deviceId>_<attribute>`, e.g., `s_42_temperature,s_42_humidity,s_55_contact`). |
| `preset` | `day`, `week`, `month`, `year`, `custom` | `month` | Fullscreen & SVG | Time range window to load. |
| `fromDate` | `YYYY-MM-DD` | — | Fullscreen & SVG | Start date (inclusive) when `preset=custom`. |
| `toDate` | `YYYY-MM-DD` | — | Fullscreen & SVG | End date (inclusive) when `preset=custom`. |
| `granularity` | `1`, `5`, `15`, `60` | `60` | Fullscreen & SVG | Bucket size in minutes (`1` = Raw 1m / stepped binary states; `5`, `15`, `60` = averaged numeric / `0–100%` binary duty cycle). |
| `smoothing` | `off`, `light`, `medium`, `high` | `off` | Fullscreen & SVG | Non-destructive visual curve smoothing for numeric streams (`off` plots exact readings; stats remain untouched). |
| `yScale` | `adjusted`, `full` | `adjusted` | Fullscreen & SVG | `adjusted` zooms `±10%` around visible min/max; `full` anchors numeric Y-axes at `0`. |
| `showTitles` | `true`, `false` | `true` | Fullscreen & SVG | Shows or hides the title header on each chart card. |
| `showStats` | `true`, `false` | `true` | Fullscreen & SVG | Shows or hides summary stat badges (`Max / Min / Avg` or `Active % / Events / Last`). |
| `theme` | `auto`, `light`, `dark` | `auto` | Fullscreen & SVG | Color palette (`auto` follows browser/OS `prefers-color-scheme`). |
| `cols` | `1` to `10` | `1` | Fullscreen & SVG | Number of side-by-side graph columns per row. |
| `height` | URL-encoded CSS length | `320px` | Fullscreen & SVG | Per-chart height (e.g., `320px`, `50%25`, `45vh`, `20rem`). |
| `zoom` | `true`, `false` | `false` | Fullscreen only | Enables mouse-wheel / pinch zooming and click-drag panning along the time axis. |
| `syncScrub` | `true`, `false` | `true` | Fullscreen only | Enables synchronized vertical time crosshairs and simultaneous tooltips across all visible graphs. |
| `colors` | URL-encoded JSON object | `{}` | Fullscreen & SVG | Custom `#RRGGBB` hex colors per stream key (e.g., `%7B%22s_42_temperature%22%3A%22%23ef4444%22%7D`). |
| `labels` | URL-encoded JSON object | `{}` | Fullscreen & SVG | Custom display titles per stream key (e.g., `%7B%22s_42_temperature%22%3A%22Living%20Room%22%7D`). |

> **Reverse-Proxy & HTTPS Ready**: All Fullscreen asset links and API calls use origin- and subpath-relative URLs, working seamlessly over local `http://hubitat.local`, Hubitat HTTPS / Hub Login Security, and custom reverse proxies without exposing internal `editor_key` write credentials.

---

[← Back to Overview](../README.md) · [Main Dashboard](main-page.md) · **Child Graphs & Dashboard Embedding** · [Configuration & Collection Settings](configuration.md)
