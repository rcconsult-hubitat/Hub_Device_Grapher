[← Back to Overview](../README.md) · **Main Dashboard** · [Child Graphs & Dashboard Embedding](child-graphs.md) · [Configuration & Collection Settings](configuration.md)

# Main Dashboard — Hub Device Graphing

The **Hub Device Graphing** main page gives you an immediate overview of active device collection, quick access to all of your saved Graphs, a live sortable table of current device readings and states, and built-in tools to backfill, export, import, or reset historical data.

![Hub Device Graphing Main Dashboard](images/main-page.png)

---

## 1. Top Action Bar

In the upper-right corner of the page, three quick-action icon buttons provide instant access to help, files, and configuration:

- **Overview & Quick Guide (`?`)**: Opens an interactive walkthrough popover summarizing how to select devices, create Graphs, inspect live values, and backfill or export history (press `Esc` or click outside to close).
- **Open Hubitat File Manager**: Opens Hubitat's **File Manager** (`/hub/fileManager`) in a new browser tab so you can inspect stored `rc_device_metrics_YYYY-MM-DD.json` and `.json.gz` daily archives directly.
- **Device & Sensor Collection Settings (Gear Icon)**: Opens the [Configuration & Collection Settings](configuration.md) page where you choose which devices and capabilities to record, configure retention, rotate OAuth tokens, or enable 30-minute debug logging.

> **Status Banners**: If data collection is currently paused or no devices have been selected yet, an informational banner appears directly beneath the top bar so you always know why new readings are not being logged.

---

## 2. Overview KPI Cards & Storage Status Bar

Three summary cards and a live status bar summarize collection health and flash storage usage at a glance:

1. **Streams Tracked / Collection Paused**
   - Shows the total number of active device attribute streams and how many unique Hubitat devices they span.
   - **One-Click Pause / Resume (Pulse Icon)**: Click the circular **pulse icon** on the left side of the card to pause or resume background device subscriptions and 1-minute snapshots immediately—without opening settings or losing any historical files. Green indicates active collection; red indicates paused collection.
   - **Configure Button**: Opens [Configuration & Collection Settings](configuration.md) directly from the card.
2. **Graphs**
   - Displays the total number of saved **Hub Device Graphing Graph** child apps configured for previews, interactive fullscreen views, and dashboard SVG embeds.
3. **Days Recorded**
   - Shows how many calendar days of history are currently available and the exact count of `rc_device_metrics_*` daily log files stored on your hub.

Directly below the three cards, the **Status Summary Row** reports:
- Active stream and device counts
- **Last read** timestamp (formatted automatically in your Hubitat `12h` or `24h` clock format)
- Collection mode (`Hybrid (Events + 1m)`) and retention window (`Retention X days; daily auto-compression enabled`)
- **Average weekly storage consumption (`KB`)**, formatted with your browser's regional thousand and decimal separators so you can estimate multi-year local storage usage accurately.

---

## 3. Graph Management

The **Graph Management** card lets you organize and launch independent child **Graphs**—for example, separate views for *Indoor Climate*, *Whole-Home Power & Energy*, *Doors & Motion*, or *Battery Health*.

- **Existing Graphs**:
  - Lists every saved Graph alphabetically with summary metadata pills showing its configured time preset, granularity, visible graph count, and stream names.
  - **Open Graph**: Click any Graph card to open its [Child Graph Editor](child-graphs.md) where you can adjust settings, reorder charts, scrub timelines, and copy Fullscreen or SVG URLs.
  - **Delete**: Removes a child Graph after confirmation while leaving all recorded device history intact in File Manager.
- **Create New Graph**:
  - Type an optional label in **Enter Graph name...** (or leave it blank to auto-name as `Graph #1`, `Graph #2`, etc.).
  - Click **Save** to add the Graph to the list while staying on the main dashboard, or click **Save and Open Graph** to create it and jump straight into its editor.

---

## 4. Live Values

Expand the **Live Values** accordion to inspect the latest captured reading or binary state across every selected stream in real time (while open, the table refreshes automatically and pauses background polling whenever the browser tab is hidden):

- **A–Z Sortable Columns**: Click any column header (**Device / Sensor**, **Type**, **Room**, or **Live Value**) to sort ascending or descending. By default, streams are sorted alphabetically (`A–Z`, including Nordic/international characters `æ, ø, å`).
- **Regional & Hubitat Unit Awareness**:
  - Numeric readings resolve their live unit directly from the device (`°C` or `°F` with automatic hub-scale fallback, `%`, `W`, `kWh`, `lx`, `ppm`, `hPa`, `V`, `A`, `AQI`, `UV`) and format numbers using your browser locale's decimal and thousand separators.
  - Binary devices display human-readable states (`Open` / `Closed`, `Active` / `Inactive`, `On` / `Off`, `Locked` / `Unlocked`, `Wet` / `Dry`, `Present` / `Not Present`, `Detected` / `Clear`).
  - The **Last Read** badge in the accordion header displays the latest sample timestamp in your Hubitat `12-hour` or `24-hour` time format.

---

## 5. File Management

Expand the **File Management** accordion to back up, migrate, backfill, or clear stored device history:

- **Export Device Data (`JSON` / `CSV`)**
  - Choose any recorded **From** and **To** date range and click **Export to JSON** (compact JSON Lines format) or **Export to CSV** (UTF-8 with BOM for clean Excel/Numbers opening and formula-injection protection).
  - Unflushed in-RAM readings from the current 5-minute window are automatically flushed before export so downloads always include up-to-the-minute data.
- **Import Device Data (`JSON` / `CSV`)**
  - Click **Import from JSON** or **Import from CSV** to upload external backups (supports compact JSON Lines, Columnar Delta v2 JSON, and exported CSV files).
  - Imported records merge by timestamp into the corresponding daily files on your hub (if identical timestamps exist, imported entries overwrite existing entries for those timestamps) and automatically refresh browser caches across open Graphs.
- **Backfill Device History from Hubitat**
  - Click **Backfill device history** to scan Hubitat's internal device event database for all currently selected devices and capabilities.
  - Non-destructively merges historical Hubitat events into daily log files without overwriting existing 1-minute samples, displaying live progress and a completion summary (`Backfilled X entries (Y days)`) so new installations have populated charts on day one.
- **Hubitat File Manager**
  - Click **View File Manager** to browse or download raw `rc_device_metrics_YYYY-MM-DD.json` and `.json.gz` files in `/hub/fileManager`.
- **Reset Storage (`Clear All Data`)**
  - Permanently deletes all `rc_device_metrics_*` files from File Manager and clears in-memory caches after a confirmation dialog. Your selected devices and saved Graph configurations are preserved.

---

[← Back to Overview](../README.md) · **Main Dashboard** · [Child Graphs & Dashboard Embedding](child-graphs.md) · [Configuration & Collection Settings](configuration.md)
