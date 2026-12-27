# Hub Device Graphing for Hubitat Elevation

**Hub Device Graphing** (`rcHubDeviceGraph`) lets you monitor and track your **Hubitat Elevation** devices and sensors over months or years—directly on your hub with no external servers required. Build customizable interactive or crisp `2x` HiDPI SVG graphs across **25 device and sensor types**, and embed them into any dashboard using a simple shortlink or custom URL parameters.

![Hub Device Graphing Main Dashboard](docs/images/main-page.png)

---

## Documentation & Page Guides

| Guide | What It Covers |
| :--- | :--- |
| **[Main Dashboard](docs/main-page.md)** | Top action bar (`?` Quick Guide, File Manager shortcut, Configure gear), 3 KPI cards with one-click pulse pause/resume toggle, Graph Management, A–Z sortable Live Values table, and File Management (JSON/CSV export & import, non-destructive Hubitat history backfill, and storage reset). |
| **[Child Graphs & Dashboard Embedding](docs/child-graphs.md)** | Child Graph editor & live-pill accordions, all 12 General Settings, Type/Room/Text filtering, `⠿` drag-to-reorder in list or directly inside Preview, smart binary stepped (`1m`) vs. `0–100%` duty-cycle (`5m`/`15m`/`60m`) charts, synchronized crosshairs, zoom/pan, and full Shortlink vs. URL-parameter override reference. |
| **[Configuration & Collection Settings](docs/configuration.md)** | UI2 back-arrow navigation and 5 collapsible accordions with live summary pills: Collection & Retention (up to `3,650` days), 25-capability Modern Device & Sensor Selector (Numeric/Binary, Room, Sort, and Search filters), Graph accordion memory, OAuth token rotation, and 30-minute auto-off debug logging. |

---

## Key Features

1. **Long-Term Device & Sensor State History Without Database Bloat**
   To keep automations fast, Hubitat automatically trims device event history (often retaining only a small number of recent events per attribute). That makes comparing room temperatures across seasons, tracking battery discharge curves over months, auditing whole-home power/energy usage, or reviewing door/motion/switch/thermostat/valve activity over weeks impossible with native device history alone. Hub Device Graphing keeps up to **10 years (3,650 days)** of device history locally on your hub without bloating your hub database or slowing down backups.
2. **Capturing Fast Spikes, Binary Transitions, *and* Steady Trends (Hybrid Collection)**
   Pure interval polling misses short sub-minute spikes or brief door/motion openings, while pure event logging generates irregular timelines and heavy storage wear for chatty devices. Hub Device Graphing captures live state changes as they happen and records them onto a clean 1-minute timeline—preserving brief transitions while keeping multi-month charts fast and compact.
3. **No External NAS, Raspberry Pi, or Cloud Required**
   Eliminates the need to set up and maintain InfluxDB, Grafana, Prometheus, MakerAPI exporters, or cloud logging services just to visualize your home's climate, energy, air quality, security sensors, switches, locks, and battery trends.
4. **Instant Day-One Charts via Hubitat History Backfill**
   Instead of staring at empty charts after installation, the built-in **Backfill Device History from Hubitat** tool scans Hubitat's existing device event database for all selected devices and non-destructively merges that history into daily log files immediately with live progress feedback.
5. **Clean Curves Without Altering Raw Data**
   Wireless temperature, humidity, illuminance, and power sensors often exhibit brief quantization ticks or draft jitter. Each Graph offers 4 levels of **non-destructive visual smoothing** (`Off`, `Light`, `Medium`, `High`) that clean up numeric curves while leaving stored raw readings and Min/Max/Avg statistics 100% untouched.
6. **Drop-In Dashboard & Wall-Tablet Visualization**
   Build unlimited **Graphs**, each providing both an interactive **Fullscreen** page and a responsive **SVG** view—configurable either visually in the app (via a permanent **Shortlink**) or dynamically via **URL query parameters** for Hubitat Dashboards, SharpTools, HD+, ActionTiles, or wall tablets.

---

## Supported Device & Sensor Capabilities (25 Categories)

Units are automatically resolved from each device's live state (with automatic `°C` / `°F` fallback based on your hub's temperature scale), and binary state streams are plotted with clear state labels:

