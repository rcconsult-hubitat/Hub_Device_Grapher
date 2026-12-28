library(
    name: "HubDeviceGrapherViewEditorUI",
    namespace: "rcHubDeviceGraph",
    author: "Rasmus Christiansen",
    category: "Utility",
    description: "Sub-App Editor Page HTML, Graph Settings Accordions, and Interactive Editor JS for Hub Device Grapher Graph."
)

String safeInlineJson(def obj) {
    return groovy.json.JsonOutput.toJson(obj)
        .replaceAll("(?i)</script", "<\\\\/script")
        .replace("\u2028", "\\u2028")
        .replace("\u2029", "\\u2029")
}

String getSharedChartPreloadLinks(Boolean includeZoom = false) {
    String zoomPreloads = includeZoom ? stripLibraryMarkers("""
<link rel="preload" href="https://cdn.jsdelivr.net/npm/hammerjs@2.0.8/hammer.min.js" as="script" integrity="sha384-Cs3dgUx6+jDxxuqHvVH8Onpyj2LF1gKZurLDlhqzuJmUqVYMJ0THTWpxK5Z086Zm" crossorigin="anonymous">
<link rel="preload" href="https://cdn.jsdelivr.net/npm/chartjs-plugin-zoom@2.0.1/dist/chartjs-plugin-zoom.min.js" as="script" integrity="sha384-zPzbVRXfR492Sd5D+HydTYCxxgHAfgVO8KERbLlpeH5unsmbAEXrscGUUqLZG9BM" crossorigin="anonymous">
    """) : ""
    return stripLibraryMarkers("""
<link rel="preconnect" href="https://cdn.jsdelivr.net" crossorigin>
<link rel="preload" href="https://cdn.jsdelivr.net/npm/chart.js@4.4.3/dist/chart.umd.min.js" as="script" integrity="sha384-JUh163oCRItcbPme8pYnROHQMC6fNKTBWtRG3I3I0erJkzNgL7uxKlNwcrcFKeqF" crossorigin="anonymous">
${zoomPreloads}
    """)
}

String getSubAppJsPrelude() {
    return getCachedChildStaticString("subAppJsPrelude") {
        stripLibraryMarkers("""
var CDN_SRI_MAP = {
'https://cdn.jsdelivr.net/npm/chart.js@4.4.3/dist/chart.umd.min.js': 'sha384-JUh163oCRItcbPme8pYnROHQMC6fNKTBWtRG3I3I0erJkzNgL7uxKlNwcrcFKeqF',
'https://cdn.jsdelivr.net/npm/hammerjs@2.0.8/hammer.min.js': 'sha384-Cs3dgUx6+jDxxuqHvVH8Onpyj2LF1gKZurLDlhqzuJmUqVYMJ0THTWpxK5Z086Zm',
'https://cdn.jsdelivr.net/npm/chartjs-plugin-zoom@2.0.1/dist/chartjs-plugin-zoom.min.js': 'sha384-zPzbVRXfR492Sd5D+HydTYCxxgHAfgVO8KERbLlpeH5unsmbAEXrscGUUqLZG9BM'
};
function loadScriptChain(urls, callback, skipReadyFlag) {
var list = Array.isArray(urls) ? urls.filter(Boolean) : [];
if (list.length === 0) {
if (!skipReadyFlag) window._rcChartLibsReady = true;
if (callback) callback();
return;
}
var remaining = 0, finished = false;
function markOneDone() {
if (finished) return;
remaining--;
if (remaining <= 0) {
finished = true;
if (!skipReadyFlag) window._rcChartLibsReady = true;
if (callback) callback();
}
}
for (var i = 0; i < list.length; i++) {
(function(currentUrl) {
var existing = document.querySelector('script[src="' + currentUrl + '"]');
if (existing && existing.getAttribute('data-loaded') === 'true') {
return;
}
remaining++;
if (existing) {
existing.addEventListener('load', markOneDone, { once: true });
existing.addEventListener('error', markOneDone, { once: true });
return;
}
var s = document.createElement('script');
s.src = currentUrl;
s.async = false;
if (CDN_SRI_MAP[currentUrl]) {
s.crossOrigin = 'anonymous';
s.integrity = CDN_SRI_MAP[currentUrl];
}
s.setAttribute('data-loading', 'true');
s.onload = function() {
s.removeAttribute('data-loading');
s.setAttribute('data-loaded', 'true');
markOneDone();
};
s.onerror = function() {
s.removeAttribute('data-loading');
markOneDone();
};
document.head.appendChild(s);
})(list[i]);
}
if (remaining === 0) {
finished = true;
if (!skipReadyFlag) window._rcChartLibsReady = true;
if (callback) callback();
}
}
        """)
    }
}

String getSubAppCssBlock() {
    return getCachedChildStaticString("subAppCssBlock") {
        stripLibraryMarkers("""
.rc-settings-grid {
display: grid;
grid-template-columns: 1fr;
gap: 1rem;
align-items: start;
}
.rc-settings-left, .rc-settings-right {
display: flex;
flex-direction: column;
gap: 1rem;
}
details.hubitat-accordion.rc-sub-accordion > summary {
padding: 0.75rem 1rem;
font-size: 1rem;
font-weight: 600;
background: var(--surface-ground, rgba(128, 128, 128, 0.06));
border-radius: var(--border-radius, 0.5rem);
}
details.hubitat-accordion.rc-sub-accordion[open] > summary {
border-bottom: 1px solid var(--surface-border, var(--border-color));
border-bottom-left-radius: 0;
border-bottom-right-radius: 0;
padding-bottom: 0.75rem;
margin-bottom: 0;
}
details.hubitat-accordion.rc-sub-accordion > .rc-accordion-body {
padding: 1.25rem;
}
#generalSettingsAccordion > .rc-accordion-body, .rc-urls-fields {
display: flex;
flex-direction: column;
gap: 1.25rem;
}
.rc-editor-field {
display: flex;
flex-direction: column;
gap: 0.375rem;
}
.rc-editor-field > label {
font-family: var(--font-family, Roboto, Helvetica, Arial, sans-serif);
font-size: 1rem;
font-weight: 600;
color: var(--text-primary);
margin: 0;
padding: 0 0 0 0.25rem;
line-height: 1.4;
}
#subAppNameInput, #fsHeightInput, #childSvgFull, #childSvgCompact, #childFsFull, #childFsCompact {
height: 2.75rem !important;
min-height: 2.75rem !important;
padding: 0.5rem 1rem !important;
font-family: var(--font-family, Roboto, Helvetica, Arial, sans-serif) !important;
font-size: 1rem !important;
border-radius: 1.5rem !important;
box-sizing: border-box !important;
}
#generalSettingsAccordion .p-dropdown.w-full {
height: 2.75rem !important;
min-height: 2.75rem !important;
}
#generalSettingsAccordion .p-dropdown.w-full .p-dropdown-label {
padding: 0 0.25rem 0 1rem !important;
font-family: var(--font-family, Roboto, Helvetica, Arial, sans-serif) !important;
font-size: 1rem !important;
}
.rc-date-range-inline {
display: flex;
flex-wrap: wrap;
align-items: center;
gap: 0.5rem;
margin-top: 0.5rem;
padding: 0.5rem 0.75rem;
background-color: var(--surface-card, var(--bg-primary));
border: 1px solid var(--surface-border, var(--border-color));
border-radius: var(--border-radius, 0.5rem);
}
#customDateRangeGroup.rc-date-range-inline .p-dropdown.rc-pv-dropdown-compact,
.rc-date-range-inline .p-dropdown {
min-width: 130px !important;
max-width: none !important;
flex: 1 1 130px !important;
}
#chartsLoadingSpinner {
display: flex;
flex-direction: column;
align-items: center;
justify-content: center;
text-align: center;
width: 100%;
min-height: 180px;
padding: 0.75rem 1rem 2.25rem 1rem;
gap: 1rem;
box-sizing: border-box;
}
#chartsLoadingSpinner .rc-loading-text {
font-size: 1rem;
line-height: 1.4;
font-weight: 400;
color: var(--text-primary);
}
#chartsLoadingSpinner .rc-loading-spinner {
font-size: 1.5rem !important;
color: var(--primary-color, #3f51b5);
}
.metric-item-row {
display: flex;
align-items: center;
justify-content: space-between;
flex-wrap: nowrap;
gap: 0.75rem;
min-height: 2.75rem;
padding: 0.5rem 0.75rem;
margin-bottom: 0;
border: 1px solid var(--surface-border, var(--border-color));
border-radius: var(--border-radius, 0.5rem);
background-color: var(--surface-card, var(--bg-primary));
cursor: grab;
user-select: none;
box-shadow: none !important;
transition: background-color 0.15s ease, border-color 0.15s ease;
}
.metric-item-row:hover {
background-color: var(--surface-hover, rgba(0, 0, 0, 0.03));
}
.metric-item-row.dragging { opacity: 0.45; border: 1px dashed var(--primary-color, #3f51b5); }
.metric-item-row.drag-over { border-top: 2px solid var(--primary-color, #3f51b5); }
.metric-item-left { display: flex; align-items: center; gap: 0.75rem; flex: 1 1 280px; min-width: 0; }
.metric-item-row .p-inputswitch { margin-right: 0.25rem; flex-shrink: 0; }
.metric-item-right { display: flex; align-items: center; justify-content: flex-end; flex-wrap: wrap; max-width: 100%; gap: 0.5rem; margin-left: auto; flex-shrink: 0; }
input.p-inputtext.metric-title-input, .metric-title-input {
width: 100% !important;
max-width: 640px !important;
min-width: 180px !important;
flex: 1 1 auto !important;
height: 2.4rem !important;
min-height: 2.4rem !important;
padding: 0.375rem 0.875rem !important;
font-family: var(--font-family, Roboto, Helvetica, Arial, sans-serif) !important;
font-size: 1rem !important;
box-sizing: border-box !important;
}
.rc-metric-filter-bar {
display: flex;
flex-wrap: wrap;
align-items: center;
gap: 0.5rem;
padding: 0.75rem 1rem;
border-radius: var(--border-radius, 0.5rem);
border: 1px solid var(--surface-border, var(--border-color));
background: var(--surface-ground, rgba(128, 128, 128, 0.06));
}
.rc-metric-filter-bar > span {
display: inline-flex;
flex: 0 0 auto;
}
.rc-metric-filter-bar .p-dropdown.rc-pv-dropdown-compact {
height: 2.4rem !important;
min-height: 2.4rem !important;
width: auto !important;
min-width: 160px !important;
max-width: min(380px, 100%) !important;
flex: 0 0 auto !important;
flex-shrink: 0;
}
.rc-metric-filter-bar .p-dropdown.rc-pv-dropdown-compact .p-dropdown-label {
width: auto !important;
flex: 1 1 auto !important;
padding: 0 0.25rem 0 0.875rem !important;
font-size: 1rem !important;
line-height: 1.25 !important;
color: var(--text-color, var(--text-primary)) !important;
}
.rc-metric-filter-bar .p-dropdown.rc-pv-dropdown-compact .p-dropdown-trigger {
width: 2rem !important;
}
.rc-metric-search-wrap {
position: relative;
display: inline-flex;
align-items: center;
min-width: 256px;
max-width: 340px;
flex: 1 1 260px;
}
.rc-metric-search-wrap input:placeholder-shown { padding-right: 0.75rem !important; }
@media (max-width: 920px) {
.rc-metric-filter-bar { flex-wrap: wrap; }
.rc-metric-search-wrap { max-width: 100%; }
}
.rc-metric-search-wrap > i.rc-search-icon {
position: absolute;
left: 0.875rem;
color: var(--text-color-secondary, var(--text-secondary));
font-size: 0.875rem;
pointer-events: none;
z-index: 2;
}
input.p-inputtext.rc-metric-search-input, .rc-metric-search-input {
padding: 0.375rem 2rem 0.375rem 2.25rem !important;
font-family: var(--font-family, Roboto, Helvetica, Arial, sans-serif) !important;
font-size: 1rem !important;
height: 2.4rem !important;
min-height: 2.4rem !important;
border-radius: 1.5rem !important;
width: 100% !important;
box-sizing: border-box !important;
}
.rc-metric-search-clear {
position: absolute;
right: 0.5rem;
background: transparent !important;
border: none !important;
color: var(--text-color-secondary, var(--text-secondary));
cursor: pointer;
padding: 0.25rem;
display: none;
align-items: center;
justify-content: center;
line-height: 1;
font-size: 0.875rem;
}
.rc-metric-search-clear:hover {
color: var(--text-color, var(--text-primary));
}
#resetMetricListBtn {
font-family: var(--font-family, Roboto, Helvetica, Arial, sans-serif) !important;
font-size: 1rem !important;
padding: 0 1rem !important;
height: 2.4rem !important;
min-height: 2.4rem !important;
white-space: nowrap !important;
width: auto !important;
min-width: 0 !important;
margin-left: auto;
}
@media (max-width: 1200px) {
.metric-item-row { flex-wrap: wrap; }
.metric-item-left { flex: 1 1 280px; }
input.p-inputtext.metric-title-input, .metric-title-input { flex: 1 1 180px !important; max-width: 100% !important; }
}
input.metric-color-input {
-webkit-appearance: none;
-moz-appearance: none;
appearance: none;
width: 26px !important;
height: 26px !important;
min-width: 26px !important;
max-width: 26px !important;
border: 1px solid var(--surface-border, #dee2e6) !important;
border-radius: 50% !important;
padding: 0 !important;
margin: 0 2px !important;
cursor: pointer;
background: transparent !important;
flex-shrink: 0;
overflow: hidden;
}
input.metric-color-input::-webkit-color-swatch-wrapper { padding: 0 !important; }
input.metric-color-input::-webkit-color-swatch { border: none !important; border-radius: 50% !important; }
input.metric-color-input::-moz-color-swatch { border: none !important; border-radius: 50% !important; }
.metric-order-tag {
font-size: 0.75rem !important;
font-weight: 600 !important;
color: var(--text-color-secondary, #6c757d) !important;
min-width: 22px;
text-align: right;
}
.drag-handle {
color: var(--text-color-secondary, #6c757d);
font-size: 0.875rem;
line-height: 1;
margin-right: 2px;
cursor: grab;
}
.chart-card-main {
position: relative;
background: var(--surface-card, var(--bg-primary));
border-radius: var(--border-radius, 0.5rem);
padding: 1rem;
margin-bottom: 1rem;
border: 1px solid var(--surface-border, var(--border-color));
box-shadow: none;
min-width: 0;
box-sizing: border-box;
transition: border-color 0.15s ease, opacity 0.15s ease;
}
.chart-card-main.dragging { opacity: 0.45; border: 1px dashed var(--primary-color, #3f51b5); }
.chart-card-main.drag-over { border-top: 2px solid var(--primary-color, #3f51b5); }
.chart-card-drag-handle {
position: absolute;
top: 0.5rem;
left: 0.75rem;
z-index: 10;
color: var(--text-color-secondary, #6c757d);
font-size: 1rem;
line-height: 1;
padding: 0.25rem 0.375rem;
border-radius: 0.375rem;
cursor: grab;
user-select: none;
transition: color 0.15s ease, background-color 0.15s ease;
}
.chart-card-drag-handle:hover {
color: var(--text-color, #212529);
background-color: var(--surface-hover, rgba(0, 0, 0, 0.05));
}
.chart-card-drag-handle:active {
cursor: grabbing;
}
.chart-card-header {
display: flex;
justify-content: center;
align-items: center;
text-align: center;
width: 100%;
min-width: 0;
padding: 0 1.75rem;
box-sizing: border-box;
overflow-wrap: anywhere;
gap: 0.5rem;
margin-bottom: 0.5rem;
font-weight: 600 !important;
font-size: 1rem !important;
color: var(--text-color, #212529) !important;
}
.rc-chart-footer { display: flex; justify-content: space-between; align-items: center; margin-top: 0.5rem; flex-wrap: wrap; gap: 0.5rem; min-width: 0; max-width: 100%; }
.rc-chart-badges { display: flex; gap: 0.5rem; flex-wrap: wrap; margin-left: auto; min-width: 0; max-width: 100%; }
.rc-chart-badges .rc-meta-pill { max-width: 100%; }
.rc-dense-cols .rc-chart-badges .rc-meta-pill { white-space: normal; word-break: break-word; flex-wrap: wrap; height: auto; border-radius: 0.75rem; text-align: center; }
@media (max-width: 640px) { .rc-chart-badges .rc-meta-pill { white-space: normal; word-break: break-word; flex-wrap: wrap; height: auto; border-radius: 0.75rem; text-align: center; } }
.rc-chart-canvas-wrap { position: relative; height: 260px; max-height: 260px; width: 100%; }
.rc-smoothing-help-popup { width: 400px !important; max-width: calc(100vw - 24px) !important; }
        """)
    }
}

