> **Мова:** Українська · [English](en/LIVING_SPEC.md)

# Living Specification — PINGUI Java (`main`)

Матриця «модуль → unit-тести». Оновлюй при додаванні фіч.

| Модуль / ТЗ | Клас | Тести |
|-------------|------|-------|
| Trace parser coverage (P19-003) | `UnixTraceOutputParser`, `WindowsTraceOutputParser`, `LinuxTracerouteCommand`, `MacTracerouteCommand`, `WindowsTracertCommand` | `UnixTraceOutputParserTest`, `WindowsTraceOutputParserTest`, `TraceCommandBuildersTest` (fixtures in `src/test/resources/trace/`) |
| Trace argv (OS) | `TraceCommandBuilder`, `TraceTarget`, `LinuxTracerouteCommand`, `MacTracerouteCommand`, `WindowsTracertCommand` | `TraceTargetTest`, `TraceCommandBuildersTest`, `ProcessRouteProbeCommandTest` (v6 `-6`) |
| Валідація хостів IPv4/IPv6 | `HostsConfig`, `HostAddressParser`, `HostEntry` | `HostsConfigTest`, `HostAddressParserTest`, `HostEntryTest` |
| CLI interval vs YAML (M-014) | `CliProfileOverrides`, `ProfilesConfig` | `PinguiApplicationTest.m014_*` |
| Build metadata | `AppInfo`, `generateBuildProperties`, `jpackageAppVersion` | `AppInfoTest`, `./gradlew jpackage*` uses Gradle `version` |
| Version source (P19-001) | `build.gradle.kts` `version`, `AppInfo`, `ReadOnlyApiJson` | `AppInfoTest.version_matchesBuildPropertiesWhenGenerated`; `ReadOnlyApiContractTest.openApiStubDocumentsRequiredPaths` |
| Layer deps (no ui in config) | `scripts/check-layer-deps.sh` | `./gradlew layerCheck` |
| GeoIP country hints (P36-001+) | `YamlIpMetadataOverrides`, `package-info` | `YamlIpMetadataOverridesTest` (longest-prefix, LAN/IPv6, no documentation→country); [pingui-geoip.md](pingui-geoip.md) |
| IpMetadata contract (P36-002) | `IpMetadata`, `IpMetadataProvider`, `EmptyIpMetadataProvider`, `IpAddressScope`, `IpMetadataSource` | `IpMetadataTest`, `IpMetadataProviderTest`, `IpLiteralsTest.canonicalLiteralOrNull*` |
| Special-IP classification (P36-003) | `IpAddressClassifier`, `IpLiterals` | `IpAddressClassifierTest`, IPv4-mapped literals |
| YAML IP metadata overrides (P36-004) | `YamlIpMetadataOverrides` | `YamlIpMetadataOverridesTest` (legacy + extended, longest-prefix, private coords) |
| MMDB City/Country + ASN (P36-005) | `MmdbIpMetadataProvider`, `MmdbDatabaseInfo` | `MmdbIpMetadataProviderTest` (City/Country/ASN fixtures, wrong edition, corrupt) |
| Bounded enrichment service (P36-006) | `IpMetadataService`, `GeoIpOpsStats` | `IpMetadataServiceTest` (precedence, LRU, negative, offer reject, atomic reload) |
| GeoIP bootstrap/CLI (P36-007) | `IpMetadataBootstrap`, `AppOptions` | `IpMetadataBootstrapTest`, `PinguiApplicationTest` geoip flags |
| GeoIP GUI (P36-008) | `HopGeoLabels`, `PingColor`, `RouteGraphPanel` strip | `PingColorTest`, `HopGeoLabelsTest` |
| GeoIP event/API/export (P36-009) | `RouteGeoEnrichment` | `RouteGeoEnrichmentTest`, `ReadOnlyApiContractTest`, `SessionReportExporterTest`, `WebhookTelemetrySinkTest` |
| GeoIP observability (P36-010) | `GeoIpOpsStats` | ops/Prometheus/App Status tests |
| GeoIP fault/concurrency (P36-011) | `IpMetadataService` | `IpMetadataServiceFaultTest` |
| GeoIP legacy close (P36-012) | `MergingIpMetadataProvider` | `MergingIpMetadataProviderTest`; removed `GeoCountry`/`AsnLookup`/`AsnInfo` |
| YAML profiles v2 + legacy | `ProfilesConfig`, `ProfileDocument` | `ProfilesConfigTest` (host flags, type errors, save max hosts), `ProfileDocumentTest` |
| CLI override профілю | `CliProfileOverrides`, `PinguiApplication` | `PinguiApplicationTest` |
| Monitor polling | `MonitorService`, `RoutePoller`, `ExpertPingEnricher` | `MonitorServiceTest`, `ExpertPingEnricherTest` (stub ping + AF mismatch fail-soft) |
| MTR per-hop probe (P13-010 / P33-001 / P34-001) | `MtrProbe`, `MtrProbeState` (`targetHop`/`monitoringSpan`), `RoutePoller.pollHostMtr`, `CandidateRouteFsm` | `MtrProbeTest` (timeout span / target recovery), `RoutePollerTest.pollHostMtrConfirmsRouteChangeOnlyAfterTarget` |
| YAML `probe_mode` (P13-011) | `HostProbeMode`, `ProfilesConfig`, `MonitorService` | `HostProbeModeTest`, `HostEntryProbeModeTest`, `ProfilesConfigTest.loadProbeModeOnProfileAndHost` |
| Smart poll interval (P13-020) | `HostPollSchedule`, `MonitorService`, `HostEntry`, `SessionStore` | `HostPollScheduleTest`, `HostEntryTest.effectiveIntervalUsesModeDefaultsAndOverride`, `ProfilesConfigTest.loadHostIntervalOverride`, `MonitorServiceTest.pollsHostsOnIndependentSchedules` |
| Burst on route change (P13-021) | `BurstSchedulePolicy`, `MonitorService` | `BurstSchedulePolicyTest`, `MonitorServiceTest.acceleratesPollingAfterRouteChange` |
| Trace concurrency cap (P13-030) | `TraceConcurrencyLimiter`, `TracingProfile`, `MonitorService` | `TraceConcurrencyLimiterTest` (default = `MAX_HOSTS`), `ProfilesConfigTest.loadMaxConcurrentTraces`, `MonitorServiceTest.limitsConcurrentTracePolls`, `MonitorServiceTest.defaultConcurrencyAllowsFullSessionOfTraces`, `MonitorServiceTest.pingOnlyPollsWhileTraceSlotExhausted` |
| Windows preset YAML (P13-040 / P16-043) | `config/hosts.windows.example.yaml`, `ProfilesConfig` | `ProfilesConfigTest.loadWindowsExamplePreset` |
| MTR vs trace docs (P13-050) | `docs/JAVA.md`, `docs/ADR_PROBE_MODES.md` | Docs parity (`check_doc_parity.py`); § probe_mode + MTR limitations in JAVA.md |
| Route graph (ex-P14-010 Diff removed) | `RouteGraphPresenter`, `GraphCanvas`, `RouteGraphPanel` | `RouteGraphPresenterTest` (live/replay без Diff panel) |
| Host tags YAML (P14-020) | `HostTags`, `HostEntry`, `ProfilesConfig`, `HostItem`, `MainController` | `HostTagsTest`, `HostEntryTest.withTagsPreservesOtherFields`, `ProfilesConfigTest.loadHostTagsRoundTrip` |
| Tag filter chips + edit (P14-021) | `HostListPresenter`, `HostTagsDialog`, `SessionStore.setTags` | `HostTagsDialogTest`, `HostListPresenterTest`, `SessionStoreTest.setTagsUpdatesSessionAndToHostEntries` |
| ASN hop labels (P14-030 / P36-012) | `YamlIpMetadataOverrides`, `MergingIpMetadataProvider`, `PingColor`, `AppOptions` | `MergingIpMetadataProviderTest`, `IpLiteralsTest`, `PingColorTest.nodeLabelUsesAvgPing`, `PinguiApplicationTest` ASN flags |
| rDNS hop labels (P14-031) | `DnsResolver`, `RouteGraphInteraction` tooltip, `MainController`, `GraphCanvas` | `DnsResolverTest`, `PingColorTest.nodeLabelOmitsRdnsFromTile` (rDNS у tooltip, не в плитці) |
| Expert ping presets (P14-040) | `PingPresets`, `PingPreset`, `PingExpertDialog`, `ping_presets.yaml` | `PingPresetsTest` |
| USER_GUIDE pro/NOC (P14-050) | `docs/USER_GUIDE.md`, `docs/en/USER_GUIDE.md`, `docs/en/DEPLOYMENT.md` | `scripts/check_doc_parity.py` |
| Observability boundaries (P15-001) | `docs/ADR_OBSERVABILITY.md`, `docs/en/ADR_OBSERVABILITY.md` | Docs parity (`check_doc_parity.py`); Prometheus pull vs TS push |
| Prometheus `/metrics` (P15-010) | `PrometheusExporter`, `MetricsHttpServer`, `DaemonRunner` | `PrometheusExporterTest`, `MetricsHttpServerTest`, `DaemonRunnerTest.startWithMetricsPortServesPrometheus` |
| CLI `--metrics-port` (P15-011) | `PinguiApplication.parseOptions`, `AppOptions.metricsPort` | `PinguiApplicationTest.parseOptions_metricsPort*` |
| Influx/Timescale writer (P15-020) | `persistence/timeseries/*`, `CliTimeSeriesOverrides`, `SessionStore`, `DaemonRunner`, `MainController` | `TimeSeriesBackendsTest`, `SessionStoreTest.forwardsRouteAndPingSamplesToTimeSeriesBackend`, `PinguiApplicationTest.parseOptions_timeSeriesFlags` |
| Scheduled CSV/HTML export (P15-030) | `ScheduledExport`, `ExportSchedulePeriod`, `PinguiApplication` | `ScheduledExportTest`, `PinguiApplicationTest.parseOptions_exportSchedule*` |
| Read-only REST API (P15-040) | `api/ReadOnlyApiServer`, `DaemonRunner`, `AppOptions.apiPort` | `ReadOnlyApiServerTest`, `PinguiApplicationTest.parseOptions_apiPort*` |
| Reverse proxy + TLS docs (P15-041) | `docs/DEPLOYMENT.md`, `docs/en/DEPLOYMENT.md` | `scripts/check_doc_parity.py` |
| API contract tests (P15-050) | `api/ReadOnlyApiServer`, inline JSON string contracts | `ReadOnlyApiContractTest`, `JsonStringsTest`, `DaemonRunnerTest.startWithApiPortServesHosts` |
| Telemetry ADR (P16-001) | `docs/ADR_TELEMETRY.md`, `docs/en/ADR_TELEMETRY.md` | Docs parity (`check_doc_parity.py`); bus → sinks; межі P10/P15 |
| LOG sinks SPIKE (P16-002) | `docs/SPIKE_LOG_SINKS.md`, `docs/en/SPIKE_LOG_SINKS.md` | Docs parity; v1 = syslog TCP + GELF |
| Telemetry models (P16-010) | `MetricSample`, `TelemetryEvent`; `models.py` | `MetricSampleTest`, `TelemetryEventTest`, `test_telemetry_models.py` |
| Sink registry (P16-011) | `TelemetrySink`, `SinkRegistry`, `NoOpTelemetrySink` | `SinkRegistryTest` |
| Telemetry bus (P16-012) | `TelemetryBus`, `DropPolicy` | `TelemetryBusTest` |
| Telemetry failure isolation (P26-002) | `SinkRegistry.failureCount` + per-sink call timeout (default 5s); `TelemetryBus` non-blocking offer / close drain | `TelemetryBusTest` hang/timeout/peer/close; `SinkRegistryTest.sinkFailureDoesNotStopOthers` |
| SQLite reopen/corrupt (P26-003 / P27-001) | `SessionDatabase` reject legacy schema; corrupt/truncated open | `SessionDatabaseHardeningTest`; `SessionStorePersistenceTest.appendPingSamplesAfterDbReopen` |
| Launcher smoke matrix (P26-004) | `pingui-java.sh`/`.bat`, `PINGUI_SKIP_INSTALL_DIST`, `PINGUI_JAVAW` | `scripts/smoke_launcher.sh`/`.cmd`; `PinguiLauncherTest`; CI java.yml |
| MainController ≤550 LOC (P26-005) | `StageGeometryCoordinator`, `SettingsDialogsCoordinator`, `EasterEggController`, `PersistenceSessionCoordinator`, … | `MainControllerLocGateTest` (≤550) |
| MonitorService split (P26-006) | `PollResultEffects`, `TelemetryEmission`, `MonitorService` | `PollResultEffectsTest`; poll orchestration ≠ alert/telemetry |
| Monitor → bus (P16-013) | `MonitorService.setTelemetryBus`; `telemetry_emit.py` | `MonitorServiceTelemetryTest`, `test_monitor_telemetry.py` |
| Metric names (P16-014) | `MetricNames.java`; `metric_names.py` | `MetricNamesTest`, `test_metric_names.py` |
| Sqlite telemetry sink (P16-020 / P27-001) | `SqliteTelemetrySink`; schema v5 columns SSOT | `SqliteTelemetrySinkTest` |
| JSONL rotate sink (P16-021) | `JsonlRotateSink` | `JsonlRotateSinkTest` |
| Telemetry retention (P16-022) | `TelemetryRetentionJob` | `TelemetryRetentionJobTest` |
| Telemetry dump (P16-023) | `TelemetryDump` | `TelemetryDumpTest` |
| Syslog sink (P16-030) | `SyslogSink` | `SyslogSinkTest` (mock TCP) |
| GELF sink (P16-031) | `GelfSink` | `GelfSinkTest` |
| Loki push sink (P16-032) | `LokiPushSink` | `LokiPushSinkTest` |
| events_only LOG policy (P16-033) | `SinkConfig` | `SinkConfigTest` |
| RTT aggregates → LOG (P16-034) | `AggregateTelemetryJob` | `AggregateTelemetryJobTest` |
| YAML telemetry (P16-040) | `TelemetryConfig`; `ProfilesConfig`; `telemetry_config.py` | `ProfilesConfigTest.loadTelemetry*`, `test_telemetry_config.py` |
| CLI telemetry overrides (P16-041) | `CliTelemetryOverrides`; `PinguiApplication`; `__main__.py` | `PinguiApplicationTest.parseOptions_telemetrySyslogAndJsonlOverrideProfile` |
| Telemetry secret redaction (P16-042) | `TelemetryConfig.redactUrl` / `toRedactedString` | `TelemetryConfigRedactionTest` |
| Windows telemetry preset (P16-043) | `hosts.windows.example.yaml` `telemetry:` | `ProfilesConfigTest.loadWindowsExamplePreset` |
| Webhook as TelemetrySink (P16-050 / P33-006) | `WebhookTelemetrySink` (bounded queue + `rejectedCount`); `WebhookAlertDispatcher`/`AlertDispatcher` closeable | `WebhookTelemetrySinkTest`; `WebhookAlertDispatcherTest`; `AlertDispatchersTest`; `PollResultEffectsTest.setAlertDispatcherClosesPrevious*` |
| Prometheus as TelemetrySink (P16-051) | `PrometheusTelemetrySink`; `DaemonRunner` | `PrometheusTelemetrySinkTest`; `MonitorServiceTest.updatesPrometheusViaTelemetrySinkOnPoll` |
| Influx/Timescale TelemetrySink (P16-052) | `InfluxTelemetrySink`; Python daemon/GUI | `test_influx_telemetry_sink.py` |
| CONFIGURATION telemetry (P16-060) | `docs/CONFIGURATION.md` § telemetry | Full YAML/CLI field tables; docs parity |
| DEPLOYMENT LOG-server (P16-061) | `docs/DEPLOYMENT.md` § LOG-server | rsyslog/Graylog/Loki + retention; docs parity |
| LIVING_SPEC telemetry matrix (P16-070) | цей документ § фаза 16 | Матриця bus → sinks → тести нижче |
| Daemon sink wiring + CHECKLIST smoke (P16-071) | `TelemetrySinkInstaller`, `DaemonRunner`; `docs/CHECKLIST.md` | `TelemetrySinkInstallerTest`, `DaemonRunnerTest.startRegistersSqliteAndSyslogFromTelemetryConfig` |
| Syslog/GELF field contract (P16-072) | `SyslogSink`, `GelfSink`; `TelemetryLogFieldFixture` | `SyslogGelfContractTest` (mock TCP + shared fields) |
| OTLP/HTTP export (P16-080) | `OtlpHttpTelemetrySink`; `TelemetryConfig.otlp` | `OtlpHttpTelemetrySinkTest`; Profiles/CLI otlp |
| GUI telemetry bus wire (P16-090) | `TelemetryAttachment`, `MainController`, `DaemonRunner` | `TelemetryAttachmentTest`; `DaemonRunnerTest.startRegistersSqliteAndSyslogFromTelemetryConfig` |
| Telemetry settings dialog (P16-091/092) | `TelemetrySettingsDialog`, `MainController` | `TelemetrySettingsDialogTest` |
| Python LOG sinks stance (P16-093) | `__main__._note_python_log_sinks`; `docs/CONFIGURATION.md` | `test_main_telemetry_note.py` |
| Help/About + GUI telemetry smoke (P16-094) | `AppMenuDialogs`; `docs/CHECKLIST.md` | `AppMenuDialogsTest` |
| Expert preset UX copy (P17-010) | `PingPreset`, `PingPresets`, `ping_presets.yaml`, `PingExpertDialog` | `PingPresetTest`, `PingPresetsTest` |
| MtuDiscovery engine (P17-020) | `MtuDiscovery`, `MtuDiscoveryConfig`, `ProcessMtuProbeRunner` | `MtuDiscoveryTest`, `ProcessMtuProbeRunnerTest` |
| MTU wizard UI (P17-021) | `MtuDiscoveryDialog`, `HostListPresenter`, `PingExpertDialog` | `MtuDiscoveryDialogTest`, `MtuDiscoveryTest` (progress) |
| Expert Self-check DF/DSCP/Burst (P17-030) | `PresetSelfCheck`, `PresetSelfCheckUi`, `PingExpertDialog` | `PresetSelfCheckTest`, `PresetSelfCheckUiTest` |
| Ping only toggle stats (P18-010) | `SessionStore.setProbeMode`, `MonitorService.pollHostOnce`, `HostListPresenter` | `SessionStoreTest.setProbeModeClearsHopStatsAndPingHistory`, `MonitorServiceTest.discardsStaleTraceOutcomeAfterPingOnlyToggle`, `MonitorServiceTest.discardsStaleTraceWhenMonitorFlippedBeforeSessionResolver` |
| Legacy pingOnly removal (P19-004) | `MonitorService` (`probeModes` only), `HostListPresenter` | `MonitorServiceTest.setHostProbeModeGuardsUnknownHost`, `hostProbeModeResolverOverridesMap`, stale-discard tests without `PingOnlyResolver` |
| HostRegistry slice (P19-005) | `HostRegistry`, `MonitorService` | `HostRegistryTest`; existing `MonitorServiceTest` regression |
| PostgreSQL optional (P19-006) | `build.gradle.kts` (`compileOnly` + `-PwithPostgresql`), `TimescaleTimeSeriesBackend.requirePostgresqlDriver` | `TimeSeriesBackendsTest.requirePostgresqlDriverSucceedsWhenOnTestClasspath`; `installDist` lib без `postgresql*.jar` |
| Simple-mode feedback (P20-001) | `UserFeedback`, `UiFeedbackRouter`, `ViewModeController`, `MainController`, `HostListPresenter`, `ProfileUiCoordinator` | `UiFeedbackRouterTest`, `ViewModeControllerTest`, `HostListPresenterTest.addHostValidationFailureCallsErrorFeedback` |
| Confirm delete host/profile (P20-002) | `ConfirmDialogs`, `HostListPresenter`, `ProfileUiCoordinator` | `HostListPresenterTest.removeHostCancelDoesNotMutate`, `removeHostOkDeletesSelectedHost`, `ProfileUiCoordinatorTest` |
| Dirty / unsaved (P20-003) | `ConfigDirtyState`, `ConfirmDialogs.confirmUnsaved`, `MainController`, `HostListPresenter`, `ProfileUiCoordinator` | `ConfigDirtyStateTest`, `ProfileUiCoordinatorTest` (Cancel/Save/Discard), `HostListPresenterTest.addHostMarksDirtyOnSuccess` |
| Route Diff removed (ex-P20-004) | — (UI/код видалено) | `RouteGraphPresenterTest.liveRedrawRendersWithoutDiffPanel` |
| Export from menu (P20-005) | `SessionExportUi`, `SessionReportExporter`, `MainController` | `SessionExportUiTest`, `SessionReportExporterTest.isHtmlReportMatchesHtmlExtensionsOnly`, `exportChoosesFormatByExtension`, `AppMenuDialogsTest` |
| Keyboard accelerators (P20-006) | `AppAccelerators`, `MainController`, `AppMenuDialogs` | `AppAcceleratorsTest`, `AppMenuDialogsTest` |
| Empty states (P20-007) | `EmptyStateHints`, `RouteHistoryPresenter`, `ViewModeController`, `MainController` | `EmptyStateHintsTest`, `RouteHistoryPresenterTest` (placeholders), `ViewModeControllerTest` |
| Self-check ProgressBar (P20-008) | `PresetSelfCheck`, `PresetSelfCheckUi`, `PingExpertDialog` | `PresetSelfCheckTest.reportsProgressAfterEachPreset`, `PresetSelfCheckUiTest.progressFractionAndStatusLine` |
| Wire log_aggregates (P20-009) | `AggregateTelemetryJob`, `TelemetryBus`, `TelemetryAttachment`, `TelemetrySettingsDialog` | `TelemetryBusTest.enabledAggregatesEmitRttAggregateOnClose`, `TelemetryAttachmentTest.attachEnablesAggregateJobWhenLogAggregatesTrue` |
| Profile params GUI (P20-010) | `ProfileParamsSettingsDialog`, `TracingProfile`, `MainController` | `ProfileParamsSettingsDialogTest`, `AppMenuDialogsTest` |
| Alerts settings GUI (P20-011) | `AlertsSettingsDialog`, `AlertConfig`, `MainController`, `AlertDispatchers` | `AlertsSettingsDialogTest`, `AppMenuDialogsTest` |
| ADR якісних алертів (P21-001) | `docs/ADR_ALERT_RULES.md`, `docs/en/ADR_ALERT_RULES.md`; related `ADR_ALERTS` | Doc parity; контракт lifecycle `endpoint_down` |
| AlertRuleEngine endpoint_down (P21-002) | `AlertRuleEngine`, `QualityAlertEvent`, `EndpointDownRuleConfig`, `MonitorService` | `AlertRuleEngineTest`, `MonitorServiceTest.dispatchesEndpointDownAfterConsecutiveUnreachablePolls` |
| latency_high (P23/P26-008) | `LatencyHighRuleConfig`, `AlertRuleEngine` (EWMA α=0.2), `MonitorService`, `AlertsSettingsDialog`, `PersistenceEventType.LATENCY_HIGH` | `AlertRuleEngineTest.latencyHigh*` / `latencyBaselineUsesEwma*`, `ProfilesConfigTest.saveAndReloadLatencyHighRules`, `AlertsSettingsDialogTest.buildConfigEnablesLatencyHighCriticalDefaults` |
| GUI paint baseline (P24-000) | `docs/ROADMAP.md` фаза 24; `.omx/plans/gui-architecture-perf-plan.md` | Doc parity; черга P24 відкрита |
| GraphCanvas invalidate (P24-001) | `GraphCanvas` | `GraphCanvasTest` (call-count resize); CHECKLIST native Windows smoke |
| GraphCanvas coalesce (P24-002) | `GraphCanvas` | `GraphCanvasTest` paint≤1 / pulse |
| GraphScene cache (P24-003) | `GraphCanvas`, `RouteGraphLayout` | `GraphCanvasTest` pan/zoom без rebuild |
| Graph paint cache (P24-004) | `GraphCanvas` | `GraphCanvasTest` hover/color |
| No forced window resize (P24-005) | `ViewModeController`, `PinguiApplication`, `HostListPresenter` | `ViewModeControllerTest.applyDoesNotChangeStageSizeAcrossModeToggle` + source guard |
| Window geometry persist (P24-006) | `WindowGeometry`, `WindowGeometryStore`, `ViewModeController`, `MainController`, `PinguiApplication` | `WindowGeometryTest` (fit W/H, ensure, divider, fillsVisualBounds); `WindowGeometryStoreTest`; старт Simple + demaximize/fit + floating save |
| GUI view components (P24-007) | `io.pingui.ui.view.*`, `MainController` | Presenter tests unchanged; `createScene` → `MainView.assemble` |
| CSS light theme (P24-008) | `UiPalette`, `pingui.css`, `MainView`, `GraphCanvas` | `UiPaletteTest` |
| Deferred startup I/O (P24-009) | `StartupBootstrap`, `MainController`, `PinguiApplication` | `StartupBootstrapTest` |
| ADR GUI paint (P24-010) | `docs/ADR_GUI_PAINT.md`, `docs/en/ADR_GUI_PAINT.md` | Doc parity; `GraphCanvasPerfTest` (100 drag ≤1 paint); CHECKLIST Extended+pan+route; NEXT=`DONE` |
| UI i18n runtime (P25) | `UiI18n`, `UiLocale`, `UiLocaleStore`, `messages_*.properties`, `MainView` Language menu | `UiI18nTest`; UI tests з UK locale |
| ADR i18n (P25) | `docs/ADR_I18N.md`, `docs/en/ADR_I18N.md` | User-facing locales only: USER_GUIDE + HOWTO + `README.<lang>` |
| Doc parity multi-locale (P25) | `scripts/check_doc_parity.py` | `test_doc_parity.py`; UK/EN full; stub locales = user docs |
| Hardening queue (P26) | ROADMAP фаза 26 closed: telemetry isolation, SQLite reopen, launchers, MainController/MonitorService split, JaCoCo packages, latency EWMA; [ADR_HARDENING.md](ADR_HARDENING.md) | P26-001…009 [x]; CHECKLIST § Hardening smoke |
| SQLite format normalize (P27) | schema v5–v7: telemetry columns SSOT; typed `persistence_event`; normalized `host_session` | Java-only; no legacy migrate (delete `.db`); [x] у черзі |
| SQLite schema evolution (P30) | schema v8–v12 complete | P30-006 [x]; NEXT→**P31-001** |
| GUI information hierarchy (P31) | a11y [x] | [pingui-evo-gui.md](pingui-evo-gui.md); P31-007 [x]; фаза закрита |
| Stabilization MTR/history (P32) | phase closed [x] | [pingui-stabilization.md](pingui-stabilization.md) — **архів**; P32-008 [x] |
| Correctness MTR/projection (P33) | P33-001…008 [x]; phase closed | [pingui-correctness.md](pingui-correctness.md) — архів |
| Correctness follow-up (P34) | P34-001…010 [x]; phase closed | [pingui-route-persistence.md](pingui-route-persistence.md) — **архів**; soak/fault matrix |
| Unattended NOC (P35) | closed P35-001…010 [x] | [pingui-unattended.md](pingui-unattended.md) |
| GeoIP / IP metadata (P36) | NEXT=**DONE**; P36-001…012 [x] | [pingui-geoip.md](pingui-geoip.md) |
| TRACE real target identity (P35-001) | `TraceTargetIp`, `ProcessRouteProbe`, `RouteChangeDetector.targetReached` | `TraceTargetIpTest`, `RouteChangeDetectorTest.targetReachedFalseWhenOnlyIntermediateRouterReachable` |
| MTR TARGET_UNKNOWN scope (P35-002) | `PollSampleScope.UNSAMPLED`, `RoutePoller.pollHostMtr`, `MtrProbe` backoff | `RoutePollerTest.pollHostMtrTargetUnknownIdleUsesUnsampledScope`, `MtrProbeTest.rediscoveryEntersBackoffThenRetries` |
| Loss window semantics (P35-003) | `HopProbeStats` attempt window, `HopStats.lossPctInWindow` | `HopStatsTest.lossUsesSlidingWindowNotLifetimeCounters`, `lossInWindowRequiresTwoProbes` |
| Timeout ↔ target hop (P35-004) | `CompletedPoll.terminalHop`, `resolveKnownTargetHop`, `MonitorService.setTargetHopLookup` | `CompletedPollTest.terminalHopAttributesTimeoutByFreshHopNotStarIp`, `successProjectsTimeoutLossUsingFreshHop` |
| DNS-control bounded dispatcher (P35-005) | `DnsControlDispatcher`, `DnsOpsSnapshot`, `MonitorService.observeDnsControl` | `DnsControlDispatcherTest.coalescesConcurrentSubmitsForSameHost`, `rejectsWhenOuterQueueIsFull` |
| MTR invalidate on DNS change (P35-006) | `DnsControlEvent.isAddressSetChange`, `MonitorService.invalidateHostAfterDnsAddressChange` | `DnsAddressChangeInvalidationTest.pollPathDnsChangeInvalidatesMtrTarget`, `applyDnsControlEventChangeInvalidatesButOkDoesNot` |
| Unified SQLite persistence (P35-007) | `PollPersistenceBatch`, `SessionPersistenceWriter.offerPollHistory`, `PollResultEffects.recordCompletedPoll` | `PollHistoryPipelineTest.offerPollHistoryWritesRouteAndPollResultInOneTransaction`, `recordCompletedPollDoesNotBlockCallerOnSlowApplier` |
| Route identity FSM (P34-001) | `RouteIdentity`, `CandidateRouteFsm`, `RouteChangeDetector`, `RoutePoller`, `RouteSignature` | `RouteIdentityTest`, `CandidateRouteFsmTest`, `RouteChangeDetectorTest`, `RoutePollerTest.pollHostMtrConfirmsRouteChangeOnlyAfterTarget`, `SessionDatabaseRouteTest.transientTimeoutDoesNotCreateNewRouteRow`, `RouteSignatureTest.observeRouteKeepsSignatureAlignedWithHopsJson` |
| MTR target-unknown (P34-002) | `MtrProbe`, `MtrProbeState.Phase.TARGET_UNKNOWN`, bounded rediscovery | `MtrProbeTest.maxHopsExhaustedWithoutTargetEntersTargetUnknown`, `allTimeoutsExhaustionDoesNotClaimTargetSampled`, `boundedRediscoveryFindsTargetAfterExhaustion`, `rediscoveryEntersBackoffThenRetries` |
| Endpoint current vs history (P34-003) | `HostNetworkStateClassifier.endpoint` | `HostNetworkStateClassifierTest.currentTimeoutIsDownEvenWithHealthyHistory`, `SessionStoreTest.timeoutAfterSuccessHistoryIsEndpointDown`, `HostItemMetricsTest.stateGlyphReflectsAvailability` |
| Persistence lanes (P34-004) | `SessionPersistenceWriter` control/coalesce/telemetry | `SessionPersistenceWriterTest.telemetryOverflowDoesNotDropDelete`, `telemetryOverflowDoesNotDropRename`, `coalescesSaveHostToLatestSnapshot`, `closeStopsWorkerBeforeReturning`, `closeDoesNotCallerDrainWhileStuckWorkerAlive` |
| Immutable CompletedPoll (P34-005) | `CompletedPoll`, `MonitorLifecycle`, GUI/daemon parity | `CompletedPollTest.guiAndDaemonListenersShareSamePollResultWhenUsingCompletedPoll`, `recordCompletedPollDoesNotTouchSessionStore` |
| loss/jitter/rollup (P34-006) | `PollResultEffects`, rollup availability | `PollResultEffectsTest` (loss NULL / jitter window / target_sampled) |
| Bounded DNS + ops (P34-007) | `BoundedForwardDnsLookup`, `DnsOpsStats`, App Status, `/ops`, Prometheus | `BoundedForwardDnsLookupTest`, `AppStatusFormatTest.monitoringAppendsDnsPressure`, `ReadOnlyApiContractTest.opsDocumentExposesDnsCounters`, `PrometheusExporterTest.scrapeIncludesLiveDnsOpsSupplier` |
| v12 migration repair (P34-008) | `SchemaManager.migrateV12ToV13`, `repairPollResultProbeErrorTriState`, CLI `--repair-poll-result` | `SessionDatabaseMetricRollupTest.migratesV12PollResultAndRollupToV14`, `repairsLegacyProbeErrorTriStateOnAlreadyV14Db`, `PinguiApplicationTest.parseOptions_repairPollResult*` |
| Python compatibility (P34-009 / P35-010) | `src/pingui/` bugfix-only lock; idempotent close; no DB close under live worker | `test_version.py`, `test_session_db.py`, `test_daemon_runner.py`, `test_monitor_telemetry.py` (stuck close) |
| Soak/docs sync (P34-010) | regression matrix + phase 34 closed | [pingui-route-persistence.md](pingui-route-persistence.md) § matrix; README/ROADMAP |
| Runtime hardening follow-up (P28) | SinkRegistry hang [x]; inFlight before pool [x]; Python schema `!=` gate [x] | фаза 28 closed |
| Diagnostic evolution (P29) | multi-host correlation [x]; incident timeline [x]; alert silence [x]; DNS control [x]; TCP connect [x] | NEXT=`DONE`; Java-first |
| TCP connect (P29-005) | `TcpEndpoint`, `TcpConnectProbe`, `HostProbeMode.TCP_CONNECT`, `RoutePoller.pollHostTcpConnect` | `TcpEndpointTest`, `TcpConnectProbeTest`, `RoutePollerTcpConnectTest`, `ProfilesConfigTest.loadTcpConnect*` |
| DNS control (P29-004) | `DnsControl`, `DnsControlTracker`, `PersistenceEventWriter.writeDnsChange`, `MonitorService.observeDnsControl` | `DnsControlTest`, `PersistenceEventWriterTest.writesDnsChange*`, `IncidentTimelineBuilderTest.includesDnsChange*` |
| Alert silence (P29-003) | `AlertSilenceConfig`, `PollResultEffects`, `AlertsSettingsDialog`, YAML `alerts.silence` | `AlertSilenceConfigTest`, `ProfilesConfigTest.loadAndSaveAlertSilence`, `PollResultEffectsTest.silence*` |
| Incident timeline (P29-002) | `IncidentTimelineBuilder`, `listHostEvents`, `PROBLEM_ACK`, Extended history | `IncidentTimelineBuilderTest`, `RouteHistoryPresenterTest`, `PersistenceEventWriterTest` |
| Multi-host problem correlation (P29-001) | `ProblemCorrelator`, `ProblemCorrelation`, `MonitorService.correlateActiveProblems`, `ProblemDetailsDialog` | `ProblemCorrelatorTest`, `MonitorServiceTest.correlateActiveProblems*`, `ProblemDetailsDialogTest` |
| YAML/GUI alerts.rules (P21-003) | `AlertConfig`, `EndpointDownRuleConfig`, `ProfilesConfig`, `AlertsSettingsDialog`, `MonitorLifecycle` | `ProfilesConfigTest`, `AlertsSettingsDialogTest`, `AppMenuDialogsTest` |
| Host problem indicator ADR (P22-001) | `docs/ADR_HOST_PROBLEM_INDICATOR.md` | docs review / ROADMAP P22 |
| HostProblemSummary (P22-002) | `AlertRuleEngine`, `HostProblemSummary`, `MonitorService` | `AlertRuleEngineTest`, `MonitorServiceTest` |
| endpoint_down SQLite (P22-003) | `PersistenceEventType`, `PersistenceEventWriter`, `MonitorService` | `PersistenceEventWriterTest`, `MonitorServiceTest` |
| Host problem icon (P22-004) | `HostItem`, `HostListCell`, `ProblemDetailsDialog`, `HostListPresenter` | `ProblemDetailsDialogTest`, `HostItemProblemTest` |
| Session DB auto-name (P22-005) | `LocalIpv4`, `SessionDbAutoName`, `PersistenceSettingsDialog` | `LocalIpv4Test`, `SessionDbAutoNameTest` |
| Graph UX (P20-012) | `GraphCanvas`, `RouteGraphInteraction`, `RouteGraphLayout`, `MainController` | `RouteGraphInteractionTest`, `RouteGraphLayoutTest`, `AppMenuDialogsTest` |
| Python persistence events (PY-P11) | `persistence/policy.py`, `persistence/events.py`, `session_db.py`, `__main__.py` | `test_persistence_events.py` |
| Route-change alerts | `RouteChangeEvent`, `AlertDispatcher`, `AlertDispatchers`, `WebhookAlertDispatcher`, `DesktopAlertDispatcher`, `DesktopAlertSink`, `JavaFxDesktopAlertSink` (one popup per host), `AlertRateLimiter`, `RouteChangeNotifier` | `RouteChangeEventTest`, `MonitorServiceTest.dispatchesAlertOnRouteChange`, `WebhookAlertDispatcherTest`, `DesktopAlertDispatcherTest`, `JavaFxDesktopAlertSinkTest`, `AlertRateLimiterTest`, `AlertDispatchersTest`, `ProfilesConfigTest.loadAlertsSection` |
| Session metrics (P33-002/003) | `SessionStore` + `SessionPersistenceWriter`, `HostTargetStats`, `HostNetworkStateClassifier` | `SessionStoreTest`, `SessionPersistenceWriterTest`, `HostNetworkStateClassifierTest`, `HopStatsTest` |
| SQLite session (P11… / P32-004 / P33-007) | `SessionDatabase` v14 (migrate 12→13→14); chunked `PollResultRetentionJob` | `SessionDatabaseMetricRollupTest`, `PollResultRetentionJobTest` |
| Persistence wire (P11-011) | `SessionStore`, `PersistenceEventWriter`, `MonitorService` | `SessionStorePersistenceTest`, `PersistenceEventWriterTest`, `MonitorServiceTest.persistsRouteChangeAndProbeErrorEvents` |
| CLI `--session-db` (P11-012) | `PinguiApplication`, `AppOptions`, `MainController` | `PinguiApplicationTest.parseOptions_sessionDbPath` |
| Persistence policy (P11-013) | `PersistencePolicy`, `PersistencePolicyHolder`, `PersistenceEventWriter`, `MonitorService` | `PersistencePolicyTest`, `PersistencePolicyHolderTest`, `PersistenceEventWriterTest`, `MonitorServiceTest.appliesPersistencePolicyAfterPollCycle` |
| Persistence GUI + YAML (P11-014…015) | `PersistenceSettingsDialog`, `PersistenceEventsConfig`, `CliPersistenceOverrides`, `ProfilesConfig` | `PersistencePolicySupportTest`, `ProfilesConfigTest.loadPersistenceEventsSection`, `PinguiApplicationTest.parseOptions_noPersistRouteChange` |
| Route history UI (P11-020…021) | `RouteHistoryPresenter`, `RouteGraphPresenter`, `SessionDatabase.listEvents` | `SessionDatabaseTest.listRouteChangeEventsFiltersByHostAndTime`, `RouteHistoryPresenterTest` |
| Graph host source (stale replay) | `RouteGraphPresenter`, `MainController.viewHost` | `RouteGraphPresenterTest.staleReplayForOtherHostFallsBackToLiveSelection` |
| Session export (P11-030) | `SessionReportExporter`, `PinguiApplication.runExportReport` | `SessionReportExporterTest`, `SessionDatabaseTest.listHostsReturnsSortedNames`, `PinguiApplicationTest.parseOptions_exportReportPath` |
| GUI SQLite connection (P11-016) | `PersistenceConfig`, `SessionDbResolver`, `PersistenceSettingsDialog`, `MainController` | `SessionDbResolverTest`, `ProfilesConfigTest.loadPersistenceSessionDbSection` |
| Hop stats labels from history (P11-040) | `SessionStore`, `PingColor`, `RouteGraphPresenter` | `SessionStorePersistenceTest.hopStatsPersistAcrossReopen`, `PingColorTest.nodeLabelIncludesLossSuffixNotJitter` |
| Graph tile clip/ellipsis | `GraphCanvas.ellipsize`, compact `PingColor`/`HopGeoLabels` | `GraphCanvasTest.ellipsizeKeepsShortTextAndTruncatesLong`, `PingColorTest`, `HopGeoLabelsTest.compactLineOmitsOrganization` |
| Default target ping + baseline history | `DefaultTargetPingEnricher`, `MonitorService`, `RouteHistoryItem` | `DefaultTargetPingEnricherTest`, `MonitorServiceTest.persistsBaselineRouteChangeOnFirstPoll` |
| Java headless daemon (P12) | `DaemonRunner`, `DaemonPidFile`, `PinguiApplication` | `DaemonPidFileTest`, `PinguiApplicationTest` daemon/stop/status |
| SQLite disk/retention (P11-050) | `docs/DEPLOYMENT.md` | Manual smoke; purge via GUI; no auto-TTL on `host_session` |
| Raw ICMP packet | `IcmpPacket`, `IcmpV6Packet` | `IcmpPacketTest`, `IcmpV6PacketTest` |
| Expert ping flags | `PingExpertValidator`, `ProcessExpertPing`, `ProcessHostPing`, `ExpertPingArgs`, `HostAddressResolver`, `ProfilesConfig` | `PingExpertValidatorTest` (`-I` sanitize), `ExpertPingArgsTest`, `ProcessExpertPingTest` (`-n`/`-H`), `ProcessHostPingTest` (Mac resolve), `ProfilesConfigTest` (YAML excluded args), `ExpertPingUiRulesTest`, `HostAddressResolverTest`, `PingTargetResolverTest` |
| Dual-stack AUTO probe | `DualStackRouteProbe`, `RouteProbeFactory`, `AddressFamilyPolicy` | `DualStackRouteProbeTest`, `AddressFamilyPolicyTest` (v6→process, align hop AF, invalid fail-closed) |
| Host poll liveness counters | `HostPollCounters`, `HostRegistry`, `MonitorService`, `HostItem`, `HostListPresenter` | `HostPollCountersTest`, `HostRegistryTest.pollCounters*`, `HostItemMetricsTest`, `MonitorServiceTest.pollCounters*` |
| GUI / MonitorService | `MainController`, `MonitorService` | *(manual / TestFX — backlog)* |
| UI coordinators | `ProfileUiCoordinator`, `HostListPresenter`, `MonitorLifecycle`, `ViewModeController`, `RouteGraphPresenter` | `./gradlew check`; B-035 manual smoke |
| CI gate | `.github/workflows/java.yml` | `./gradlew check` (ubuntu + windows jobs block merge; Monocle headless for FX UI tests) |
| Windows CI blocking (P19-002) | `.github/workflows/java.yml` `check-windows` | No `continue-on-error`; both matrix jobs required on `main`/`beta` |
| Doc parity UK/EN | `scripts/check_doc_parity.py` | `python3 scripts/check_doc_parity.py` (CI + `./scripts/ci_venv.sh`) |
| JaCoCo coverage | `build.gradle.kts` `jacocoTestCoverageVerification` | PACKAGE gates config/probe/monitor ≥85%, telemetry ≥80%, persistence ≥75%; BUNDLE ≥80%; UI excluded |
| Static imports | `config/checkstyle/checkstyle.xml` | `./gradlew checkstyleMain` / `checkstyleTest` |