> **Smart Binary State & Duty-Cycle Visualization:**
> - At **Raw (1m)** granularity, binary devices render stepped state timelines labeled directly with their states (`Open / Closed`, `Active / Inactive`, `On / Off`, `Wet / Dry`, etc.).
> - At **5-Minute, 15-Minute, and 1-Hour** granularities, binary devices automatically switch to **`0%–100%` duty-cycle curves**, showing what percentage of each interval a door was open, motion was active, or a switch/HVAC ran.
> - Summary badges on binary charts report **Active % (duty cycle)**, **Activation / Transition Count**, and **Latest State**.

| Category (A–Z) | Hubitat Capability | Tracked Attribute | Type | Unit / States |
| :--- | :--- | :--- | :--- | :--- |
| **Acceleration / Vibration Sensors** | `capability.accelerationSensor` | `acceleration` | Binary | `Active` / `Inactive` |
| **Air Quality Sensors** | `capability.airQuality` | `airQualityIndex` | Numeric | `AQI` (`0` dec) |
| **Battery Level Devices** | `capability.battery` | `battery` | Numeric | `%` (`1` dec) |
| **Carbon Dioxide (CO₂) Sensors** | `capability.carbonDioxideMeasurement` | `carbonDioxide` | Numeric | `ppm` (`0` dec) |
| **Carbon Monoxide Detectors** | `capability.carbonMonoxideDetector` | `carbonMonoxide` | Binary | `Detected` / `Clear` |
| **Contact Sensors** | `capability.contactSensor` | `contact` | Binary | `Open` / `Closed` |
| **Current / Amperage Meters** | `capability.currentMeter` | `amperage` | Numeric | `A` (`2` dec) |
| **Energy Meters** | `capability.energyMeter` | `energy` | Numeric | `kWh` (`2` dec) |
| **Humidity Sensors** | `capability.relativeHumidityMeasurement` | `humidity` | Numeric | `%` (`2` dec) |
| **Illuminance (Light) Sensors** | `capability.illuminanceMeasurement` | `illuminance` | Numeric | `lx` (`1` dec) |
| **Locks** | `capability.lock` | `lock` | Binary | `Unlocked` / `Locked` |
| **Motion Sensors** | `capability.motionSensor` | `motion` | Binary | `Active` / `Inactive` |
| **Power Meters** | `capability.powerMeter` | `power` | Numeric | `W` (`2` dec) |
| **Presence Sensors** | `capability.presenceSensor` | `presence` | Binary | `Present` / `Not Present` |
| **Pressure Sensors** | `capability.pressureMeasurement` | `pressure` | Numeric | `hPa` (`2` dec) |
| **Shock / Glass Break Sensors** | `capability.shockSensor` | `shock` | Binary | `Detected` / `Clear` |
| **Smoke Detectors** | `capability.smokeDetector` | `smoke` | Binary | `Detected` / `Clear` |
| **Sound Sensors** | `capability.soundSensor` | `sound` | Binary | `Detected` / `Not Detected` |
| **Switches & Outlets** | `capability.switch` | `switch` | Binary | `On` / `Off` |
| **Temperature Sensors** | `capability.temperatureMeasurement` | `temperature` | Numeric | `°C` / `°F` (`2` dec) |
| **Thermostat Operating State** | `capability.thermostatOperatingState` | `thermostatOperatingState` | Binary | `Active` / `Idle` |
| **UV Index Sensors** | `capability.ultravioletIndex` | `ultravioletIndex` | Numeric | `UV` (`1` dec) |
| **Valves** | `capability.valve` | `valve` | Binary | `Open` / `Closed` |
| **Voltage Sensors** | `capability.voltageMeasurement` | `voltage` | Numeric | `V` (`2` dec) |
| **Water / Leak Sensors** | `capability.waterSensor` | `water` | Binary | `Wet` / `Dry` |

---

## How It Works

### 1. Hybrid Event + 1-Minute Grid Engine
- **In-Memory Event Window (`HYBRID_EVENT_WINDOW`)**: Subscribes directly to the attributes of your selected numeric and binary devices. Incoming events are parsed and tracked immediately in memory (updating live values and preserving brief sub-minute state transitions or peaks).
- **1-Minute Snapshot & 5-Minute Batched Flush (`WRITE_BUFFER`)**: Every minute (`0 * * ? * *`), `takeMeasurement` builds a sparse JSON record (`s_<deviceId>_<attribute>`) for active streams and appends it to an in-memory buffer. The buffer flushes to Hubitat File Manager (`rc_device_metrics_YYYY-MM-DD.json`) every **5 samples** (or immediately on app update, export, or nightly rollover) to minimize flash storage writes.
- **Real-Time Pending Merge**: Unflushed in-memory lines for today are automatically included when rendering Graph previews, Fullscreen pages, or SVG endpoints, giving live 1-minute responsiveness.