String getChildEditorBundleJs() {
    return getCachedChildStaticString("childEditorBundleJs") {
        Map pBoot = resolveParentSharedJsBlocks()
        StringBuilder b = new StringBuilder(32768)
        b.append(pBoot.jsPrelude ?: "")
        b.append("\n")
        b.append(getSubAppJsPrelude())
        b.append("\nwindow._rcMountDeviceChildEditor_${CHILD_STATIC_VERSION} = function(boot) {\n")
        b.append("if (boot && boot.hubTimeZone) window._rcHubTimeZone = boot.hubTimeZone;\n")
        b.append("if (boot && boot.hubTimeFormat) window._rcHubTimeFormat = boot.hubTimeFormat;\n")
        b.append(stripLibraryMarkers("""
var ChildEditorApp = Object.assign({
dataRevision: 1,
suiteTitle: 'Hub Device Grapher',
appTypeName: 'Hub Device Grapher Graph',
chartInstances: {},
loadedDataPoints: [],
metricOrder: [],
metricVisibility: {},
metricColors: {},
metricCustomLabels: {},
userEditedSubAppName: false,
enableZoomPan: false,
enableSyncScrub: true,
currentTheme: 'auto',
currentYScale: 'adjusted',
currentGranularity: '60',
currentSmoothing: 'off',
currentPreset: 'month',
showTitles: 'true',
showStats: 'true',
currentLayout: '1',
currentFromDate: '',
currentToDate: '',
fsHeight: '320px',
_isLoadingFiles: false,
_settingsControlsHydrated: false,
_visibleGraphsHydrated: false,
_urlsHydrated: false,
storageKey: function(key) { return 'rc_device_child_' + this.childId + '_' + key; },
        """))
        b.append(pBoot.dataAndLiveJs ?: "")
        b.append("\n")
        b.append(getSharedChartEndpointConfigJs())
        b.append("\n")
        b.append(getSharedEditorMethodsJs())
        b.append("\n")
        b.append(getDashboardChartJs(false))
        b.append("\n")
        b.append(getSubAppInitJs())
        b.append(stripLibraryMarkers("""
}, boot || {});
window.DashboardApp = ChildEditorApp;
ChildEditorApp.init();
var initLibs = [
'https://cdn.jsdelivr.net/npm/chart.js@4.4.3/dist/chart.umd.min.js'
];
if (ChildEditorApp.enableZoomPan) {
initLibs.push(
'https://cdn.jsdelivr.net/npm/hammerjs@2.0.8/hammer.min.js',
'https://cdn.jsdelivr.net/npm/chartjs-plugin-zoom@2.0.1/dist/chartjs-plugin-zoom.min.js'
);
}
loadScriptChain(initLibs, function() {
ChildEditorApp.applySubAppTheme(ChildEditorApp.currentTheme);
ChildEditorApp.renderAllCharts();
});
};"""))
        b.toString()
    }
}