**Прогін локально:** `cd java && ./gradlew check`

**CI:** push/PR на `main` / `beta` → workflow [Java CI](../.github/workflows/java.yml)

Фікстури trace: `java/src/test/resources/trace/`

---

## Фаза 16 — Телеметрія (огляд bus → sinks)

Потік: **Monitor / jobs** → `TelemetryBus` → `SinkRegistry` → sinks. Скрап Prometheus і webhook alerts ідуть через sink-адаптери (P16-050/051), без dual-emit з MonitorService.

| Шар | Модулі | Покриття |
|-----|--------|----------|
| Моделі + імена | `MetricSample`, `TelemetryEvent`, `MetricNames` | `MetricSampleTest`, `TelemetryEventTest`, `MetricNamesTest` (+ Python `test_telemetry_models.py`, `test_metric_names.py`) |
| Bus / registry | `TelemetryBus`, `DropPolicy`, `SinkRegistry`, `NoOpTelemetrySink` | `TelemetryBusTest`, `SinkRegistryTest` |
| Wire від poll | `MonitorService.setTelemetryBus` | `MonitorServiceTelemetryTest` (+ `test_monitor_telemetry.py`) |
| Local sinks | `SqliteTelemetrySink`, `JsonlRotateSink`, `TelemetryRetentionJob`, `TelemetryDump` | `SqliteTelemetrySinkTest`, `JsonlRotateSinkTest`, `TelemetryRetentionJobTest`, `TelemetryDumpTest` |
| LOG sinks | `SyslogSink`, `GelfSink`, `LokiPushSink`, `SinkConfig`, `AggregateTelemetryJob` | `SyslogSinkTest`, `GelfSinkTest`, `LokiPushSinkTest`, `SinkConfigTest`, `AggregateTelemetryJobTest`, `SyslogGelfContractTest` |
| Config / CLI | `TelemetryConfig`, `ProfilesConfig`, `CliTelemetryOverrides` | `ProfilesConfigTest.loadTelemetry*`, `PinguiApplicationTest.parseOptions_telemetry*`, `TelemetryConfigRedactionTest` (+ `test_telemetry_config.py`) |
| Bridge sinks | `WebhookTelemetrySink`, `PrometheusTelemetrySink`, `InfluxTelemetrySink`, `OtlpHttpTelemetrySink` | `WebhookTelemetrySinkTest`, `PrometheusTelemetrySinkTest`, `OtlpHttpTelemetrySinkTest`, `test_influx_telemetry_sink.py`; `MonitorServiceTest.updatesPrometheusViaTelemetrySinkOnPoll` |
| Docs | CONFIGURATION § telemetry, DEPLOYMENT § LOG-server | `scripts/check_doc_parity.py` |