### 2. Nightly Columnar Delta v2 + GZIP Rollover
- At **00:02 local hub time** (`nightlyGzipCleanup`), completed prior-day `.json` files are converted into **Columnar Delta v2** format (delta-encoded timestamps and per-attribute scaled integer delta arrays) and compressed with GZIP into `rc_device_metrics_YYYY-MM-DD.json.gz`.
- Daily files older than your configured **Data Retention** window (default **365 days**, configurable from `1` to `3,650` days / 10 years) are automatically deleted.

### 3. Modular Architecture, O(N) Columnar Downsampling & Security
- **Modular Apps & Libraries**: Split cleanly across 2 apps (`Hub Device Graphing` and `Hub Device Graphing Graph`) and 6 `#include` libraries (`ConfigUI`, `DashboardJS`, `DashboardUI`, `Storage`, `ViewChartUI`, `ViewEditorUI`) for fast compilation, automatic first-open install persistence, and prewarmed immutable CSS/JS asset bundles.
- **Direct `O(N)` Columnar Downsampling & Visible-Stream Column Projection**: Multi-week and multi-month `/api/filesBatch` requests project only the **visible stream columns** requested by a Graph and run **direct `O(N)` columnar downsampling** (`5m`/`15m`/`60m`) straight across Columnar Delta v2 arrays without expanding unused device streams into row Maps. Combined with parallel initial batch prefetching, server RAM caches, immutable HTTP asset headers, a **browser IndexedDB day cache** (invalidated automatically via `dataRevision` on import, backfill, or clear), and progressive Chart.js canvas reuse, large device pools render quickly with minimal hub heap pressure.
- **Parent & Child Graph Isolation**: Each saved Graph is a standalone child app with its own independent OAuth `access_token` and `editor_key`, interactive Chart.js editor/fullscreen endpoint, and `2x` HiDPI SVG export endpoint.
- **Hardened Security, Reverse-Proxy Support & Log Hygiene**: Uses constant-time OAuth verification (`MessageDigest.isEqual`) with `403` `editor_key` privilege separation on mutating routes, origin/subpath-relative URL resolution for HTTPS and reverse proxies, Subresource Integrity (`SRI` SHA-384 hashes) on CDN scripts, `same-origin` referrer policy, CSV formula-injection escaping, strict regex validation, a 20 MB GZIP decompression guard, and automatic credential redaction in logs (with 30-minute debug log auto-shutoff).

---

## Hub Footprint, Memory & Storage

