[← Back to Overview](../README.md) · [Main Dashboard](main-page.md) · [Child Graphs & Dashboard Embedding](child-graphs.md) · **Configuration & Collection Settings**

# Configuration & Collection Settings — Hub Device Graphing

Open **Configuration & Collection Settings** by clicking **Configure** on the first KPI card or the **gear icon** in the top action bar of the [Main Dashboard](main-page.md). This page controls background collection, data retention, which devices and capabilities are recorded, Graph accordion behavior, OAuth security tokens, and diagnostic logging.

![Hub Device Graphing Collection Settings](images/configuration.png)

---

## Navigation & Live Summary Badges

- **UI2 Blue Back Arrow (`← Back to Hub Device Graphing`)**: Located in the Hubitat app header next to the page title, returning you to the [Main Dashboard](main-page.md) in a single click. Remember to click **Done** at the bottom of the page whenever you want to save configuration changes.
- **5 Collapsible Accordions with Live `.rc-meta-pill` Badges**: Every configuration section features a live summary badge on the right side of its header that updates immediately as you toggle switches, adjust retention days, or select devices—so you can verify your entire setup even while sections are collapsed.

---

## 1. Collection and Retention

**Live Summary Badge Example:** `Enabled · Hybrid (1m) · Retention: 1 year (365 days)`

| Setting | Default | What It Does |
| :--- | :--- | :--- |
| **Enable Data Collection** | `Enabled` | Master switch for device event subscriptions and 1-minute snapshot logging. Turning this off pauses new recordings while keeping all historical files and Graphs viewable. |
| **Collection Mode** | `Hybrid (Live Events + 1-Minute Grid)` | Read-only indicator of the hybrid collection pipeline: incoming device events are captured immediately in memory (preserving brief sub-minute transitions and peaks) and written onto a clean 1-minute timeline flushed to flash storage every 5 samples. |
| **Data Retention (Days)** | `365` | How many days (`1` to `3,650` days / up to **10 years**) of daily compressed `.json.gz` device archives to keep in Hubitat File Manager before automatic nightly cleanup at `00:02`. Inline validation highlights out-of-range inputs and disables **Done** until a valid integer (`1–3650`) is entered. |

---

## 2. Devices & Sensors to Collect

**Live Summary Badge Example:** `24 streams · 14 devices`

The **Modern Device & Sensor Selector** probes your hub across all **25 supported numeric and binary capabilities** and presents compatible devices in a fast, searchable Hubitat UI2 picker:

- **Automatic Phantom-Capability Filtering**: Many Hubitat drivers declare capabilities that a physical device never actually populates. During probing, the selector automatically hides capability entries that have no reported attribute data on the device—and notes at the bottom how many empty capability entries were filtered out.
- **Live Selection Counter**: Displays the total number of selected attribute streams and unique devices at the top of the picker.
- **Multi-Dimensional Filtering & Sorting Toolbar**:
  - **Kind Filter (`All` / `Numeric` / `Binary`)**: Focus strictly on continuous numeric sensors (temperature, power, humidity, battery, etc.) or binary state devices (contact, motion, switches, locks, water, valves, etc.).
  - **Room Filter (`All Rooms`)**: Multi-select room filter populated from your Hubitat Rooms (including `No Room` for unassigned devices), complete with quick **Only** selection to isolate a single room.
  - **Grouping & Sort Order (`Type` / `Name` / `Room`)**:
    - **Type** *(default)*: Groups devices into collapsible capability cards (`Battery Level Devices`, `Contact Sensors`, `Power Meters`, `Temperature Sensors`, etc.) with per-category `X / Y selected` pills.
    - **Room**: Regroups streams into collapsible Hubitat Room accordions with type badges on every device tile.
    - **Name**: Flattens all matching streams into a single alphabetical grid sorted naturally (`A–Z, æ, ø, å`).
  - **Instant Search**: Filter immediately by device name, capability/type name, or room name.
  - **Expand All / Collapse All & Bulk Selection**: Expand or collapse all visible groups in one click, or use **Select All** and **Clear** (either globally for currently filtered results or inside an individual capability/room group) to batch-toggle large device sets effortlessly.
- **Device Tiles**: Click anywhere on a device tile (or its toggle switch) to select or deselect that attribute stream. Each tile displays a capability icon, the device display name, and its Hubitat Room pill (`fa-bed-front`).

See the [Supported Device & Sensor Capabilities table](../README.md#supported-device--sensor-capabilities-25-categories) in the main overview for the full list of 25 capabilities, tracked attributes, and units/states.

---

## 3. Graphs

**Live Summary Badge:** `Remember Accordions: On` *(or `Preview Only on Open`)*

- **Remember Expanded/Collapsed Accordions** *(Default: `Enabled`)*:
  - When **Enabled**, each child Graph remembers which settings accordions (`Graph Settings`, `General Settings`, `Visible Graphs and Display Order`, `Preview`, `Fullscreen and SVG Image URLs`) you left expanded or collapsed in your browser.
  - When **Disabled**, opening a child Graph always starts cleanly with **Preview** open and the configuration/URL accordions minimized.

---

## 4. Security & OAuth Token

**Live Summary Badge:** `OAuth Active` *(or `OAuth Off`)*

- **Regenerate OAuth Token**:
  - Opens a confirmation dialog warning that active dashboard URLs will be invalidated.
  - Confirming immediately revokes and rotates fresh OAuth `access_token`s and internal `editor_key`s across **both the parent app and every child Graph**.
  - After rotating tokens, open each embedded child Graph's **Fullscreen and SVG Image URLs** section to copy its updated dashboard link.

---

## 5. Logging

**Live Summary Badge:** `Info & Warnings` *(or `Info + Debug (30m)`)*

- **Enable Debug Logging** *(Default: `Disabled`)*:
  - Enables verbose diagnostic trace logging in Hubitat **Logs** (`[Hub Device Graphing #<appId>]`), always logging both device display names and device IDs (`'Device Name' (#123)`) while automatically redacting OAuth tokens and editor keys.
  - Automatically turns itself **off after 30 minutes** so verbose logging never fills your hub logs accidentally.

---

[← Back to Overview](../README.md) · [Main Dashboard](main-page.md) · [Child Graphs & Dashboard Embedding](child-graphs.md) · **Configuration & Collection Settings**