Рядки P16-001…070 у таблиці вище — детальна матриця ТЗ → клас → тест.

---

## Python (`beta`)

Матриця «модуль → тести» для Python-редакції (**legacy / bugfix-only**, P32-008 / P34-009). Не додавати фічі / schema evolution тут — лише bugfix і безпека; канон — Java.

| Модуль / ТЗ | Клас / модуль | Тести |
|-------------|---------------|-------|
| YAML hosts (IPv4/IPv6) | `config.py` | `test_config.py`, `test_config_resolve.py` |
| ICMP probe + v6 process trace | `icmp/raw_socket.py`, `icmp/tracer.py`, `icmp/process_tracer.py` | `test_raw_socket.py`, `test_process_tracer.py`, `contract/test_tracer.py`, `integration/test_tracer_network.py` |
| Polling / route change | `monitor/polling.py`, `route_change.py` | `test_polling.py`, `test_route_change.py`, `test_route_history.py` |
| Session store | `monitor/session_store.py` | `test_session_store.py`, `contract/test_worker_store.py` |
| Monitor loop | `monitor/monitor_loop.py` | `test_monitor_loop.py` |
| Daemon runner | `monitor/daemon_runner.py` | `test_daemon_runner.py` |
| Alert dispatcher | `monitor/alert_dispatcher.py` | `contract/test_alert_webhook.py` |
| Alert rate limit | `monitor/alert_rate_limiter.py` | `test_alert_rate_limiter.py` |
| Desktop notifier | `monitor/desktop_notifier.py` | `test_desktop_notifier.py` |
| Route change event | `models.py` (`RouteChangeEvent`) | `test_route_change_event.py` |
| Hop stats | `monitor/hop_stats.py` | `test_hop_stats.py` |
| Worker | `monitor/worker.py` | `test_worker.py`, `integration/test_worker_run.py` |
| SQLite persistence | `persistence/session_db.py` (schema v4; idempotent close) | `test_session_db.py` |
| Package version | `__init__.__version__` ↔ `pyproject` | `test_version.py` |
| Time-series | `persistence/timeseries/` | `test_timeseries.py` |
| Telemetry models | `models.py` (`MetricSample`, `TelemetryEvent`) | `test_telemetry_models.py` |
| Telemetry YAML | `telemetry_config.py` | `test_telemetry_config.py` |
| Monitor → bus emit | `telemetry_emit.py`; `monitor_loop.py` | `test_monitor_telemetry.py` |
| Metric names | `metric_names.py` | `test_metric_names.py` |
| Influx TelemetrySink | `persistence/timeseries/influx_telemetry_sink.py` | `test_influx_telemetry_sink.py` |
| Export reports | `export/session_report.py` | `test_session_export.py`, `test_main_export.py` |
| GeoIP | `geoip/country.py`, `map_builder.py` | `test_geoip_country.py` (v4/v6/LAN), `test_geo_map.py` |
| GUI | `ui/main_window.py`, `graph_canvas.py` | `test_graph_canvas.py`, `integration/test_ui_smoke.py` |
| CLI entry | `__main__.py` | `test_main.py`, `test_main_cli_validation.py`, `test_main_export.py`, `test_main_subcommands.py`, `test_main_dispatch.py` |
| Import graph | `scripts/check_imports.py` | `python scripts/check_imports.py` |
| Doc parity UK/EN | `scripts/check_doc_parity.py` | `test_doc_parity.py`, CI |
| CI gate Python | `scripts/ci_venv.sh`, `.github/workflows/ci.yml` | `./pingui.sh --deploy` або `bash scripts/ci_venv.sh` |

**Прогін локально (Python):** `bash scripts/ci_venv.sh` або `./pingui.sh --deploy`