| Resource | Footprint & Bounds |
| :--- | :--- |
| **Code & HPM Bundle Size** | `2` Apps (Parent + Child Graph) + `6` `#include` Libraries — **`567 KB`** Groovy source (`8,949` lines; **`~114 KB`** compressed HPM library `.zip`) |
| **File Manager Disk Storage** | **`~5–25 KB/week` (`~0.3–1.3 MB/year`)** for `20–50` active sensors across daily GZIP Columnar Delta v2 archives (`rc_device_metrics_YYYY-MM-DD.json.gz`; today's live append file `rc_device_metrics_YYYY-MM-DD.json` compresses nightly at `00:02`), with `365`-day default retention (`1–3,650` days configurable) and a `20 MB` GZIP decompression guard |
| **App `state` & Steady-State RAM** | **`~8–20 KB`** Parent `state` + **`~3–6 KB`** per Child Graph `state` (zero time-series points stored in Hubitat's H2 app database). *Platform compile note:* HPM install/update expands committed JVM memory (`freeOSMemory`) by `~18–28 MB` during `groovyc` compilation |
| **Background CPU & Flash Wear** | Event-driven + Hybrid `1m` active-device grid with **`5-minute` (`5`-sample) RAM write batching** (`1` flash flush per `5` min instead of per event) |

---

## Installation

### Via Hubitat Package Manager (Recommended)
1. Open **Hubitat Package Manager (HPM)** on your hub.
2. Search for **Hub Device Graphing** (via **Search by Keywords** or **Browse by Tags**), or select **Install** -> **From a URL** and paste:
   ```text
   https://raw.githubusercontent.com/rcconsult-hubitat/Hub_Device_Graphing/main/packageManifest.json
   ```
3. Follow the prompts. HPM will install the **6 required libraries** plus both **Hub Device Graphing** and **Hub Device Graphing Graph**, and enable **OAuth** on both apps automatically.
4. Go to **Apps** -> **Add User App** -> **Hub Device Graphing** (installs immediately on open), then open **[Configuration & Collection Settings](docs/configuration.md)** to select your devices and **[Child Graphs](docs/child-graphs.md)** to customize views and copy dashboard URLs.

### Manual Installation
1. In Hubitat **Developer Tools -> Libraries Code**, click **New Library** and save all **6 required libraries** first: `HubDeviceGraphingConfigUI.groovy`, `HubDeviceGraphingDashboardJS.groovy`, `HubDeviceGraphingDashboardUI.groovy`, `HubDeviceGraphingStorage.groovy`, `HubDeviceGraphingViewChartUI.groovy`, and `HubDeviceGraphingViewEditorUI.groovy`.
2. In **Developer Tools -> Apps Code**, click **New App**, import or paste `Hub_Device_Graphing.groovy`, click **Save**, then click **OAuth** -> **Enable OAuth in App** -> **Update**.
3. Click **New App** again, import or paste `Hub_Device_Graphing_Graph.groovy`, click **Save**, then click **OAuth** -> **Enable OAuth in App** -> **Update**.
4. Go to **Apps** -> **Add User App** -> **Hub Device Graphing**.

---

## Configuration Reference

See **[Configuration & Collection Settings](docs/configuration.md)** for full details on each collapsible section and live summary badge:

| Section | Setting | Default | Description |
| :--- | :--- | :--- | :--- |
| **1. Collection and Retention** | `Enable Data Collection` | `Enabled` | Master switch for device event subscriptions and 1-minute snapshot logging. |
| **1. Collection and Retention** | `Collection Mode` | `Hybrid (Live Events + 1-Minute Grid)` | Read-only indicator of live in-memory event capture paired with 1-minute snapshots (flushed every 5 samples). |
| **1. Collection and Retention** | `Data Retention (Days)` | `365` | Days (`1`–`3,650`, up to 10 years) of compressed `.json.gz` daily device archives kept before nightly `00:02` cleanup. |
| **2. Devices & Sensors to Collect** | `Modern Device & Sensor Selector` | None selected | Searchable 25-capability UI2 picker with `All / Numeric / Binary`, Room, and `Type / Name / Room` filters plus automatic phantom-capability filtering. |
| **3. Graphs** | `Remember Expanded/Collapsed Accordions` | `Enabled` | Remembers which settings accordions were left expanded or collapsed per child Graph (when off, opens with `Preview` only). |
| **4. Security & OAuth Token** | `Regenerate OAuth Token` | — | Revokes and rotates fresh OAuth `access_token`s and internal `editor_key`s across both the parent app and all child Graphs. |
| **5. Logging** | `Enable Debug Logging` | `Disabled` | Enables verbose diagnostic trace logging (with device names/IDs and credential redaction) that automatically turns off after 30 minutes. |

---

## Troubleshooting, Upgrades & Data Preservation

- **In-Place HPM Upgrades**: Updating via Hubitat Package Manager preserves all Child Graphs, device/attribute selections, shortlinks, OAuth tokens, and daily File Manager data archives automatically. See [CHANGELOG.md](CHANGELOG.md) for release history.
- **Uninstallation & Data Preservation**: Removing the app tears down Child Graphs, unschedules flush/retention jobs, unsubscribes events, and clears static caches and `state` while **intentionally leaving `rc_device_metrics_*.json` / `.json.gz` archives intact in Hubitat File Manager** so multi-year sensor history is preserved (delete manually in **Settings → File Manager** only if you wish to purge stored archives).
- **Initial Backfill Depth & Dashboard Embeds**: On first install, historical backfill seeds from Hubitat's built-in device event log (typically limited by each device's Hubitat *Event History Size*); full multi-year depth accumulates continuously thereafter. Standalone `/fullscreen` and `/svg` endpoints support both `http://` and `https://` and operate without requiring `HUBSESSION` browser cookies when Hub Login Security is enabled.

---

## Repository Policy

This repository is a read-only release mirror maintained from the author's local workspace for **Hubitat Package Manager (HPM)** distribution. External Pull Requests and GitHub Issues are disabled.

## License

Released under the [MIT License](LICENSE).