String renderSubAppPageHtml(Long childId, String childToken, Map cfg) {
    Map boot
    try {
        boot = parent.getSubAppBootstrapData(childId, cfg, !childToken) ?: [:]
    } catch (groovy.lang.MissingMethodException ignored) {
        boot = parent.getSubAppBootstrapData(childId, cfg) ?: [:]
    }
    Map urls = buildViewUrlsForChild(childId, childToken, cfg)
    Map metricOptions = (boot.metricOptions instanceof Map) ? (Map) boot.metricOptions : [:]
    Map metricUnits = (boot.metricUnits instanceof Map) ? (Map) boot.metricUnits : [:]
    Map metricMeta = (boot.metricMeta instanceof Map) ? (Map) boot.metricMeta : [:]
    List fileList = (boot.fileList instanceof List) ? (List) boot.fileList : []
    List availableDates = (boot.availableDates instanceof List) ? (List) boot.availableDates : []
    Map liveMetrics = (boot.liveMetrics instanceof Map) ? (Map) boot.liveMetrics : [:]
    List pendingLines = (boot.pendingLines instanceof List) ? (List) boot.pendingLines : []
    Boolean collectionDisabled = (boot.collectionDisabled == true)
    Boolean rememberChildAccordions = (boot.rememberChildAccordions != false)
    Boolean includeZoom = (cfg?.zoom?.toString() == "true")
    Integer dataRev = (boot.dataRevision ?: 1) as Integer
    String hubTz = (boot.hubTimeZone ?: "UTC").toString()
    String hubTimeFormat = (boot.hubTimeFormat ?: "24").toString()
    String childIdStr = childId.toString()
    String parentIdStr = (boot.parentId ?: "").toString()
    String tokenEnc = URLEncoder.encode((childToken ?: "").toString(), "UTF-8")
    String editorKeyEnc = URLEncoder.encode((state.editorKey ?: "").toString(), "UTF-8")
    String apiUpdatePath = "/apps/api/${childIdStr}/api/updateConfig?access_token=${tokenEnc}&editor_key=${editorKeyEnc}"
    String apiFilePath = "/apps/api/${childIdStr}/api/file?access_token=${tokenEnc}"
    String apiFilesBatchPath = "/apps/api/${childIdStr}/api/filesBatch?access_token=${tokenEnc}"
    String apiLivePath = "/apps/api/${childIdStr}/api/live?access_token=${tokenEnc}"

    String oauthAlert = !childToken ? stripLibraryMarkers("""
<div class="surface-card border-1 surface-border border-round-lg p-3 mb-3 flex align-items-center gap-3">
<div class="flex align-items-center justify-content-center border-circle flex-shrink-0 w-3rem h-3rem p-tag p-tag-warning">
<i class="fa-regular fa-triangle-exclamation text-xl"></i>
</div>
<div class="text-sm text-900 line-height-3">
<strong>OAuth Setup Required on Child App:</strong> Go to <em>Developer Tools &rarr; Apps Code</em>, open <strong>Hub Device Grapher Graph</strong>, click <strong>OAuth</strong> in the top toolbar, enable it, and click <strong>Update</strong>.
</div>
</div>
    """) : ""

    String noDevicesAlert = metricOptions.isEmpty() ? stripLibraryMarkers("""
<div class="surface-card border-1 surface-border border-round-lg p-3 mb-3 flex align-items-center gap-3">
<div class="flex align-items-center justify-content-center border-circle flex-shrink-0 w-3rem h-3rem p-tag p-tag-info">
<i class="fa-regular fa-circle-info text-xl"></i>
</div>
<div class="text-sm text-900 line-height-3">
<strong>No Devices Selected Yet:</strong> Open <strong>Hub Device Grapher</strong> and click <strong>Configure</strong> to actively select desired numeric sensors and binary devices/attributes to record and graph.
</div>
</div>
    """) : ""

    String viewHeaderTitle = (cfg?.label ?: app.label ?: "Graph #${childIdStr}").toString()
    String topNavBarHtml = stripLibraryMarkers("""
        <div class="reliability-center w-full mb-3">
            <div class="surface-card border-1 surface-border border-round-lg p-3 flex flex-wrap align-items-center justify-content-between gap-3">
                <div class="flex align-items-center gap-3 min-w-0">
                    <span class="flex align-items-center justify-content-center border-circle flex-shrink-0 w-3rem h-3rem p-tag p-tag-info" aria-hidden="true"><i class="fa-regular fa-chart-line text-xl"></i></span>
                    <div class="min-w-0">
                        <div id="childViewHeaderTitle" class="text-xl font-bold text-900" style="overflow-wrap:anywhere;">${viewHeaderTitle.replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;')}</div>
                        <div class="text-sm text-600 mt-1">Hub Device Grapher &middot; Graph</div>
                    </div>
                </div>
            </div>
        </div>
    """)

    String initBatchUrl = ""
    String initBatchKey = ""
    if (childToken && !availableDates.isEmpty()) {
        String presetStr = (cfg?.preset ?: "month").toString().trim().toLowerCase()
        String fromVal = ""
        String toVal = ""
        if (presetStr == "custom") {
            String cfgFrom = (cfg?.fromDate ?: "").toString().trim()
            String cfgTo = (cfg?.toDate ?: "").toString().trim()
            fromVal = (cfgFrom && availableDates.contains(cfgFrom)) ? cfgFrom : (availableDates[0] as String)
            toVal = (cfgTo && availableDates.contains(cfgTo)) ? cfgTo : (availableDates[availableDates.size() - 1] as String)
        } else if (presetStr == "all") {
            fromVal = availableDates[0] as String
            toVal = availableDates[availableDates.size() - 1] as String
        } else {
            String latestStr = availableDates[availableDates.size() - 1] as String
            String[] dParts = latestStr.split("-")
            if (dParts.length == 3 && dParts[0].isInteger() && dParts[1].isInteger() && dParts[2].isInteger()) {
                Calendar cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"))
                cal.setLenient(true)
                int yNum = dParts[0] as Integer
                int mNum = dParts[1] as Integer
                int dNum = dParts[2] as Integer
                cal.set(yNum, mNum - 1, dNum, 0, 0, 0)
                cal.set(Calendar.MILLISECOND, 0)
                if (presetStr == "3days") cal.set(Calendar.DAY_OF_MONTH, dNum - 2)
                else if (presetStr == "week") cal.set(Calendar.DAY_OF_MONTH, dNum - 6)
                else if (presetStr == "month") cal.set(Calendar.MONTH, (mNum - 1) - 1)
                else if (presetStr == "year") cal.set(Calendar.YEAR, yNum - 1)
                String fromIso = String.format("%04d-%02d-%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH))
                List filtDates = availableDates.findAll { dIt -> String ds = dIt?.toString() ?: ""; ds >= fromIso && ds <= latestStr }
                fromVal = !filtDates.isEmpty() ? (filtDates[0] as String) : (availableDates[0] as String)
                toVal = latestStr
            }
        }
        if (fromVal && toVal) {
            List<String> selDates = new ArrayList<String>()
            availableDates.each { dIt ->
                String ds = (dIt ?: "").toString()
                if (ds >= fromVal && ds <= toVal) selDates.add(ds)
            }
            if (selDates.size() >= 1 && selDates.size() <= 45) {
                String rawGranStr = (cfg?.granularity ?: "60").toString().trim()
                int initGran = rawGranStr.isInteger() ? (rawGranStr as Integer) : 60
                int reqGran = (initGran >= 5) ? initGran : 1
                String keysCsv = ""
                if (reqGran == 1 && cfg?.metrics instanceof Collection && metricOptions.size() > 0) {
                    List<String> visList = ((Collection) cfg.metrics).collect { it?.toString()?.trim() ?: "" }.findAll { it && metricOptions.containsKey(it) }.unique().sort()
                    if (visList.size() >= 1 && visList.size() <= 25 && metricOptions.size() > visList.size() + 3) {
                        keysCsv = visList.join(",")
                    }
                }
                String datesCsv = selDates.join(",")
                String keysQuery = keysCsv ? "&keys=${URLEncoder.encode(keysCsv, 'UTF-8')}" : ""
                initBatchUrl = "${apiFilesBatchPath}&dates=${URLEncoder.encode(datesCsv, 'UTF-8')}&rev=${dataRev}${reqGran > 1 ? '&granularity=' + reqGran : ''}${keysQuery}"
                initBatchKey = "${datesCsv}|${dataRev}|${reqGran}|${keysCsv}"
            }
        }
    }

    String bootJson = safeInlineJson([
        appId                  : childIdStr,
        childId                : childIdStr,
        parentId               : parentIdStr,
        installCommitted       : (state.installCommitted == true),
        hubTimeZone            : hubTz,
        hubTimeFormat          : hubTimeFormat,
        dataRevision           : dataRev,
        suiteTitle             : "Hub Device Grapher",
        appTypeName            : "Hub Device Grapher Graph",
        serverAppLabel         : (app.label ?: viewHeaderTitle).toString(),
        apiUpdatePath          : apiUpdatePath,
        apiFilePath            : apiFilePath,
        apiFilesBatchPath      : apiFilesBatchPath,
        apiLivePath            : apiLivePath,
        initBatchUrl           : initBatchUrl,
        initBatchKey           : initBatchKey,
        cfg                    : cfg,
        urls                   : urls,
        metricOptions          : metricOptions,
        metricUnits            : metricUnits,
        metricMeta             : metricMeta,
        availableDates         : availableDates,
        fileList               : fileList,
        liveMetrics            : liveMetrics,
        pendingLines           : pendingLines,
        collectionDisabled     : collectionDisabled,
        rememberChildAccordions: rememberChildAccordions
    ])

    String parentStaticVer = (boot.staticVersion ?: "s65").toString()
    String mountFn = "_rcMountDeviceChildEditor_${CHILD_STATIC_VERSION}"

    StringBuilder sb = new StringBuilder(10240)
    sb.append(boot.headLinks ?: "")
    sb.append(getSharedChartPreloadLinks(includeZoom))
    if (childToken) {
        String cssHref = "/apps/api/${childIdStr}/api/asset?k=child_css&v=${CHILD_STATIC_VERSION}_${parentStaticVer}&access_token=${tokenEnc}"
        sb.append("<style class=\"rc-critical-style\">")
        sb.append(boot.criticalCss ?: "")
        sb.append("#chartsLoadingSpinner{display:flex;flex-direction:column;align-items:center;justify-content:center;text-align:center;width:100%;min-height:180px;padding:0.75rem 1rem 2.25rem 1rem;gap:1rem;box-sizing:border-box}</style>")
        sb.append("<link rel=\"stylesheet\" href=\"${cssHref}\">")
    } else {
        sb.append("<style class=\"rc-theme-style\">")
        sb.append(boot.cssBlock ?: "")
        sb.append("\n")
        sb.append(getSubAppCssBlock())
        sb.append("</style>")
    }

    sb.append("<div id=\"rcChildPageRoot\" class=\"w-full\">")
    sb.append(oauthAlert)
    sb.append(noDevicesAlert)
    sb.append(topNavBarHtml)

    // 1. Graph Settings Accordion (Top - always minimized on load)
    sb.append(renderSharedGraphSettingsAccordionHtml())

    // 2. Preview Accordion (Middle - open by default)
    sb.append("""<details id="previewAccordion" class="p-card p-component border-1 surface-border border-round-lg shadow-none mb-3 hubitat-accordion" data-pc-name="card" data-pc-section="root" open><summary><div class="hubitat-summary-left flex align-items-center"><span>Preview</span></div><div class="hubitat-summary-right"><span id="previewAccBadge" class="rc-meta-pill"></span><span id="previewAccordionIcon" class="hubitat-accordion-icon"><i class="fa-regular fa-chevron-down"></i></span></div></summary><div class="rc-accordion-body"><div id="mainChartsContainer"><div id="chartsLoadingSpinner"><div class="rc-loading-text">Please wait, loading graphs ...</div><i class="fa-regular fa-spinner fa-spin rc-loading-spinner" role="status" aria-label="Loading"></i></div></div></div></details>""")

    // 3. Fullscreen and SVG Image URLs Accordion (Bottom - always minimized on load)
    sb.append("""<details id="urlsAccordion" class="p-card p-component border-1 surface-border border-round-lg shadow-none mb-3 hubitat-accordion" data-pc-name="card" data-pc-section="root"><summary><div class="hubitat-summary-left flex align-items-center"><span>Fullscreen and SVG Image URLs</span></div><div class="hubitat-summary-right"><span id="urlsAccBadge" class="rc-meta-pill"></span><span id="urlsAccordionIcon" class="hubitat-accordion-icon"><i class="fa-regular fa-chevron-down"></i></span></div></summary><div class="rc-accordion-body"><div class="rc-urls-fields"><div class="rc-editor-field"><label for="childSvgFull" class="font-semibold pl-1 flex align-items-center"><span>SVG URL (Full Parameters)</span><span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Standalone SVG image URL with all graph and color parameters embedded directly in the query string.</span></span></label><div class="flex align-items-center gap-2 w-full"><input type="text" id="childSvgFull" class="p-inputtext p-component w-full border-round-3xl flex-1" data-pc-name="inputtext" data-pc-section="root" readonly><button type="button" class="p-button p-component reliability-action-button p-button-rounded px-3 white-space-nowrap flex-shrink-0 btn-copy-url" data-target="childSvgFull"><span class="p-button-icon p-button-icon-left fa-regular fa-copy"></span><span class="p-button-label">Copy</span></button></div></div><div class="rc-editor-field"><label for="childSvgCompact" class="font-semibold pl-1 flex align-items-center"><span>Compact SVG URL (App ID #${childIdStr})</span><span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Short SVG image URL that loads this Graph's saved settings automatically by ID. Any changes made above take effect immediately without changing this URL.</span></span></label><div class="flex align-items-center gap-2 w-full"><input type="text" id="childSvgCompact" class="p-inputtext p-component w-full border-round-3xl flex-1" data-pc-name="inputtext" data-pc-section="root" readonly><button type="button" class="p-button p-component reliability-action-button p-button-rounded px-3 white-space-nowrap flex-shrink-0 btn-copy-url" data-target="childSvgCompact"><span class="p-button-icon p-button-icon-left fa-regular fa-copy"></span><span class="p-button-label">Copy</span></button></div></div><div class="rc-editor-field"><label for="childFsFull" class="font-semibold pl-1 flex align-items-center"><span>Fullscreen URL (Full Parameters)</span><span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Interactive Chart.js fullscreen page URL with all parameters embedded in the query string.</span></span></label><div class="flex align-items-center gap-2 w-full"><input type="text" id="childFsFull" class="p-inputtext p-component w-full border-round-3xl flex-1" data-pc-name="inputtext" data-pc-section="root" readonly><button type="button" class="p-button p-component reliability-action-button p-button-rounded px-3 white-space-nowrap flex-shrink-0 btn-copy-url" data-target="childFsFull"><span class="p-button-icon p-button-icon-left fa-regular fa-copy"></span><span class="p-button-label">Copy</span></button></div></div><div class="rc-editor-field"><label for="childFsCompact" class="font-semibold pl-1 flex align-items-center"><span>Fullscreen Compact URL (App ID #${childIdStr})</span><span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Short interactive fullscreen URL tied to App ID #${childIdStr}. Updating settings above automatically updates this view.</span></span></label><div class="flex align-items-center gap-2 w-full"><input type="text" id="childFsCompact" class="p-inputtext p-component w-full border-round-3xl flex-1" data-pc-name="inputtext" data-pc-section="root" readonly><button type="button" class="p-button p-component reliability-action-button p-button-rounded px-3 white-space-nowrap flex-shrink-0 btn-copy-url" data-target="childFsCompact"><span class="p-button-icon p-button-icon-left fa-regular fa-copy"></span><span class="p-button-label">Copy</span></button></div></div></div></div></details>""")
    sb.append("</div>")

    if (childToken) {
        String jsUrl = "/apps/api/${childIdStr}/api/asset?k=editor_js&v=${CHILD_STATIC_VERSION}_${parentStaticVer}&access_token=${tokenEnc}"
        sb.append("""<script>(function(){var b=${bootJson},fn='${mountFn}',u='${jsUrl}';try{var pId=String((b&&b.parentId)||'').trim(),bar=document.getElementById('divAppUISettings'),oldW=document.getElementById('rcBackToParentWrap');if(oldW){try{oldW.remove();}catch(eOw){}}if(pId&&pId!=='0'&&bar){var pUrl='/installedapp/configure/'+encodeURIComponent(pId)+'/mainPage',w=document.createElement('div'),a=document.createElement('a'),ic=document.createElement('i'),ttl='Back to '+((b&&b.suiteTitle)||'Hub Device Grapher'),tEl=document.getElementById('divAppUIAppTitle');w.id='rcBackToParentWrap';w.className='p-2';a.id='rcBackToParentLink';a.href=pUrl;a.title=ttl;a.setAttribute('aria-label',ttl);a.className='no-underline';var goP=function(ev){if(ev&&(ev.ctrlKey||ev.metaKey||ev.shiftKey||ev.altKey||(ev.button!=null&&ev.button!==0)))return;if(ev){ev.preventDefault();ev.stopPropagation();}window.location.href=pUrl;};a.addEventListener('click',goP);a.addEventListener('keydown',function(ev){if(ev&&(ev.key==='Enter'||ev.key===' '))goP(ev);});ic.className='fa-regular fa-arrow-left text-2xl';a.appendChild(ic);w.appendChild(a);if(tEl&&tEl.parentElement===bar)bar.insertBefore(w,tEl.nextSibling);else bar.insertBefore(w,bar.firstChild);}}catch(eB){}try{if(b&&b.initBatchUrl&&!window._rcDeviceDateFileCache){window._rcInitBatchFetch={key:b.initBatchKey,p:fetch(b.initBatchUrl).then(function(r){return(r&&r.ok&&!r.redirected)?r.text():'';}).catch(function(){return '';})};}}catch(ePf){}if(typeof window[fn]==='function'){window[fn](b);return;}var s=document.createElement('script');s.src=u;s.async=false;s.onload=function(){if(typeof window[fn]==='function')window[fn](b);};document.head.appendChild(s);try{if(typeof Chart==='undefined'){var cl=[['https://cdn.jsdelivr.net/npm/chart.js@4.4.3/dist/chart.umd.min.js','sha384-JUh163oCRItcbPme8pYnROHQMC6fNKTBWtRG3I3I0erJkzNgL7uxKlNwcrcFKeqF']];if(b&&b.cfg&&String(b.cfg.zoom)==='true'){cl.push(['https://cdn.jsdelivr.net/npm/hammerjs@2.0.8/hammer.min.js','sha384-Cs3dgUx6+jDxxuqHvVH8Onpyj2LF1gKZurLDlhqzuJmUqVYMJ0THTWpxK5Z086Zm'],['https://cdn.jsdelivr.net/npm/chartjs-plugin-zoom@2.0.1/dist/chartjs-plugin-zoom.min.js','sha384-zPzbVRXfR492Sd5D+HydTYCxxgHAfgVO8KERbLlpeH5unsmbAEXrscGUUqLZG9BM']);}for(var ci=0;ci<cl.length;ci++){(function(cu,cs){if(document.querySelector('script[src="'+cu+'"]'))return;var csEl=document.createElement('script');csEl.src=cu;csEl.async=false;csEl.crossOrigin='anonymous';csEl.integrity=cs;csEl.setAttribute('data-loading','true');csEl.onload=function(){csEl.removeAttribute('data-loading');csEl.setAttribute('data-loaded','true');};csEl.onerror=function(){csEl.removeAttribute('data-loading');};document.head.appendChild(csEl);})(cl[ci][0],cl[ci][1]);}}}catch(eCh){}})();</script>""")
    } else {
        sb.append("<script>(function(){")
        sb.append(getChildEditorBundleJs())
        sb.append("\nwindow['${mountFn}'](${bootJson});})();</script>")
    }

    return sb.toString()
}

String renderSharedGraphSettingsAccordionHtml() {
    return getCachedChildStaticString("sharedGraphSettingsAccordionHtml") {
        stripLibraryMarkers("""
<details id="graphSettingsAccordion" class="p-card p-component border-1 surface-border border-round-lg shadow-none mb-3 hubitat-accordion" data-pc-name="card" data-pc-section="root">
<summary>
<div class="hubitat-summary-left flex align-items-center"><span>Graph Settings</span></div>
<div class="hubitat-summary-right"><span id="graphSettingsAccBadge" class="rc-meta-pill"></span><span id="graphSettingsAccordionIcon" class="hubitat-accordion-icon"><i class="fa-regular fa-chevron-down"></i></span></div>
</summary>
<div class="rc-accordion-body">
<div class="rc-settings-grid">
<div class="rc-settings-left">
<details id="generalSettingsAccordion" class="p-card p-component border-1 surface-border border-round-lg shadow-none hubitat-accordion rc-sub-accordion" data-pc-name="card" data-pc-section="root">
<summary>
<div class="hubitat-summary-left flex align-items-center">
<span>General Settings</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Configure the Graph name, date range, granularity, smoothing, scaling, titles, stats, crosshair (synchronized scrubbing), theme, zoom, columns, and graph height.</span></span>
</div>
<div class="hubitat-summary-right"><span id="generalSettingsAccBadge" class="rc-meta-pill"></span><span id="generalSettingsAccordionIcon" class="hubitat-accordion-icon"><i class="fa-regular fa-chevron-down"></i></span></div>
</summary>
<div class="rc-accordion-body">
<div class="rc-editor-field">
<label for="subAppNameInput" class="font-semibold pl-1 flex align-items-center">
<span>Graph Name</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Name of this Graph in Hub Device Grapher and your Hubitat Apps list. Leave empty or edit as desired.</span></span>
</label>
<input type="text" id="subAppNameInput" class="p-inputtext p-component w-full border-round-3xl" placeholder="e.g. All devices" aria-label="Graph Name" data-pc-name="inputtext" data-pc-section="root">
</div>
<div class="rc-editor-field">
<label for="datePresetSelector" class="font-semibold pl-1 flex align-items-center">
<span>Date Range</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Select which time window of recorded device files to load and display on the graphs.</span></span>
</label>
<select id="datePresetSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="day">Latest Day</option>
<option value="week">Latest Week</option>
<option value="month" selected>Latest Month</option>
<option value="year">Latest Year</option>
<option value="custom">Specific Date Range...</option>
</select>
<div id="customDateRangeGroup" class="rc-date-range-inline" style="display:none;">
<select id="dateFilterFrom" class="p-inputtext p-component border-round-3xl rc-pv-select-compact" data-pc-name="inputtext" data-pc-section="root"></select>
<span class="text-sm text-600 font-semibold">to</span>
<select id="dateFilterTo" class="p-inputtext p-component border-round-3xl rc-pv-select-compact" data-pc-name="inputtext" data-pc-section="root"></select>
</div>
</div>
<div class="rc-editor-field">
<label for="granularitySelector" class="font-semibold pl-1 flex align-items-center">
<span>View Granularity</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Aggregate data points over 5, 15, or 60 minutes to smooth out short spikes and speed up long-range views.</span></span>
</label>
<select id="granularitySelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="1">Raw (1m)</option>
<option value="5">5-Minute Average</option>
<option value="15">15-Minute Average</option>
<option value="60" selected>1-Hour Average</option>
</select>
</div>
<div class="rc-editor-field">
<label for="smoothingSelector" class="font-semibold pl-1 flex align-items-center">
<span>Graph Smoothing</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup rc-smoothing-help-popup"><span class="block mb-1">Smooths the displayed graph line only — stored raw sensor data and Min/Max/Avg stats are never altered:</span><span class="block mb-1"><strong>Off:</strong> Plots exact raw/granular sensor readings with no filtering.</span><span class="block mb-1"><strong>Light:</strong> Removes brief 1–3 min sensor glitches/ticks (~7m median + moving average) while keeping fast real changes.</span><span class="block mb-1"><strong>Medium:</strong> Filters out short drafts, sensor jitter, and step noise (~15m median + weighted average) while keeping heating/cooling curves crisp.</span><span class="block"><strong>High:</strong> Applies a broad ~30–45m median + weighted trend filter for clean long-term multi-day curves.</span></span></span>
</label>
<select id="smoothingSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="off" selected>Off (Raw Data)</option>
<option value="light">Light</option>
<option value="medium">Medium</option>
<option value="high">High</option>
</select>
</div>
<div class="rc-editor-field">
<label for="yScaleSelector" class="font-semibold pl-1 flex align-items-center">
<span>Y-Axis Scaling</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Full Range starts the Y-axis at 0. Adjusted Range zooms the Y-axis to ±10% around the visible min/max values.</span></span>
</label>
<select id="yScaleSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="adjusted" selected>Adjusted Range (±10%)</option>
<option value="full">Full Range</option>
</select>
</div>
<div class="rc-editor-field">
<label for="showTitlesSelector" class="font-semibold pl-1 flex align-items-center">
<span>Graph Titles</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Show or hide the metric title header above each graph card.</span></span>
</label>
<select id="showTitlesSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="false">Hide Titles</option>
<option value="true" selected>Show Titles</option>
</select>
</div>
<div class="rc-editor-field">
<label for="showStatsSelector" class="font-semibold pl-1 flex align-items-center">
<span>Min / Max / Avg Stats</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Show or hide summary badges on each graph card (Max, Min, and Avg on numeric graphs; Active %, Events, and Last state on binary graphs).</span></span>
</label>
<select id="showStatsSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="false">Hide Stats</option>
<option value="true" selected>Show Stats</option>
</select>
</div>
<div class="rc-editor-field">
<label for="syncScrubbingSelector" class="font-semibold pl-1 flex align-items-center">
<span>Crosshair / Synchronized Scrubbing</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">When enabled, hovering over any graph draws a vertical time crosshair and displays synchronized tooltips across all visible graphs at that exact timestamp.</span></span>
</label>
<select id="syncScrubbingSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="false">Disabled</option>
<option value="true" selected>Enabled (Sync All Tooltips &amp; Crosshairs)</option>
</select>
</div>
<div class="rc-editor-field">
<label for="themeSelector" class="font-semibold pl-1 flex align-items-center">
<span>Theme</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Choose Light or Dark mode, or Auto to follow your Hubitat UI2 theme and browser/OS color scheme.</span></span>
</label>
<select id="themeSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="auto" selected>Auto (Follow Hubitat / System)</option>
<option value="dark">Dark</option>
<option value="light">Light</option>
</select>
</div>
<div class="rc-editor-field">
<label for="zoomPanSelector" class="font-semibold pl-1 flex align-items-center">
<span>Graph Zoom &amp; Pan</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Enable mouse-wheel/pinch zooming and click-drag panning along the time axis.</span></span>
</label>
<select id="zoomPanSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="false" selected>Disabled</option>
<option value="true">Enabled</option>
</select>
</div>
<div class="rc-editor-field">
<label for="layoutSelector" class="font-semibold pl-1 flex align-items-center">
<span>Columns</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Choose how many columns (1 to 10) to display per row. Additional selected sensors automatically wrap onto the next row(s).</span></span>
</label>
<select id="layoutSelector" class="p-inputtext p-component w-full border-round-3xl" data-pc-name="inputtext" data-pc-section="root">
<option value="1" selected>1 Column (Stacked)</option>
<option value="2">2 Columns</option>
<option value="3">3 Columns</option>
<option value="4">4 Columns</option>
<option value="5">5 Columns</option>
<option value="6">6 Columns</option>
<option value="7">7 Columns</option>
<option value="8">8 Columns</option>
<option value="9">9 Columns</option>
<option value="10">10 Columns</option>
</select>
</div>
<div class="rc-editor-field">
<label for="fsHeightInput" class="font-semibold pl-1 flex align-items-center">
<span>Graph Height</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Height of each graph in px (min 100px), % or vh (0 to 100% of viewport), rem, or em. Tap or hold Up/Down arrow keys to adjust in 1-unit steps with accelerating speed.</span></span>
</label>
<input type="text" id="fsHeightInput" class="p-inputtext p-component w-full border-round-3xl" value="320px" placeholder="e.g. 320px or 50%" aria-label="Graph Height" data-pc-name="inputtext" data-pc-section="root">
</div>
</div>
</details>
</div>
<div class="rc-settings-right">
<details id="visibleGraphsAccordion" class="p-card p-component border-1 surface-border border-round-lg shadow-none hubitat-accordion rc-sub-accordion" data-pc-name="card" data-pc-section="root">
<summary>
<div class="hubitat-summary-left flex align-items-center">
<span>Visible Graphs and Display Order</span>
<span class="rc-help-trigger" tabindex="0"><i class="fa-regular fa-circle-question"></i><span class="rc-help-popup">Toggle devices/sensors to show them, drag rows (or drag the grip handle in the upper-left corner of any graph in Preview) to reorder, edit the text box to rename a graph, or click the color swatch to customize its line color.</span></span>
</div>
<div class="hubitat-summary-right"><span id="visibleGraphsAccBadge" class="rc-meta-pill"></span><span id="visibleGraphsAccordionIcon" class="hubitat-accordion-icon"><i class="fa-regular fa-chevron-down"></i></span></div>
</summary>
<div class="rc-accordion-body">
<div id="metricFilterToolbar" class="rc-metric-filter-bar">
<span id="metricTypeFilterMount"></span>
<span id="metricRoomFilterMount"></span>
<select id="metricSortSelector" class="p-inputtext p-component border-round-3xl rc-pv-select-compact" aria-label="Sort devices and sensors" data-pc-name="inputtext" data-pc-section="root">
<option value="custom" selected>Sort: Custom</option>
<option value="name">Sort: Name</option>
<option value="room">Sort: Room</option>
<option value="type">Sort: Type</option>
</select>
<div class="rc-metric-search-wrap">
<i class="fa-regular fa-magnifying-glass rc-search-icon" aria-hidden="true"></i>
<input type="text" id="metricFilterInput" class="p-inputtext p-component border-round-3xl rc-metric-search-input" placeholder="Filter by type, name, or room..." aria-label="Filter by type, device or sensor name, or room" data-pc-name="inputtext" data-pc-section="root">
<button type="button" id="metricFilterClearBtn" class="rc-metric-search-clear" title="Clear filter" aria-label="Clear filter"><i class="fa-regular fa-xmark"></i></button>
</div>
<button type="button" id="resetMetricListBtn" class="p-button p-component reliability-action-button p-button-rounded white-space-nowrap flex-shrink-0" title="Reset all graph names, colors, order, and selection to defaults"><span class="p-button-icon p-button-icon-left fa-regular fa-rotate-left"></span><span class="p-button-label">Reset to Default</span></button>
</div>
<div id="metricOrderList" class="flex flex-column gap-2"></div>
</div>
</details>
</div>
</div>
</div>
</details>
        """)
    }
}

String getSharedEditorMethodsJs() {
    return getCachedChildStaticString("sharedEditorMethodsJs") {
        stripLibraryMarkers("""
getSuggestedSubAppName: function() {
var self = this;
return (self.cfg && self.cfg.viewNumber) ? ('Graph #' + self.cfg.viewNumber) : (self.childId ? ('Graph #' + self.childId) : 'Graph');
},
updateSuggestedSubAppName: function(forceReset) {
var self = this;
var nameInput = document.getElementById('subAppNameInput');
if (!nameInput) return;
if (forceReset && !self.userEditedSubAppName) {
nameInput.value = self.getSuggestedSubAppName();
} else if (!self.userEditedSubAppName && nameInput.value.trim() === '') {
nameInput.value = self.getSuggestedSubAppName();
}
var hdrTitleEl = document.getElementById('childViewHeaderTitle');
var resolvedTitle = nameInput.value.trim() || (self.cfg && self.cfg.label ? String(self.cfg.label).trim() : '') || self.getSuggestedSubAppName();
if (hdrTitleEl && resolvedTitle !== '') hdrTitleEl.textContent = resolvedTitle;
},
updateChildAccordionBadges: function() {
var self = this;
var allKeys = self.metricOptions ? Object.keys(self.metricOptions) : [];
var totalCnt = allKeys.length;
var visCnt = 0;
for (var i = 0; i < totalCnt; i++) {
if (self.metricVisibility && self.metricVisibility[allKeys[i]]) visCnt++;
}
var pKey = String(self.currentPreset || 'month').toLowerCase();
var fromD = String(self.currentFromDate || '').trim();
var toD = String(self.currentToDate || '').trim();
var presetMap = { day: 'Latest Day', '3days': 'Latest 3 Days', week: 'Latest Week', month: 'Latest Month', year: 'Latest Year', all: 'All Dates' };
var presetLbl = (pKey === 'custom')
? ((fromD && toD) ? (fromD === toD ? fromD : (fromD + ' \u2013 ' + toD)) : 'Custom Range')
: (presetMap[pKey] || 'Latest Month');
var gKey = String(self.currentGranularity || '60');
var granMap = { '1': 'Raw (1m)', '5': '5m Avg', '15': '15m Avg', '60': '1h Avg' };
var granLbl = granMap[gKey] || (gKey + 'm');
var smKey = String(self.currentSmoothing || 'off').toLowerCase();
var smMap = { off: 'Off', light: 'Light', medium: 'Medium', high: 'High' };
var smoothLbl = smMap[smKey] || 'Off';
var yLbl = (String(self.currentYScale || 'adjusted').toLowerCase() === 'full') ? 'Full' : 'Adjusted';
var colsNum = self.sanitizeCols ? self.sanitizeCols(self.currentLayout || '1') : (parseInt(self.currentLayout || '1', 10) || 1);
var colsLbl = (colsNum === 1) ? '1 Column' : (colsNum + ' Columns');
var dateSpan = (fromD && toD) ? (fromD === toD ? fromD : (fromD + ' \u2013 ' + toD)) : ((self.availableDates && self.availableDates.length > 0) ? presetLbl : '');
var gsBadge = document.getElementById('graphSettingsAccBadge');
if (gsBadge) gsBadge.textContent = presetLbl + ' \u00b7 ' + granLbl + ' \u00b7 ' + visCnt + ' / ' + totalCnt + ' ' + (totalCnt === 1 ? 'graph' : 'graphs');
var genBadge = document.getElementById('generalSettingsAccBadge');
if (genBadge) genBadge.textContent = presetLbl + ' \u00b7 ' + granLbl + ' \u00b7 Smooth: ' + smoothLbl + ' \u00b7 Y-Axis: ' + yLbl + ' \u00b7 ' + colsLbl;
var vgBadge = document.getElementById('visibleGraphsAccBadge');
if (vgBadge) vgBadge.textContent = visCnt + ' / ' + totalCnt + ' visible';
var prevBadge = document.getElementById('previewAccBadge');
if (prevBadge) prevBadge.textContent = (visCnt === 0) ? 'No graphs selected' : (visCnt + (visCnt === 1 ? ' graph' : ' graphs') + (dateSpan ? (' \u00b7 ' + dateSpan) : ''));
var uBadge = document.getElementById('urlsAccBadge');
if (uBadge) uBadge.textContent = (self.urls && self.urls.compactSvgUrl) ? ('4 URLs Ready \u00b7 App #' + self.childId) : 'OAuth Required';
},
syncHostPageTitleAndHeader: function() {
var self = this;
if (self._pageUnloading || self._syncingHostHeader) return;
if (window.frameElement && !window.frameElement.isConnected) return;
self._syncingHostHeader = true;
try {
var suiteTitle = self.suiteTitle || 'Hub Device Grapher';
var candidates = [];
function addCandidate(s) {
var t = String(s || '').trim();
if (t && t !== suiteTitle && candidates.indexOf(t) === -1) candidates.push(t);
}
addCandidate(self.serverAppLabel);
addCandidate(self.appTypeName);
if (self.cfg && self.cfg.label) addCandidate(self.cfg.label);
var nameInput = document.getElementById('subAppNameInput');
if (nameInput && nameInput.value) addCandidate(nameInput.value);
if (Array.isArray(self._knownChildLabels)) {
for (var hi = 0; hi < self._knownChildLabels.length; hi++) addCandidate(self._knownChildLabels[hi]);
}
self._knownChildLabels = candidates.slice();
var docs = [document];
try {
if (window.parent && window.parent !== window && window.parent.document) {
docs.push(window.parent.document);
}
} catch (eCross) {}
docs.forEach(function(doc) {
if (!doc) return;
try {
var curTitle = String(doc.title || '').trim();
var replacedTitle = false;
for (var ci = 0; ci < candidates.length; ci++) {
var cand = candidates[ci];
if (curTitle === cand) {
doc.title = suiteTitle;
replacedTitle = true;
break;
} else if (curTitle.indexOf(cand) !== -1) {
doc.title = curTitle.split(cand).join(suiteTitle);
replacedTitle = true;
break;
}
}
if (!replacedTitle && (!curTitle || doc === document)) {
doc.title = suiteTitle;
}
} catch (eTitle) {}
if (!doc.body || !doc.createTreeWalker) return;
try {
var walker = doc.createTreeWalker(doc.body, 4, null, false);
var toUpdate = [];
var node;
while ((node = walker.nextNode())) {
var p = node.parentElement;
if (!p) continue;
var tag = p.tagName ? p.tagName.toUpperCase() : '';
if (tag === 'SCRIPT' || tag === 'STYLE' || tag === 'NOSCRIPT' || tag === 'TEXTAREA' || tag === 'OPTION' || tag === 'SELECT' || tag === 'INPUT' || tag === 'BUTTON') continue;
if (p.closest && p.closest('#rcChildPageRoot, .reliability-center, .p-dropdown-panel, .rc-modal-overlay, aside, .layout-sidebar, .p-sidebar, .mdl-layout__drawer')) continue;
if (p.closest) {
var anchor = p.closest('a');
if (anchor) {
var href = String(anchor.getAttribute('href') || '');
var inBreadcrumb = Boolean(anchor.closest('.p-breadcrumb, .breadcrumb, [aria-label*="breadcrumb" i]'));
if (!inBreadcrumb && href.indexOf('installedapp') === -1) continue;
if (href === '/installedapp/list' || href.indexOf('/installedapp/list?') === 0 || href === '/') continue;
}
}
var rawVal = node.nodeValue || '';
var trimmed = rawVal.trim();
if (!trimmed || trimmed === suiteTitle) continue;
for (var k = 0; k < candidates.length; k++) {
if (trimmed === candidates[k]) {
toUpdate.push({ node: node, raw: rawVal });
break;
}
}
}
for (var u = 0; u < toUpdate.length; u++) {
var item = toUpdate[u];
var leadMatch = item.raw.match(/^\\s*/);
var trailMatch = item.raw.match(/\\s*\$/);
var nextVal = (leadMatch ? leadMatch[0] : '') + suiteTitle + (trailMatch ? trailMatch[0] : '');
if (item.node.nodeValue !== nextVal) {
item.node.nodeValue = nextVal;
}
}
} catch (eWalk) {}
try {
var pId = String(self.parentId || '').trim();
var settingsBar = doc.getElementById('divAppUISettings');
if (pId && pId !== '0' && settingsBar && !doc.getElementById('rcBackToParentWrap')) {
var parentMainUrl = '/installedapp/configure/' + encodeURIComponent(pId) + '/mainPage';
var backTitle = 'Back to ' + suiteTitle;
var wrap = doc.createElement('div');
wrap.id = 'rcBackToParentWrap';
wrap.className = 'p-2';
var link = doc.createElement('a');
link.id = 'rcBackToParentLink';
link.href = parentMainUrl;
link.title = backTitle;
link.setAttribute('aria-label', backTitle);
link.className = 'no-underline';
var goParent = function(ev) {
if (ev && (ev.ctrlKey || ev.metaKey || ev.shiftKey || ev.altKey || (ev.button != null && ev.button !== 0))) return;
if (ev) { ev.preventDefault(); ev.stopPropagation(); }
window.location.href = parentMainUrl;
};
link.addEventListener('click', goParent);
link.addEventListener('keydown', function(ev) {
if (ev && (ev.key === 'Enter' || ev.key === ' ')) goParent(ev);
});
var icon = doc.createElement('i');
icon.className = 'fa-regular fa-arrow-left text-2xl';
link.appendChild(icon);
wrap.appendChild(link);
var titleEl = doc.getElementById('divAppUIAppTitle');
if (titleEl && titleEl.parentElement === settingsBar) {
settingsBar.insertBefore(wrap, titleEl.nextSibling);
} else {
var firstIcon = settingsBar.querySelector('a[href*="/installedapp/status/"], #divExpandAppUI, a[href*="/logs"]');
var refWrap = firstIcon ? (firstIcon.parentElement === settingsBar ? firstIcon : firstIcon.parentElement) : settingsBar.firstChild;
settingsBar.insertBefore(wrap, refWrap);
}
}
} catch (eBack) {}
});
} finally {
self._syncingHostHeader = false;
}
},
setupHostHeaderObserver: function() {
var self = this;
self.syncHostPageTitleAndHeader();
setTimeout(function() { self.syncHostPageTitleAndHeader(); }, 50);
setTimeout(function() { self.syncHostPageTitleAndHeader(); }, 200);
setTimeout(function() { self.syncHostPageTitleAndHeader(); }, 600);
if (typeof MutationObserver === 'undefined') return;
if (window._rcDeviceHostObsCleanup) window._rcDeviceHostObsCleanup();
var observers = [];
var rafScheduled = false;
function onMutate() {
if (self._pageUnloading || self._syncingHostHeader || rafScheduled) return;
if (!document.getElementById('rcChildPageRoot') || (window.frameElement && !window.frameElement.isConnected)) {
cleanupObservers();
if (window._rcDeviceChildSpaCleanup) window._rcDeviceChildSpaCleanup();
if (window._rcDeviceParentSpaCleanup) window._rcDeviceParentSpaCleanup();
if (window._rcDeviceConfigSpaCleanup) window._rcDeviceConfigSpaCleanup();
return;
}
rafScheduled = true;
requestAnimationFrame(function() {
rafScheduled = false;
if (!document.getElementById('rcChildPageRoot')) {
cleanupObservers();
if (window._rcDeviceChildSpaCleanup) window._rcDeviceChildSpaCleanup();
if (window._rcDeviceParentSpaCleanup) window._rcDeviceParentSpaCleanup();
if (window._rcDeviceConfigSpaCleanup) window._rcDeviceConfigSpaCleanup();
return;
}
self.syncHostPageTitleAndHeader();
});
}
function attachDocObserver(doc) {
if (!doc || !doc.documentElement) return;
try {
var obs = new MutationObserver(onMutate);
obs.observe(doc.documentElement, { childList: true, characterData: true, subtree: true });
observers.push(obs);
} catch (eObs) {}
}
function cleanupObservers() {
self._pageUnloading = true;
while (observers.length > 0) {
try { observers.pop().disconnect(); } catch (eDisc) {}
}
window.removeEventListener('pagehide', cleanupObservers);
window.removeEventListener('beforeunload', cleanupObservers);
}
window._rcDeviceHostObsCleanup = cleanupObservers;
attachDocObserver(document);
try {
if (window.parent && window.parent !== window && window.parent.document) {
attachDocObserver(window.parent.document);
}
} catch (eParentObs) {}
window.addEventListener('pagehide', cleanupObservers);
window.addEventListener('beforeunload', cleanupObservers);
},
buildViewConfigPayload: function() {
var self = this;
var active = self.metricOrder.filter(function(k) { return self.metricVisibility[k]; });
var hydrated = Boolean(self._settingsControlsHydrated);
var nameInput = hydrated ? document.getElementById('subAppNameInput') : null;
var savedLbl = (self.cfg && self.cfg.label && String(self.cfg.label).trim() !== '') ? String(self.cfg.label).trim() : '';
var chosenLabel = (nameInput && nameInput.value.trim() !== '') ? nameInput.value.trim() : (savedLbl || self.getSuggestedSubAppName());
var valOf = function(id, fallback) {
if (!hydrated) return fallback;
var el = document.getElementById(id);
return (el && el.value !== undefined) ? el.value : fallback;
};
return {
label: chosenLabel,
metrics: active,
metricOrder: self.metricOrder,
preset: valOf('datePresetSelector', self.currentPreset || 'month'),
fromDate: valOf('dateFilterFrom', self.currentFromDate || ''),
toDate: valOf('dateFilterTo', self.currentToDate || ''),
granularity: valOf('granularitySelector', self.currentGranularity || '60'),
smoothing: valOf('smoothingSelector', self.currentSmoothing || 'off'),
yScale: valOf('yScaleSelector', self.currentYScale || 'adjusted'),
showTitles: valOf('showTitlesSelector', self.showTitles || 'true'),
showStats: valOf('showStatsSelector', self.showStats || 'true'),
syncScrub: valOf('syncScrubbingSelector', self.enableSyncScrub !== false ? 'true' : 'false'),
theme: valOf('themeSelector', self.currentTheme || 'auto'),
zoom: valOf('zoomPanSelector', self.enableZoomPan ? 'true' : 'false'),
cols: valOf('layoutSelector', self.currentLayout || '1'),
height: self.sanitizeHeight(valOf('fsHeightInput', self.fsHeight || '320px') || '320px'),
colors: self.metricColors || {},
labels: self.metricCustomLabels || {}
};
},
getMetricMetaInfo: function(k) {
var raw = (this.metricMeta && this.metricMeta[k]) ? this.metricMeta[k] : null;
var defLbl = String((this.metricOptions && this.metricOptions[k]) || k);
var fallbackName = defLbl;
var fallbackType = this.getDeviceAttrFromKey ? this.getDeviceAttrFromKey(k) : '';
var dashIdx = defLbl.lastIndexOf(' - ');
if (dashIdx > 0) {
fallbackName = defLbl.substring(0, dashIdx).trim();
fallbackType = defLbl.substring(dashIdx + 3).replace(/\\s*\\([^)]+\\)\\s*\$/, '').trim();
}
var devName = String((raw && raw.name) || fallbackName || k).trim();
var typeLbl = String((raw && raw.type) || fallbackType || 'Device').trim();
var typeTitle = String((raw && raw.typeTitle) || typeLbl).trim();
var roomRaw = String((raw && raw.room) || '').trim();
var roomLbl = roomRaw || 'No Room';
return {
name: devName,
type: typeLbl,
typeTitle: typeTitle,
room: roomLbl,
isUnassignedRoom: !roomRaw
};
},
getSortedMetricKeysForMode: function(mode) {
var self = this;
var base = (self.metricOrder || []).slice();
base.sort(function(ka, kb) {
var ma = self.getMetricMetaInfo(ka);
var mb = self.getMetricMetaInfo(kb);
var na = (self.metricCustomLabels && self.metricCustomLabels[ka] && self.metricCustomLabels[ka].trim()) ? self.metricCustomLabels[ka].trim() : ma.name;
var nb = (self.metricCustomLabels && self.metricCustomLabels[kb] && self.metricCustomLabels[kb].trim()) ? self.metricCustomLabels[kb].trim() : mb.name;
var cmp = 0;
if (mode === 'type') {
cmp = natCmp(ma.type, mb.type);
if (cmp === 0) cmp = natCmp(na, nb);
if (cmp === 0) cmp = natCmp(ma.room, mb.room);
} else if (mode === 'room') {
cmp = natCmp(ma.room, mb.room);
if (cmp === 0) cmp = natCmp(na, nb);
if (cmp === 0) cmp = natCmp(ma.type, mb.type);
} else {
cmp = natCmp(na, nb);
if (cmp === 0) cmp = natCmp(ma.type, mb.type);
if (cmp === 0) cmp = natCmp(ma.room, mb.room);
}
return cmp !== 0 ? cmp : natCmp(ka, kb);
});
return base;
},
detectCurrentMetricSortMode: function() {
var self = this;
var cur = self.metricOrder || [];
if (cur.length <= 1) return 'type';
var modes = ['type', 'name', 'room'];
for (var m = 0; m < modes.length; m++) {
var cand = self.getSortedMetricKeysForMode(modes[m]);
var same = (cand.length === cur.length);
for (var i = 0; same && i < cur.length; i++) {
if (cand[i] !== cur[i]) same = false;
}
if (same) return modes[m];
}
return 'custom';
},
syncMetricSortDropdown: function(explicitMode) {
var self = this;
var sortSel = document.getElementById('metricSortSelector');
if (!sortSel) return;
var targetMode = explicitMode || self.detectCurrentMetricSortMode();
if (sortSel.value !== targetMode) {
sortSel.value = targetMode;
}
},
ensureMetricFilterControls: function() {
var self = this;
var typeMount = document.getElementById('metricTypeFilterMount');
var roomMount = document.getElementById('metricRoomFilterMount');
var filterInp = document.getElementById('metricFilterInput');
var clearBtn = document.getElementById('metricFilterClearBtn');
var sortSel = document.getElementById('metricSortSelector');
if (typeMount && !self._metricTypeMultiSelect && window.createPrimeMultiSelectDropdown) {
self._metricTypeMultiSelect = window.createPrimeMultiSelectDropdown({
allLabel: 'All Types',
emptyLabel: '0 Types',
unitPlural: 'Types',
ariaLabel: 'Filter by device and sensor type',
onChange: function() { self.renderMetricOrderList(); }
});
typeMount.innerHTML = '';
typeMount.appendChild(self._metricTypeMultiSelect.el);
}
if (roomMount && !self._metricRoomMultiSelect && window.createPrimeMultiSelectDropdown) {
self._metricRoomMultiSelect = window.createPrimeMultiSelectDropdown({
allLabel: 'All Rooms',
emptyLabel: '0 Rooms',
unitPlural: 'Rooms',
ariaLabel: 'Filter by room',
onChange: function() { self.renderMetricOrderList(); }
});
roomMount.innerHTML = '';
roomMount.appendChild(self._metricRoomMultiSelect.el);
}
var typeSet = {};
var roomSet = {};
(self.metricOrder || []).forEach(function(k) {
var m = self.getMetricMetaInfo(k);
if (m.type) typeSet[m.type] = true;
if (m.room) roomSet[m.room] = true;
});
if (self._metricTypeMultiSelect) self._metricTypeMultiSelect.setOptions(Object.keys(typeSet));
if (self._metricRoomMultiSelect) self._metricRoomMultiSelect.setOptions(Object.keys(roomSet));
if (filterInp && !filterInp._rcFilterBound) {
filterInp._rcFilterBound = true;
filterInp.addEventListener('input', function() {
if (clearBtn) clearBtn.style.display = String(filterInp.value || '').trim() ? 'inline-flex' : 'none';
self.renderMetricOrderList();
});
}
if (clearBtn && !clearBtn._rcClearBound) {
clearBtn._rcClearBound = true;
clearBtn.addEventListener('click', function(e) {
e.preventDefault();
e.stopPropagation();
if (filterInp) filterInp.value = '';
clearBtn.style.display = 'none';
self.renderMetricOrderList();
if (filterInp) filterInp.focus();
});
}
if (sortSel && !sortSel._rcSortBound) {
sortSel._rcSortBound = true;
self.syncMetricSortDropdown();
if (window.initHubitatPrimeDropdowns) window.initHubitatPrimeDropdowns(sortSel.parentElement || document);
sortSel.addEventListener('change', function() {
var chosen = String(sortSel.value || 'custom');
if (chosen === 'type' || chosen === 'name' || chosen === 'room') {
self.metricOrder = self.getSortedMetricKeysForMode(chosen);
self.renderMetricOrderList();
self.syncMetricSortDropdown(chosen);""" + "\n" + """self.updateSuggestedSubAppName(false);
if (self.renderAllCharts) self.renderAllCharts();
if (self.onConfigChanged) self.onConfigChanged(true);
}
});
}
},
doesMetricRowMatchFilter: function(k) {
var self = this;
var meta = self.getMetricMetaInfo(k);
if (self._metricTypeMultiSelect && !self._metricTypeMultiSelect.isAllowed(meta.type)) return false;
if (self._metricRoomMultiSelect && !self._metricRoomMultiSelect.isAllowed(meta.room)) return false;
var filterInp = document.getElementById('metricFilterInput');
var q = filterInp ? String(filterInp.value || '').trim().toLowerCase() : '';
if (!q) return true;
var defTitle = String((self.metricOptions && self.metricOptions[k]) || '').toLowerCase();
var custTitle = String((self.metricCustomLabels && self.metricCustomLabels[k]) || '').toLowerCase();
return (meta.type.toLowerCase().indexOf(q) !== -1) ||
(meta.typeTitle.toLowerCase().indexOf(q) !== -1) ||
(meta.name.toLowerCase().indexOf(q) !== -1) ||
(meta.room.toLowerCase().indexOf(q) !== -1) ||
(defTitle.indexOf(q) !== -1) ||
(custTitle.indexOf(q) !== -1);
},
renderMetricOrderList: function() {
var self = this;
var listEl = document.getElementById('metricOrderList');
if (!listEl) return;
self.ensureMetricFilterControls();
var toolbarEl = document.getElementById('metricFilterToolbar');
if (!self.metricOrder || self.metricOrder.length === 0) {
if (toolbarEl) toolbarEl.style.display = 'none';
listEl.innerHTML = '<div class="surface-ground border-1 surface-border border-round-lg p-3 text-center text-600 text-sm">No devices configured yet in Hub Device Grapher.</div>';
return;
}
if (toolbarEl) toolbarEl.style.display = 'flex';
var html = '';
var visibleCount = 0;
self.metricOrder.forEach(function(k, idx) {
if (!self.doesMetricRowMatchFilter(k)) return;
visibleCount++;
var isChecked = Boolean(self.metricVisibility[k]);
var checked = isChecked ? 'checked' : '';
var defaultTitle = self.metricOptions[k] || k;
var currentTitle = (self.metricCustomLabels && self.metricCustomLabels[k] !== undefined && self.metricCustomLabels[k].trim() !== '') ? self.metricCustomLabels[k] : defaultTitle;
var currentColor = self.sanitizeHexColor(self.metricColors && self.metricColors[k], self.getDefaultColor(k));
var iconClass = self.getDefaultIcon(k);
var meta = self.getMetricMetaInfo(k);
var safeTitle = escapeHtml(currentTitle);
var safeDefaultTitle = escapeHtml(defaultTitle);
var safeType = escapeHtml(meta.type);
var safeRoom = escapeHtml(meta.room);
var switchHtml = '<div class="p-inputswitch p-component p-inputswitch-fixed-width' + (isChecked ? ' p-highlight' : '') + '" data-pc-name="inputswitch" data-pc-section="root" data-p-highlight="' + (isChecked ? 'true' : 'false') + '" data-p-disabled="false" style="position: relative;">' +
'<input type="checkbox" role="switch" class="p-inputswitch-input" id="chk_' + k + '" data-metric="' + k + '" aria-checked="' + (isChecked ? 'true' : 'false') + '" data-pc-section="input" ' + checked + '>' +
'<span class="p-inputswitch-slider" data-pc-section="slider"></span>' +
'</div>';
var colorInput = '<input type="color" class="metric-color-input" data-metric="' + k + '" value="' + currentColor + '" title="Click to choose graph color">';
var titleInput = '<input type="text" class="p-inputtext p-component border-round-3xl metric-title-input" data-pc-name="inputtext" data-pc-section="root" data-metric="' + k + '" value="' + safeTitle + '" placeholder="' + safeDefaultTitle + '" aria-label="Edit graph name" title="Edit graph name">';
var typeBadge = '<span class="rc-meta-pill rc-meta-type" title="Type: ' + safeType + '"><span>' + safeType + '</span></span>';
var roomBadge = '<span class="rc-meta-pill rc-meta-room' + (meta.isUnassignedRoom ? ' is-unassigned' : '') + '" title="Room: ' + safeRoom + '">' + (meta.isUnassignedRoom ? '' : '<i class="fa-regular fa-bed-front" aria-hidden="true"></i>') + '<span>' + safeRoom + '</span></span>';
html += '<div class="metric-item-row" draggable="true" data-metric="' + k + '" data-index="' + idx + '">' +
'<div class="metric-item-left">' +
'<span class="drag-handle"><i class="fa-regular fa-grip-dots-vertical" aria-hidden="true"></i></span>' +
switchHtml +
'<i class="fa-regular ' + iconClass + ' text-600 fa-fw flex-shrink-0"></i>' +
titleInput +
'</div>' +
'<div class="metric-item-right">' +
typeBadge +
roomBadge +
colorInput +
'<span class="metric-order-tag">#' + (idx + 1) + '</span>' +
'</div>' +
'</div>';
});
if (visibleCount === 0) {
listEl.innerHTML = '<div class="surface-ground border-1 surface-border border-round-lg p-3 text-center text-600 text-sm">No devices or sensors match the active filter.</div>';
} else {
listEl.innerHTML = html;
}
if (window.initHubitatPrimeSwitches) window.initHubitatPrimeSwitches(listEl);
listEl.querySelectorAll('input[type="checkbox"]').forEach(function(chk) {
chk.addEventListener('change', function(e) {
e.preventDefault();
e.stopPropagation();
var m = chk.getAttribute('data-metric');
self.metricVisibility[m] = chk.checked;
self.updateSuggestedSubAppName(false);
if (self.renderAllCharts) self.renderAllCharts();
if (self.onConfigChanged) self.onConfigChanged(true);
});
});
listEl.querySelectorAll('.metric-color-input').forEach(function(inp) {
inp.addEventListener('input', function() {
var m = inp.getAttribute('data-metric');
self.metricColors[m] = self.sanitizeHexColor(inp.value, self.getDefaultColor(m));
if (self.renderAllCharts) self.renderAllCharts();
if (self.onConfigChanged) self.onConfigChanged(false);
});
inp.addEventListener('change', function() {
if (self.onConfigChanged) self.onConfigChanged(true);
});
});
listEl.querySelectorAll('.metric-title-input').forEach(function(inp) {
inp.addEventListener('input', function() {
var m = inp.getAttribute('data-metric');
var val = inp.value.trim();
if (val === '' || val === (self.metricOptions[m] || m)) {
delete self.metricCustomLabels[m];
} else {
self.metricCustomLabels[m] = inp.value;
}
self.updateSuggestedSubAppName(false);
if (self.renderAllCharts) self.renderAllCharts();
if (self.onConfigChanged) self.onConfigChanged(false);
});
inp.addEventListener('change', function() {
if (self.onConfigChanged) self.onConfigChanged(true);
});
});
var resetBtn = document.getElementById('resetMetricListBtn');
if (resetBtn && !resetBtn._hasListener) {
resetBtn._hasListener = true;
resetBtn.addEventListener('click', function(e) {
e.preventDefault();
e.stopPropagation();
self.metricColors = {};
self.metricCustomLabels = {};
self.metricOrder = Object.keys(self.metricOptions);
self.metricVisibility = {};
self.metricOrder.forEach(function(k) {
self.metricVisibility[k] = false;
});
if (self._metricTypeMultiSelect) self._metricTypeMultiSelect.resetAll();
if (self._metricRoomMultiSelect) self._metricRoomMultiSelect.resetAll();
var fInp = document.getElementById('metricFilterInput');
var fClr = document.getElementById('metricFilterClearBtn');
if (fInp) fInp.value = '';
if (fClr) fClr.style.display = 'none';
self.renderMetricOrderList();
self.syncMetricSortDropdown();
self.updateSuggestedSubAppName(false);
if (self.renderAllCharts) self.renderAllCharts();
if (self.onConfigChanged) self.onConfigChanged(true);
});
}
var rows = listEl.querySelectorAll('.metric-item-row');
rows.forEach(function(row) {
row.addEventListener('dragstart', function(e) {
if (e.target && e.target.tagName && (e.target.tagName.toUpperCase() === 'INPUT')) {
e.preventDefault();
return;
}
self._draggedRowMetric = row.getAttribute('data-metric');
row.classList.add('dragging');
e.dataTransfer.effectAllowed = 'move';
try { e.dataTransfer.setData('text/plain', self._draggedRowMetric || ''); } catch (err) {}
});
row.addEventListener('dragend', function(e) {
if (e) { e.preventDefault(); e.stopPropagation(); }
row.classList.remove('dragging');
rows.forEach(function(r) { r.classList.remove('drag-over'); });
self._draggedRowMetric = null;
});
row.addEventListener('dragover', function(e) {
if (!self._draggedRowMetric) return;
e.preventDefault();
e.dataTransfer.dropEffect = 'move';
if (row.getAttribute('data-metric') !== self._draggedRowMetric) {
row.classList.add('drag-over');
}
});
row.addEventListener('dragleave', function(e) {
if (e) { e.preventDefault(); e.stopPropagation(); }
row.classList.remove('drag-over');
});
row.addEventListener('drop', function(e) {
if (!self._draggedRowMetric) return;
e.preventDefault();
e.stopPropagation();
row.classList.remove('drag-over');
var srcMetric = self._draggedRowMetric;
var tgtMetric = row.getAttribute('data-metric');
self._draggedRowMetric = null;
if (!srcMetric || !tgtMetric || srcMetric === tgtMetric) return;
var srcIdx = self.metricOrder.indexOf(srcMetric);
var tgtIdx = self.metricOrder.indexOf(tgtMetric);
if (srcIdx !== -1 && tgtIdx !== -1 && srcIdx !== tgtIdx) {
var item = self.metricOrder.splice(srcIdx, 1)[0];
self.metricOrder.splice(tgtIdx, 0, item);
self.syncMetricSortDropdown('custom');
self.renderMetricOrderList();
self.updateSuggestedSubAppName(false);
if (self.renderAllCharts) self.renderAllCharts();
if (self.onConfigChanged) self.onConfigChanged(true);
}
});
});
self.updateSuggestedSubAppName(false);
},
        """)
    }
}

String getSubAppInitJs() {
    return getCachedChildStaticString("subAppInitJs") {
        stripLibraryMarkers("""
_saveTimer: null,
_isSaving: false,
_pendingSave: false,
init: function() {
var self = this;
var allKeys = Object.keys(self.metricOptions);
var activeList = Array.isArray(self.cfg.metrics) ? self.cfg.metrics : String(self.cfg.metrics !== undefined ? self.cfg.metrics : '').split(',').filter(Boolean);
var savedOrder = Array.isArray(self.cfg.metricOrder) && self.cfg.metricOrder.length > 0 ? self.cfg.metricOrder : activeList.slice();
self.metricOrder = savedOrder.filter(function(k) { return self.metricOptions[k]; });
allKeys.forEach(function(k) { if (self.metricOrder.indexOf(k) === -1) self.metricOrder.push(k); });
allKeys.forEach(function(k) {
self.metricVisibility[k] = (activeList.indexOf(k) !== -1);
});
self.metricColors = Object.assign({}, self.cfg.colors || {});
self.metricCustomLabels = Object.assign({}, self.cfg.labels || {});
self.currentPreset = self.cfg.preset || 'month';
self.currentGranularity = self.cfg.granularity || '60';
self.currentSmoothing = self.sanitizeSmoothing ? self.sanitizeSmoothing(self.cfg.smoothing || 'off') : (self.cfg.smoothing || 'off');
self.currentYScale = self.cfg.yScale || 'adjusted';
self.showTitles = String(self.cfg.showTitles !== 'false');
self.showStats = String(self.cfg.showStats !== 'false');
self.enableSyncScrub = (String(self.cfg.syncScrub) !== 'false');
self.currentTheme = self.cfg.theme || 'auto';
self.enableZoomPan = (String(self.cfg.zoom) === 'true');
self.currentLayout = String(self.sanitizeCols ? self.sanitizeCols(self.cfg.cols || '1') : (self.cfg.cols || '1'));
self.fsHeight = self.sanitizeHeight(self.cfg.height || '320px');
var subAppAccordions = [
{ id: 'graphSettingsAccordion', icon: 'graphSettingsAccordionIcon', defaultOpen: false },
{ id: 'generalSettingsAccordion', icon: 'generalSettingsAccordionIcon', defaultOpen: false },
{ id: 'visibleGraphsAccordion', icon: 'visibleGraphsAccordionIcon', defaultOpen: false },
{ id: 'previewAccordion', icon: 'previewAccordionIcon', defaultOpen: true },
{ id: 'urlsAccordion', icon: 'urlsAccordionIcon', defaultOpen: false }
];
var rememberAcc = (self.rememberChildAccordions !== false);
var applyAccordionInitialStates = function() {
subAppAccordions.forEach(function(item) {
var el = document.getElementById(item.id);
if (!el) return;
if (rememberAcc) {
var savedState = null;
try { savedState = localStorage.getItem(self.storageKey('acc_' + item.id)); } catch (eLs) {}
el.open = (savedState === 'true') ? true : ((savedState === 'false') ? false : Boolean(item.defaultOpen));
} else {
try { localStorage.removeItem(self.storageKey('acc_' + item.id)); } catch (eLs) {}
el.open = Boolean(item.defaultOpen);
}
});
};
applyAccordionInitialStates();
self.setupAccordionToggles(subAppAccordions);
if (window._rcDeviceChildSpaCleanup) window._rcDeviceChildSpaCleanup();
if (window._rcDeviceParentSpaCleanup) window._rcDeviceParentSpaCleanup();
if (window._rcDeviceConfigSpaCleanup) window._rcDeviceConfigSpaCleanup();
var spaCleanups = [];
var spaCleanedUp = false;
window._rcDeviceChildSpaCleanup = function() {
if (spaCleanedUp) return;
spaCleanedUp = true;
window._rcDeviceChildSpaCleanup = null;
window._rcInitBatchFetch = null;
self._pageUnloading = true;
self._chartRenderToken = (self._chartRenderToken || 0) + 1;
if (self._progressiveRenderRaf) {
try { cancelAnimationFrame(self._progressiveRenderRaf); } catch (eRaf) {}
self._progressiveRenderRaf = null;
}
if (self._saveTimer) {
clearTimeout(self._saveTimer);
self._saveTimer = null;
}
if (self.chartInstances) {
Object.keys(self.chartInstances).forEach(function(ck) {
try { if (self.chartInstances[ck]) self.chartInstances[ck].destroy(); } catch (eCd) {}
});
self.chartInstances = {};
}
if (window._rcDevicePollingTimer) {
clearInterval(window._rcDevicePollingTimer);
window._rcDevicePollingTimer = null;
}
if (window._rcDeviceVisibilityHandler) {
document.removeEventListener('visibilitychange', window._rcDeviceVisibilityHandler);
window._rcDeviceVisibilityHandler = null;
}
if (window._rcDeviceResizeCleanup) {
try { window._rcDeviceResizeCleanup(); } catch (eRs) {}
window._rcDeviceResizeCleanup = null;
}
if (window._rcDeviceHostObsCleanup) {
try { window._rcDeviceHostObsCleanup(); } catch (eHo) {}
window._rcDeviceHostObsCleanup = null;
}
if (window._rcDeviceThemeCleanup) {
try { window._rcDeviceThemeCleanup(); } catch (eTh) {}
window._rcDeviceThemeCleanup = null;
}
if (window._rcDeviceChildMqlCleanup) {
try { window._rcDeviceChildMqlCleanup(); } catch (eMq) {}
window._rcDeviceChildMqlCleanup = null;
}
if (window._rcDeviceHeightListenersCleanup) {
try { window._rcDeviceHeightListenersCleanup(); } catch (eHl) {}
window._rcDeviceHeightListenersCleanup = null;
}
if (window.disconnectPvSelectObservers) {
try { window.disconnectPvSelectObservers(document); } catch (eSo) {}
}
if (typeof purgeDetachedPvPanels === 'function') {
try { purgeDetachedPvPanels(); } catch (ePv) {}
}
if (window.hideRcHelpPortal) {
try { window.hideRcHelpPortal(); } catch (eHp) {}
}
if (window.removeStaleRcBackToParent) {
try { window.removeStaleRcBackToParent(); } catch (eBk) {}
}
while (spaCleanups.length > 0) {
try { spaCleanups.pop()(); } catch (eCl) {}
}
};
if (rememberAcc) {
subAppAccordions.forEach(function(item) {
var el = document.getElementById(item.id);
if (!el) return;
el.addEventListener('toggle', function() {
try { localStorage.setItem(self.storageKey('acc_' + item.id), el.open ? 'true' : 'false'); } catch (eLs) {}
});
});
} else {
var onChildPageShow = function(ev) {
if (!document.getElementById('rcChildPageRoot')) { if (window._rcDeviceChildSpaCleanup) window._rcDeviceChildSpaCleanup();
if (window._rcDeviceParentSpaCleanup) window._rcDeviceParentSpaCleanup();
if (window._rcDeviceConfigSpaCleanup) window._rcDeviceConfigSpaCleanup(); return; }
if (ev && ev.persisted) applyAccordionInitialStates();
};
window.addEventListener('pageshow', onChildPageShow);
spaCleanups.push(function() { window.removeEventListener('pageshow', onChildPageShow); });
}
var previewAcc = document.getElementById('previewAccordion');
if (previewAcc) {
previewAcc.addEventListener('toggle', function() {
if (previewAcc.open) {
self.renderAllCharts();
if (self.fetchLivePoint) self.fetchLivePoint();
}
});
}
if (self.currentPreset === 'custom') {
self.currentFromDate = (self.cfg.fromDate && self.availableDates.indexOf(self.cfg.fromDate) !== -1) ? self.cfg.fromDate : (self.availableDates[0] || '');
self.currentToDate = (self.cfg.toDate && self.availableDates.indexOf(self.cfg.toDate) !== -1) ? self.cfg.toDate : (self.availableDates[self.availableDates.length - 1] || '');
} else {
var initRange = self.calculatePresetDates(self.currentPreset);
self.currentFromDate = initRange.from;
self.currentToDate = initRange.to;
}
self.updateChildAccordionBadges();
self.setupHostHeaderObserver();
self.setupWindowResizeListener();
self.applySubAppTheme(self.currentTheme);

self.ensureGeneralSettingsHydrated = function() {
if (self._settingsControlsHydrated) return;
self._settingsControlsHydrated = true;
self.populateFormFields();
};
self.ensureVisibleGraphsHydrated = function() {
if (self._visibleGraphsHydrated) return;
self._visibleGraphsHydrated = true;
self.renderMetricOrderList();
};
self.ensureGraphSettingsHydrated = function() {
self.ensureGeneralSettingsHydrated();
self.ensureVisibleGraphsHydrated();
};
self.ensureUrlsHydrated = function() {
if (self._urlsHydrated) return;
self._urlsHydrated = true;
self.renderUrls();
self.setupCopyButtons();
};

var graphSettingsAcc = document.getElementById('graphSettingsAccordion');
var generalSettingsAcc = document.getElementById('generalSettingsAccordion');
var visibleGraphsAcc = document.getElementById('visibleGraphsAccordion');
if (graphSettingsAcc) {
if (graphSettingsAcc.open) {
if (!generalSettingsAcc || generalSettingsAcc.open) self.ensureGeneralSettingsHydrated();
if (visibleGraphsAcc && visibleGraphsAcc.open) self.ensureVisibleGraphsHydrated();
} else {
graphSettingsAcc.addEventListener('toggle', function() {
if (graphSettingsAcc.open) {
if (!generalSettingsAcc || generalSettingsAcc.open) self.ensureGeneralSettingsHydrated();
if (visibleGraphsAcc && visibleGraphsAcc.open) self.ensureVisibleGraphsHydrated();
}
});
}
}
if (generalSettingsAcc) {
generalSettingsAcc.addEventListener('toggle', function() {
if (generalSettingsAcc.open) self.ensureGeneralSettingsHydrated();
});
var genSummary = generalSettingsAcc.querySelector('summary');
if (genSummary) {
genSummary.addEventListener('mouseenter', function() { self.ensureGeneralSettingsHydrated(); }, { once: true });
genSummary.addEventListener('focusin', function() { self.ensureGeneralSettingsHydrated(); }, { once: true });
}
}
if (visibleGraphsAcc) {
visibleGraphsAcc.addEventListener('toggle', function() {
if (visibleGraphsAcc.open) self.ensureVisibleGraphsHydrated();
});
var vgSummary = visibleGraphsAcc.querySelector('summary');
if (vgSummary) {
vgSummary.addEventListener('mouseenter', function() { self.ensureVisibleGraphsHydrated(); }, { once: true });
vgSummary.addEventListener('focusin', function() { self.ensureVisibleGraphsHydrated(); }, { once: true });
}
}
var urlsAcc = document.getElementById('urlsAccordion');
if (urlsAcc) {
if (urlsAcc.open) {
self.ensureUrlsHydrated();
} else {
urlsAcc.addEventListener('toggle', function() {
if (urlsAcc.open) self.ensureUrlsHydrated();
});
}
}

self._onInitialChartsPainted = function() {
if (self._idleHydrationScheduled) return;
self._idleHydrationScheduled = true;
var runIdle = function() {
self.ensureGeneralSettingsHydrated();
self.ensureUrlsHydrated();
if (typeof window.requestIdleCallback === 'function') {
window.requestIdleCallback(function() { self.ensureVisibleGraphsHydrated(); }, { timeout: 1200 });
} else {
setTimeout(function() { self.ensureVisibleGraphsHydrated(); }, 350);
}
};
if (typeof window.requestIdleCallback === 'function') {
window.requestIdleCallback(runIdle, { timeout: 600 });
} else {
setTimeout(runIdle, 250);
}
};

self.loadSelectedDateFiles();
setTimeout(function() {
self.startLivePolling();
self.setupVisibilityListener();
self.syncHostPageTitleAndHeader();
if (window.autoCommitHubitatAppInstall) {
window.autoCommitHubitatAppInstall(self.childId, self.installCommitted);
}
}, 0);
},
applySubAppTheme: function(themePref) {
var self = this;
var resolved = self.applyThemeAttribute(themePref);
var isDark = (resolved === 'dark');
var gridColor = isDark ? 'rgba(255, 255, 255, 0.08)' : 'rgba(0, 0, 0, 0.06)';
var tickColor = isDark ? '#94a3b8' : '#6c757d';
if (typeof Chart !== 'undefined') {
if (Chart.defaults && Chart.defaults.font) {
Chart.defaults.font.family = 'Roboto, Helvetica, Arial, sans-serif';
Chart.defaults.font.size = 12;
}
Chart.defaults.color = tickColor;
Chart.defaults.borderColor = gridColor;
}
},
populateFormFields: function() {
var self = this;
var fromSelect = document.getElementById('dateFilterFrom');
var toSelect = document.getElementById('dateFilterTo');
var customRow = document.getElementById('customDateRangeGroup');
self.populateDateRangeOptions(fromSelect, toSelect);
function syncDateRangeState() {
if (self.currentPreset === 'custom') {
if (customRow) customRow.style.display = 'flex';
self.currentFromDate = (fromSelect && fromSelect.value) ? fromSelect.value : ((self.cfg.fromDate && self.availableDates.indexOf(self.cfg.fromDate) !== -1) ? self.cfg.fromDate : (self.availableDates[0] || ''));
self.currentToDate = (toSelect && toSelect.value) ? toSelect.value : ((self.cfg.toDate && self.availableDates.indexOf(self.cfg.toDate) !== -1) ? self.cfg.toDate : (self.availableDates[self.availableDates.length - 1] || ''));
} else {
if (customRow) customRow.style.display = 'none';
var range = self.calculatePresetDates(self.currentPreset);
self.currentFromDate = range.from;
self.currentToDate = range.to;
}
if (fromSelect) fromSelect.value = self.currentFromDate;
if (toSelect) toSelect.value = self.currentToDate;
}
document.getElementById('datePresetSelector').value = self.currentPreset;
if (fromSelect && self.cfg.fromDate && self.availableDates.indexOf(self.cfg.fromDate) !== -1) fromSelect.value = self.cfg.fromDate;
if (toSelect && self.cfg.toDate && self.availableDates.indexOf(self.cfg.toDate) !== -1) toSelect.value = self.cfg.toDate;
syncDateRangeState();
document.getElementById('granularitySelector').value = self.currentGranularity;
document.getElementById('smoothingSelector').value = self.currentSmoothing;
document.getElementById('yScaleSelector').value = self.currentYScale;
document.getElementById('showTitlesSelector').value = self.showTitles;
document.getElementById('showStatsSelector').value = self.showStats;
document.getElementById('syncScrubbingSelector').value = String(self.enableSyncScrub);
document.getElementById('themeSelector').value = self.currentTheme;
document.getElementById('zoomPanSelector').value = String(self.enableZoomPan);
document.getElementById('layoutSelector').value = self.currentLayout;
document.getElementById('fsHeightInput').value = self.fsHeight;
if (window.initHubitatPrimeDropdowns) window.initHubitatPrimeDropdowns(document);
var nameInput = document.getElementById('subAppNameInput');
if (nameInput) {
var savedLabel = (self.cfg && self.cfg.label && String(self.cfg.label).trim() !== '') ? String(self.cfg.label).trim() : '';
var initialName = savedLabel || self.getSuggestedSubAppName();
nameInput.value = initialName;
self.userEditedSubAppName = (savedLabel !== '' && savedLabel !== self.getSuggestedSubAppName());
var initHdrTitleEl = document.getElementById('childViewHeaderTitle');
if (initHdrTitleEl) initHdrTitleEl.textContent = initialName;
nameInput.addEventListener('input', function() {
var trimmed = nameInput.value.trim();
self.userEditedSubAppName = (trimmed !== '' && trimmed !== self.getSuggestedSubAppName());
var hdrTitleEl = document.getElementById('childViewHeaderTitle');
if (hdrTitleEl) hdrTitleEl.textContent = trimmed || self.getSuggestedSubAppName();
self.syncHostPageTitleAndHeader();
self.onConfigChanged(false);
});
nameInput.addEventListener('change', function() {
self.syncHostPageTitleAndHeader();
self.onConfigChanged(true);
});
}
var heightInput = document.getElementById('fsHeightInput');
if (heightInput) {
var postAdjustTimer = null;
var hasUnrenderedHeightChange = false;
var heldNonArrowKeys = {};
var arrowHold = { keyDown: false, repeating: false, dir: 0, accelStartTs: 0, nextStepTs: 0, timer: null };

var getNowMs = function() {
return (typeof performance !== 'undefined' && performance.now) ? performance.now() : Date.now();
};

var isAnyInputKeyHeld = function() {
if (arrowHold.keyDown) return true;
var keys = Object.keys(heldNonArrowKeys);
for (var i = 0; i < keys.length; i++) {
if (heldNonArrowKeys[keys[i]]) return true;
}
return false;
};

var cancelPostAdjustTimer = function() {
if (postAdjustTimer) {
clearTimeout(postAdjustTimer);
postAdjustTimer = null;
}
};

var clearHoldRepeatTimer = function() {
arrowHold.repeating = false;
if (arrowHold.timer) {
clearTimeout(arrowHold.timer);
arrowHold.timer = null;
}
};

var applySettledHeightUpdate = function() {
cancelPostAdjustTimer();
if (!hasUnrenderedHeightChange) return;
var raw = String(heightInput.value || '').trim();
if (!raw || !/^-?\\d+(\\.\\d+)?\\s*(px|%|vh|rem|em)?\$/i.test(raw)) {
return;
}
hasUnrenderedHeightChange = false;
self.fsHeight = self.sanitizeHeight(raw || '320px') || '320px';
self.renderAllCharts();
self.onConfigChanged(true);
};

var schedulePostReleaseRender = function() {
cancelPostAdjustTimer();
if (!hasUnrenderedHeightChange || isAnyInputKeyHeld()) {
return;
}
postAdjustTimer = setTimeout(function() {
postAdjustTimer = null;
if (isAnyInputKeyHeld()) return;
applySettledHeightUpdate();
}, 300);
};

var stepHeightOnce = function(dir) {
var rawStr = String(heightInput.value || '').trim();
var fallbackStr = String(self.fsHeight || '320px').trim();
var isPct = /%\\s*\$/.test(rawStr) || (rawStr === '' && /%\\s*\$/.test(fallbackStr));
var numMatch = rawStr.match(/-?\\d+(\\.\\d+)?/);
var fbMatch = fallbackStr.match(/-?\\d+(\\.\\d+)?/);
var curVal = numMatch ? parseFloat(numMatch[0]) : (fbMatch ? parseFloat(fbMatch[0]) : (isPct ? 50 : 320));
if (isNaN(curVal)) curVal = isPct ? 50 : 320;

var nextFormatted = '320px';
var atCap = false;
if (isPct) {
var rawNextPct = curVal + dir;
var clampedPct = Math.max(0, Math.min(100, Math.round(rawNextPct * 10) / 10));
atCap = (dir < 0 && clampedPct <= 0) || (dir > 0 && clampedPct >= 100);
nextFormatted = ((Math.abs(clampedPct - Math.round(clampedPct)) < 0.001) ? Math.round(clampedPct) : clampedPct) + '%';""" + "\n" + """} else {
var clampedPx = Math.max(100, Math.min(10000, Math.round(curVal) + dir));
atCap = (dir < 0 && clampedPx <= 100) || (dir > 0 && clampedPx >= 10000);
nextFormatted = clampedPx + 'px';
}
if (heightInput.value !== nextFormatted || self.fsHeight !== nextFormatted) {
heightInput.value = nextFormatted;
self.fsHeight = nextFormatted;
hasUnrenderedHeightChange = true;
}
return { isPct: isPct, atCap: atCap };
};

var releaseArrowHold = function(startDebounce) {
clearHoldRepeatTimer();
arrowHold.keyDown = false;
arrowHold.dir = 0;
if (startDebounce) {
schedulePostReleaseRender();
}
};

var computeAcceleratedIntervalMs = function(isPct, stepTs) {
var heldSec = Math.max(0, (stepTs - arrowHold.accelStartTs) / 1000);
if (isPct) {
return Math.max(8, 190 * Math.pow(0.34, heldSec));
}
return Math.max(0.4, 175 * Math.pow(0.28, heldSec));
};

var runHoldRepeatTick = function() {
arrowHold.timer = null;
if (!arrowHold.keyDown || !arrowHold.repeating) return;
if (document.activeElement !== heightInput || document.hidden) {
heldNonArrowKeys = {};
releaseArrowHold(true);
return;
}
var nowTs = getNowMs();
var stepsThisWake = 0;
while (nowTs >= arrowHold.nextStepTs && stepsThisWake < 12) {
cancelPostAdjustTimer();
var res = stepHeightOnce(arrowHold.dir);
stepsThisWake++;
if (res.atCap) {
clearHoldRepeatTimer();
return;
}
arrowHold.nextStepTs += computeAcceleratedIntervalMs(res.isPct, arrowHold.nextStepTs);
}
if (nowTs > arrowHold.nextStepTs) {
arrowHold.nextStepTs = nowTs;
}
var waitMs = Math.max(0, Math.floor(arrowHold.nextStepTs - getNowMs()));
arrowHold.timer = setTimeout(runHoldRepeatTick, waitMs);
};

heightInput.addEventListener('keydown', function(e) {
cancelPostAdjustTimer();
if (e.key !== 'ArrowUp' && e.key !== 'ArrowDown') {
if (arrowHold.keyDown) {
releaseArrowHold(false);
}
if (e.key && e.key !== 'Tab' && e.key !== 'Shift' && e.key !== 'Control' && e.key !== 'Alt' && e.key !== 'Meta') {
heldNonArrowKeys[e.key] = true;
}
return;
}
e.preventDefault();
var dir = (e.key === 'ArrowUp') ? 1 : -1;
if (arrowHold.keyDown && arrowHold.dir === dir) {
return;
}
clearHoldRepeatTimer();
arrowHold.keyDown = true;
arrowHold.dir = dir;
var firstRes = stepHeightOnce(dir);
if (firstRes.atCap) {
return;
}
arrowHold.repeating = true;
arrowHold.timer = setTimeout(function() {
arrowHold.timer = null;
if (!arrowHold.keyDown || !arrowHold.repeating) return;
if (document.activeElement !== heightInput || document.hidden) {
heldNonArrowKeys = {};
releaseArrowHold(true);
return;
}
cancelPostAdjustTimer();
var secondRes = stepHeightOnce(arrowHold.dir);
if (secondRes.atCap) {
clearHoldRepeatTimer();
return;
}
var nowTs = getNowMs();
arrowHold.accelStartTs = nowTs;
var firstRepeatDelay = computeAcceleratedIntervalMs(secondRes.isPct, nowTs);
arrowHold.nextStepTs = nowTs + firstRepeatDelay;
arrowHold.timer = setTimeout(runHoldRepeatTick, Math.max(0, Math.floor(firstRepeatDelay)));
}, 230);
});

heightInput.addEventListener('keyup', function(e) {
if (e.key === 'ArrowUp' || e.key === 'ArrowDown') {
var relDir = (e.key === 'ArrowUp') ? 1 : -1;
if (!arrowHold.keyDown || arrowHold.dir === relDir) {
releaseArrowHold(true);
}
return;
}
if (e.key && heldNonArrowKeys[e.key]) {
delete heldNonArrowKeys[e.key];
}
schedulePostReleaseRender();
});

var onHeightWinBlur = function() {
if (!document.getElementById('rcChildPageRoot')) return;
heldNonArrowKeys = {};
if (arrowHold.keyDown) {
releaseArrowHold(true);
} else {
schedulePostReleaseRender();
}
};
window.addEventListener('blur', onHeightWinBlur);

var onHeightVisChange = function() {
if (!document.getElementById('rcChildPageRoot')) return;
if (document.hidden) {
heldNonArrowKeys = {};
if (arrowHold.keyDown) {
releaseArrowHold(true);
} else {
schedulePostReleaseRender();
}
}
};
document.addEventListener('visibilitychange', onHeightVisChange);
if (window._rcDeviceHeightListenersCleanup) window._rcDeviceHeightListenersCleanup();
window._rcDeviceHeightListenersCleanup = function() {
window.removeEventListener('blur', onHeightWinBlur);
document.removeEventListener('visibilitychange', onHeightVisChange);
};

heightInput.addEventListener('input', function() {
if (arrowHold.keyDown) {
releaseArrowHold(false);
}
cancelPostAdjustTimer();
var raw = String(heightInput.value || '').trim();
if (!raw || !/^-?\\d+(\\.\\d+)?\\s*(px|%|vh|rem|em)?\$/i.test(raw)) {
return;
}
hasUnrenderedHeightChange = true;
if (!isAnyInputKeyHeld()) {
schedulePostReleaseRender();
}
});

var commitHeightInput = function() {
heldNonArrowKeys = {};
releaseArrowHold(false);
cancelPostAdjustTimer();
var normalized = self.sanitizeHeight(heightInput.value || '320px') || '320px';
var valueDiffers = (heightInput.value !== normalized) || (self.fsHeight !== normalized);
heightInput.value = normalized;
self.fsHeight = normalized;
if (hasUnrenderedHeightChange || valueDiffers) {
hasUnrenderedHeightChange = false;
self.renderAllCharts();
self.onConfigChanged(true);
}
};
heightInput.addEventListener('change', commitHeightInput);
heightInput.addEventListener('blur', commitHeightInput);
}
self.applySubAppTheme(self.currentTheme);
if (self.setupHubitatThemeObserver) {
self.setupHubitatThemeObserver();
}
if (window.matchMedia) {
if (window._rcDeviceChildMqlCleanup) window._rcDeviceChildMqlCleanup();
var childMql = window.matchMedia('(prefers-color-scheme: dark)');
var onChildMql = function() {
if (!document.getElementById('rcChildPageRoot')) { if (window._rcDeviceChildMqlCleanup) window._rcDeviceChildMqlCleanup(); return; }
if (self.currentTheme === 'auto') {
self.applySubAppTheme('auto');
self.renderAllCharts();
}
};
childMql.addEventListener('change', onChildMql);
window._rcDeviceChildMqlCleanup = function() { try { childMql.removeEventListener('change', onChildMql); } catch (eMq) {} };
}
document.getElementById('datePresetSelector').addEventListener('change', function(e) {
self.currentPreset = e.target.value;
syncDateRangeState();
self.loadSelectedDateFiles();
self.onConfigChanged(true);
});
if (fromSelect) {
fromSelect.addEventListener('change', function() {
if (toSelect && fromSelect.value > toSelect.value) toSelect.value = fromSelect.value;
self.currentFromDate = fromSelect.value;
if (toSelect) self.currentToDate = toSelect.value;
self.loadSelectedDateFiles();
self.onConfigChanged(true);
});
}
if (toSelect) {
toSelect.addEventListener('change', function() {
if (fromSelect && toSelect.value < fromSelect.value) fromSelect.value = toSelect.value;
if (fromSelect) self.currentFromDate = fromSelect.value;
self.currentToDate = toSelect.value;
self.loadSelectedDateFiles();
self.onConfigChanged(true);
});
}
document.getElementById('themeSelector').addEventListener('change', function(e) {
self.currentTheme = e.target.value;
self.applySubAppTheme(self.currentTheme);
self.renderAllCharts();
self.onConfigChanged(true);
});
var fieldMap = {
granularitySelector: function(v) { self.currentGranularity = v; },
smoothingSelector: function(v) { self.currentSmoothing = self.sanitizeSmoothing ? self.sanitizeSmoothing(v) : v; },
yScaleSelector: function(v) { self.currentYScale = v; },
showTitlesSelector: function(v) { self.showTitles = v; },
showStatsSelector: function(v) { self.showStats = v; },
syncScrubbingSelector: function(v) {
self.enableSyncScrub = (v === 'true');
if (!self.enableSyncScrub && self.clearSyncScrub) self.clearSyncScrub(null);
},
zoomPanSelector: function(v) { self.enableZoomPan = (v === 'true'); },
layoutSelector: function(v) { self.currentLayout = v; }
};
Object.keys(fieldMap).forEach(function(id) {
var el = document.getElementById(id);
if (el) {
el.addEventListener('change', function() {
fieldMap[id](el.value);
if (id === 'granularitySelector') {
self.loadSelectedDateFiles();
} else if (id === 'zoomPanSelector' && self.enableZoomPan) {
self.ensureZoomLibsLoaded(function() {
self.renderAllCharts();
});
} else {
self.renderAllCharts();
}
self.onConfigChanged(true);
});
}
});
},
setupWindowResizeListener: function() {
var self = this;
if (window._rcDeviceResizeCleanup) window._rcDeviceResizeCleanup();
var resizeTimer = null;
var onWinResize = function() {
if (self._pageUnloading || !document.getElementById('rcChildPageRoot')) {
if (!document.getElementById('rcChildPageRoot') && window._rcDeviceResizeCleanup) window._rcDeviceResizeCleanup();
return;
}
if (resizeTimer) clearTimeout(resizeTimer);
resizeTimer = setTimeout(function() {
resizeTimer = null;
if (self.renderAllCharts) self.renderAllCharts();
}, 100);
};
window.addEventListener('resize', onWinResize);
var topWin = null;
try {
if (window.top && window.top !== window) {
topWin = window.top;
topWin.addEventListener('resize', onWinResize);
}
} catch (eTop) { topWin = null; }
var cleanupResize = function() {
if (resizeTimer) clearTimeout(resizeTimer);
window.removeEventListener('resize', onWinResize);
window.removeEventListener('pagehide', cleanupResize);
window.removeEventListener('beforeunload', cleanupResize);
if (topWin) {
try { topWin.removeEventListener('resize', onWinResize); } catch (eRm) {}
}
};
window._rcDeviceResizeCleanup = cleanupResize;
window.addEventListener('pagehide', cleanupResize);
window.addEventListener('beforeunload', cleanupResize);
},
renderUrls: function() {
var self = this;
var u = self.urls || {};
document.getElementById('childSvgFull').value = window.location.origin + (u.svgUrl || '');
document.getElementById('childSvgCompact').value = window.location.origin + (u.compactSvgUrl || '');
document.getElementById('childFsFull').value = window.location.origin + (u.fullscreenUrl || '');
document.getElementById('childFsCompact').value = window.location.origin + (u.compactFullscreenUrl || '');
},
setupCopyButtons: function() {
document.querySelectorAll('.btn-copy-url').forEach(function(btn) {
btn.addEventListener('click', function(e) {
e.preventDefault();
var inp = document.getElementById(btn.getAttribute('data-target'));
if (!inp) return;
inp.select();
if (navigator.clipboard && window.isSecureContext) {
navigator.clipboard.writeText(inp.value);
} else {
document.execCommand('copy');
}
var orig = btn.getAttribute('data-orig-html') || btn.innerHTML;
btn.setAttribute('data-orig-html', orig);
btn.innerHTML = '<span class="p-button-icon p-button-icon-left fa-regular fa-check"></span><span class="p-button-label">Copied!</span>';
setTimeout(function() {
btn.innerHTML = orig;
}, 1500);
});
});
},
onConfigChanged: function(immediate) {
var self = this;
if (self.updateChildAccordionBadges) self.updateChildAccordionBadges();
if (self._saveTimer) {
clearTimeout(self._saveTimer);
self._saveTimer = null;
}
if (immediate) {
self.saveConfigNow();
} else {
self._saveTimer = setTimeout(function() {
self._saveTimer = null;
self.saveConfigNow();
}, 150);
}
},
saveConfigNow: async function() {
var self = this;
if (self._isSaving) {
self._pendingSave = true;
return;
}
self._isSaving = true;
var payload = self.buildViewConfigPayload();
try {
var resp = await fetch(self.apiUpdatePath, {
method: 'POST',
headers: { 'Content-Type': 'application/json' },
body: JSON.stringify(payload)
});
var data = await resp.json();
if (resp.ok && data && data.success) {
self.cfg = data.config;
self.urls = data.urls;
if (self._urlsHydrated) self.renderUrls();
if (self.updateChildAccordionBadges) self.updateChildAccordionBadges();
}
} catch (err) {
if (typeof console !== 'undefined' && console.warn) console.warn('[Hub Device Grapher] Failed saving Graph configuration.');
} finally {
self._isSaving = false;
if (self._pendingSave) {
self._pendingSave = false;
self.saveConfigNow();
}
}
}
        """)
    }
}