# Changelog

> **Мова:** Українська · [English](docs/en/README.md#documentation) *(English docs index)*

Формат базується на [Keep a Changelog](https://keepachangelog.com/uk/1.1.0/).
Версіонування: [Semantic Versioning](https://semver.org/lang/uk/).

## [Unreleased]

### Fixed

- **Graph hop tiles:** компактний лейбл (`Hop N · RTT` / IP / `US · ASnn`) без rDNS/org; `GraphCanvas` clip + ellipsis; деталі в tooltip.
- **Expert ping safety (CR-A):** YAML `ping_expert.args` валідується через `PingExpertValidator` на load; argv без одночасних `-n`/`-H`; AF mismatch у chain enrich → timeout hop, не abort poll worker.
- **Expert ping safety (CR-B):** Mac path використовує `PingTargetResolver`; `-I` TEXT sanitize (no leading `-`/whitespace); `DualStackRouteProbe` fail-closed на invalid target.
- **IPv6 AF policy (CR-C):** `AddressFamilyPolicy` — спільний AF для Trace/AUTO/Expert; chain enrich вирівнює `-4`/`-6` за hop literal; ADR_IPV6 AF matrix.

### Added

- **P36 NEXT activated:** ROADMAP **NEXT = P36-001** (GeoIP / IP metadata: offline MMDB + YAML override); черга P36-001…012; [pingui-geoip.md](docs/pingui-geoip.md).
- **P35 NEXT activated:** ROADMAP **NEXT = P35-001** → **DONE** після P35-001…010; черга P35-001…010; [pingui-unattended.md](docs/pingui-unattended.md).
- **P34 NEXT activated:** ROADMAP **NEXT = P34-001** (Correctness follow-up: route / target / persistence); черга P34-001…010; [pingui-route-persistence.md](docs/pingui-route-persistence.md). `beta`≡`main@45374cc`.
- **P33 NEXT activated:** ROADMAP **NEXT = P33-001** (Correctness: MTR / projection / side-effects); черга P33-001…008; [pingui-correctness.md](docs/pingui-correctness.md). `beta` синхронізовано з `main@28bdb41`.
- **P32 NEXT activated:** ROADMAP **NEXT = P32-001** (Stabilization: MTR freshness / history / side-effects); черга P32-001…008; [pingui-stabilization.md](docs/pingui-stabilization.md).
- **P31 NEXT activated:** ROADMAP **NEXT = P31-001** (GUI information hierarchy); черга P31-001…007; evo [pingui-evo-gui.md](docs/pingui-evo-gui.md).

### Changed

- **P36-012 — Legacy/docs close:** видалено `GeoCountry`/`AsnLookup`/`AsnInfo`; `MergingIpMetadataProvider` + ASN hints у bootstrap; Python не розширено; фаза 36 **NEXT=DONE**.
- **P36-011 — GeoIP fault/concurrency:** hard `resolve` lookup timeout (commonPool); stall proofs for `cached`/`offer`/`HopGeoLabels`; NEXT→**P36-012**.
- **P36-010 — GeoIP observability:** `GeoIpOpsStats` on `GET /ops`, Prometheus (`pingui_geoip_*`), App Status pressure line; NEXT→**P36-011**.
- **P36-009 — Event/API/export enrichment:** `RouteGeoEnrichment`; `GET /routes/{host}?include=geo`; webhook/persist `geo_diff`/`asn_diff`; CLI `--export-geo`; NEXT→**P36-010**.
- **P36-008 — GeoIP GUI:** `HopGeoLabels` + cache-only `PingColor`; tooltip details; geographic route strip; NEXT→**P36-009**.
- **P36-007 — GeoIP bootstrap/CLI:** `--geoip-db` / `--geoip-asn-db` + `IpMetadataBootstrap` (fail-fast на explicit broken MMDB; YAML-only без MMDB); `--asn-timeout-ms` deprecated; NEXT→**P36-008**.
- **P36-006 — Bounded enrichment service:** `IpMetadataService` (YAML→MMDB→NONE, LRU+negative cache, offer/dedupe, atomic reload) + `GeoIpOpsStats`; NEXT→**P36-007**.
- **P36-005 — MMDB City/Country + ASN:** `MmdbIpMetadataProvider` на офіційному `geoip2` `DatabaseReader`; type + build epoch; SPECIAL без країни; NEXT→**P36-006**.
- **P36-004 — YAML override provider:** `YamlIpMetadataOverrides` — legacy `CIDR: ISO` + extended mapping (city/coords/ASN); longest-prefix; NEXT→**P36-005**.
- **P36-003 — Special-IP classification:** `IpAddressClassifier` (RFC1918/ULA/CGNAT/documentation/…); `GeoCountry` не дає країну для SPECIAL; IPv4-mapped literals; NEXT→**P36-004**.
- **P36-002 — IpMetadata + provider contract:** `IpMetadata` / `IpMetadataProvider` / `EmptyIpMetadataProvider`; nullable geo fields; IPv4/IPv6 literals; NEXT→**P36-003**.
- **P36-001 — GeoIP contract + country hints:** зафіксовано Java-only / offline-only / no probe blocking; `GeoCountry` позиціоновано як country hints; прибрано грубі `/8` і `2001:db8::/32→US` з defaults; NEXT→**P36-002**.
- **P35-010 — Python lifecycle harden:** `QueueTelemetryEmitter.close` не drain-ить на caller при живому worker; daemon/GUI не закривають DB/sink під живим monitor; фаза 35 **NEXT=DONE**.
- **P35-009 — route signature ≡ hops_json:** `RouteSignature.stabilize` — єдине hop-indexed джерело для signature і persisted hops_json; `fromHops` більше не вигадує hop-и поза snapshot; NEXT→**P35-010**.
- **P35-008 — stuck-writer fault test:** `SessionPersistenceWriter.close` більше не викликає caller-side `drainRemaining` поки worker живий; тест `closeDoesNotCallerDrainWhileStuckWorkerAlive`; NEXT→**P35-009**.
- **P35-007 — unified SQLite persistence:** `PollPersistenceBatch` + control-lane `offerPollHistory`/`offerJdbc`; probe thread більше не блокується sync JDBC для poll_result/events/route; NEXT→**P35-008**.
- **P35-006 — MTR invalidate on DNS change:** підтверджений address-set `change` скидає MTR targetIp, candidate route і latency baseline; NEXT→**P35-007**.
- **P35-005 — DNS-control bounded dispatcher:** `DnsControlDispatcher` — bounded outer queue + AbortPolicy, coalesce ≤1 pending/host; `/ops`+Prometheus `dns_control` / `pingui_dns_control_*`; NEXT→**P35-006**.
- **P35-004 — timeout ↔ target hop:** `CompletedPoll.terminalHop` атрибує timeout за `freshHop`/`knownTargetHop`, не за IP `*`; `MonitorService`/`MonitorLifecycle` передають session `lastTargetHop`; NEXT→**P35-005**.
- **P35-003 — loss window semantics:** sliding attempt window (≤50) у `HopProbeStats`; `poll_result`/UI loss більше не session-lifetime cumulative; loss=NULL при <2 probes у вікні; NEXT→**P35-004**.
- **P35-002 — MTR TARGET_UNKNOWN scope + rediscovery:** `PollSampleScope.UNSAMPLED` замість FULL при `probedHop<1`; burst rediscovery + capped exponential poll-backoff (не вічний idle); без downtime з UNKNOWN; NEXT→**P35-003**.
- **P35-001 — TRACE real target identity:** `TraceTargetIp` (header/literal/resolve); `ProcessRouteProbe` більше не бере last reachable hop; `RouteChangeDetector.targetReached` без fallback на останній router; NEXT→**P35-002**.
- **P34-010 — soak/docs sync + phase close:** regression/soak–fault matrix (8 сценаріїв → тести); rename control-lane під overflow; ROADMAP **NEXT=DONE** (фаза 34 closed); `main`≡`beta`.
- **P34-009 — Python compatibility edition:** bugfix-only lock у docs; `__version__`↔`pyproject` 0.2.0; ідемпотентний `SessionDatabase.close` + daemon `atexit` cleanup; NEXT→**P34-010**.
- **P34-008 — v12 migration repair:** `migrateV12ToV13` backfill для probe-error → `target_sampled=0`/`reachable=NULL`; ідемпотентний repair на RW open + CLI `--repair-poll-result`; NEXT→**P34-009**.
- **P34-007 — bounded DNS + ops counters:** `BoundedForwardDnsLookup` — bounded queue + AbortPolicy, coalesce per host, `DnsOpsStats`; counters у App Status / `GET /ops` / Prometheus (`pingui_dns_*`); NEXT→**P34-008**.
- **P34-006 — loss/jitter/rollup:** `poll_result.loss` NULL до вікна ≥2 probes; jitter = stddev RTT-вікна; rollup availability лише з `target_sampled`; NEXT→**P34-007**.
- **P34-005 — immutable CompletedPoll:** probe-thread `poll_result` до SessionStore/FX mutation; GUI≡daemon через спільний `MonitorLifecycle`; NEXT→**P34-006**.
- **P34-004 — reliable persistence lanes:** control (delete/rename/barrier) без drop; coalesced SaveHost; lossy telemetry; `close()` join до stop worker; barrier не завершує `awaitIdle`, доки sibling-lanes не порожні (fix: timed `poll` обходив drain); NEXT→**P34-005**.
- **P34-003 — current endpoint vs history:** live target timeout → `EndpointState.DOWN` навіть при здоровому історичному avg/loss; NEXT→**P34-004**.
- **P34-002 — MTR target-unknown / exhaustion:** `targetHop` лише після real target match; фаза `TARGET_UNKNOWN`; bounded rediscovery (max 5); без `target_sampled` до ідентифікації; NEXT→**P34-003**.
- **P34-001 — route identity + candidate FSM:** hop-indexed `RouteIdentity`; `CandidateRouteFsm` (active/candidate, confirm до target); TRACE transient `*` ≠ change; MTR — один event після confirmation; `RouteSignature` `N=ip` + last-known fill; NEXT→**P34-002**.
- **P33-008 — docs / branch sync + phase close:** фази/NEXT/`main`≡`beta` узгоджені; архівні notes P32+P33; ROADMAP **NEXT=DONE** (фаза 33 closed).
- **P33-007 — DB migrate + chunked retention:** in-place **v12→v13→v14**; `PollResultRetentionJob` порціями (default 500); NEXT→**P33-008**.
- **P33-006 — webhook lifecycle:** bounded `ArrayBlockingQueue` + AbortPolicy + `rejectedCount`; `AlertDispatcher` closeable; close on replace/`MonitorService.close`; NEXT→**P33-007**.
- **P33-005 — latency baseline reset:** EWMA скидання на confirmed route change і `setHostProbeMode`; перший RTT на новому шляху — warm-up без false `latency_high`; NEXT→**P33-006**.
- **P33-004 — poll_result tri-state:** monitor/DNS/internal error → `target_sampled=false`, `reachable=null` (не downtime); target timeout лишається sampled+unreachable; NEXT→**P33-005**.
- **P33-003 — SessionStore bounded persistence writer:** SQLite/TS off FX/probe via `SessionPersistenceWriter`; sync in-memory + `snapshot()` API; drop counter; NEXT→**P33-004**.
- **P33-002 — MTR/projection semantics:** authoritative `routeChanged` у `SessionStore.applyPollSnapshot`; `targetStats` / classifier за `targetIp`+`targetHop` (не last hop discovery); NEXT→**P33-003**.
- **P33-001 — MTR stable `targetHop` / monitoring span:** cursor обертається в `1..targetHop` (не reachable-prefix); intermediate timeout не пропускає target; target slot за номером hop; NEXT→**P33-002**.
- **P32-008 — SessionDatabase split + phase close:** facade `SessionDatabase` + `SchemaManager` / `SessionStateRepository` / `HistoryRepository` / `DbCommit`; Java канон, Python bugfix-only; фаза 32 **closed**.
- **P32-007 — runtime i18n + a11y leftovers:** `configureOnce`/`retranslate`; problemsFirst keyboard; bundle key parity + без дубля `history.initial_route`; NEXT→**P32-008**.
- **P32-006 — alert lifecycle vs delivery:** FIRING/RESOLVED завжди з engine; silence/cooldown лише delivery (`QualityAlertDelivery`); pending notify після expiry один раз; NEXT→**P32-007**.
- **P32-005 — bounded side-effect consumers:** `BoundedForwardDnsLookup` (executor+timeout+TTL cache); async webhook posts; `applyPollSnapshot` / deferred persist; `ensureHostExists` без повного `load()`; NEXT→**P32-006**.
- **P32-004 — schema v14 rollup + atomic retention:** additive `*_samples`/`*_sum` у `metric_rollup` (avg на читанні); retention в одній транзакції; migrate **v13→v14**; NEXT→**P32-005**.
- **P32-003 — structured PollResult + TCP outcomes:** `ProbeOutcome` SUCCESS/TIMEOUT/REFUSED/DNS_ERROR/NETWORK_ERROR; `loss=NULL` без вимірювання; jitter лише з RTT series; schema **v13** (`probe_outcome`, `target_sampled`); NEXT→**P32-004**.
- **P32-002 — MTR concurrency / lifecycle:** `ConcurrentHashMap` + generation token у `MtrProbe`; clear на remove/rename; NEXT→**P32-003**.
- **P32-001 — MTR freshness / topology:** лише `freshHopSample` оновлює hop/telemetry; endpoint/`poll_result` лише при target sampled; discovery/timeout ≠ route change; NEXT→**P32-002**.
- **P31-007 — accessibility pass:** іконки станів + text tooltips/a11y names; contrast severity; focus ring; NEXT→**DONE** (фаза 31).
- **P31-006 — app status area:** durable Monitoring summary + transient ops line + progress/cancel; feedback no longer wipes monitoring; NEXT→**P31-007**.
- **P31-005 — host list navigation:** text filter, sort (config/severity/RTT/loss/last change), problems-first, header counters, persisted prefs; NEXT→**P31-006**.
- **P31-004 — severity model:** Critical/Warning/Notice/Info/Muted → row color, badge, timeline glyph, desktop alert title; red only for Critical; NEXT→**P31-005**.
- **P31-003 — host inspector:** компактна панель у Extended (metrics/last poll/route/problem + copy/ack/diagnostics); NEXT→**P31-004**.
- **P31-002 — endpoint vs route states:** незалежні Endpoint (UP/DEGRADED/DOWN/UNKNOWN) і Route (STABLE/CHANGED/INCOMPLETE/NOT TRACED); PING_ONLY/TCP → NOT TRACED без помилкового ✕; NEXT→**P31-003**.
- **P31-001 — unified host row:** колонки `[state] name RTT loss mode [problem]`; фіксована висота 36px; poll/RTT/tags у tooltip; NEXT→**P31-002**.
- **P30-006 — export reliability:** `SessionDatabase.readOnly` for export/dump; CLI `--integrity-check`; backup note in DEPLOYMENT; NEXT→**DONE**.
- **P30-005 — metric_rollup + retention (schema v12):** `metric_rollup`; `PollResultRetentionJob` (7d raw / 5m→90d / 1h); CLI `--poll-retention`; NEXT→**P30-006**.
- **P30-004 — deduped route (schema v11):** `route(signature, hops_json, seen_count)`; `poll_result.route_id`; NEXT→**P30-005**.
- **P30-003 — poll_result (schema v10):** канонічний агрегат завершеного poll (`reachable`/`terminal_rtt_ms`/`loss`/`duration`/`error`); wire у `MonitorService`/`PollResultEffects`; NEXT→**P30-004**.
- **P30-002 — incident table (schema v9):** `incident` на `host_id` (FIRING/RESOLVED/ack/occurrences); wire у `PersistenceEventWriter`; MTTR з колонок; NEXT→**P30-003**.
- **P30-001 — stable host id (schema v8):** `host_session.id` INTEGER PK + `address` UNIQUE; діти/`persistence_event` → `host_id`; `rename` оновлює адресу без переписування історії; legacy `.db` → delete & recreate; ADR `ADR_SESSION_SCHEMA`; NEXT→**P30-002**.

### Fixed

- **Desktop alerts — one window per host:** `JavaFxDesktopAlertSink` reuses/updates a single non-modal popup per endpoint instead of opening a new dialog for every alert.

### Added

- **P30 — SQLite schema evolution (черга):** з `pingui-evo-db.md` — P30-001 stable host id; P30-002 incident; P30-003 poll_result; P30-004 deduped route; P30-005 rollup/retention; P30-006 export reliability. Java-first; без міграції старих `.db`.
- **P29-005 — TCP Connect probe:** `host:port` / `[ipv6]:port` → DNS time + connect time + success/refused/timeout + resolved IP; `HostProbeMode.TCP_CONNECT`; YAML/GUI; NEXT→**DONE**.
- **P29-004 — DNS control:** forward resolve (`DnsControl`/`DnsControlTracker`) — address set v4/v6, resolve time, distinct `dns_change` (ok/change/NXDOMAIN/timeout/SERVFAIL); wire у `MonitorService` + timeline; не auto-incident; NEXT→**P29-005**.
- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- **P29-001 — multi-host problem correlation:** `ProblemCorrelator` на FIRING + `RouteSnapshot` (last shared stable hop, first shared problem hop, scope local/ISP/edge, count + start overlap); UI summary у `ProblemDetailsDialog`; NEXT→**P29-002**.
- **P29 NEXT activated:** ROADMAP **NEXT = P29-001** (multi-host problem correlation); черга P29-001…005 без змін статусів задач.
- **P29 — diagnostic evolution (черга, NEXT лишається DONE):** з `pingui-evo-func.md` — P29-001 multi-host correlation; P29-002 incident timeline; P29-003 alert silence; P29-004 DNS control; P29-005 TCP connect. Java-first; backlog: snapshot/SLA/baseline. Активація — явний NEXT=`P29-001`.
- **P28-003 — Python session_db schema gate:** reject `version != SCHEMA_VERSION` (v4) with `SessionDatabaseError`; no silent migrate; NEXT→**DONE**.
- **P28-002 — inFlight before probePool.execute:** CAS `inFlight` до queue; clear on reject/complete; без unbounded duplicate runnables; NEXT→**P28-003**.
- **P28-001 — SinkRegistry hang isolation:** bounded pool (8) замість `newCachedThreadPool`; per-sink busy gate; no sync re-dispatch hung sink on interrupt; ADR_TELEMETRY §7; NEXT→**P28-002**.
- **P26-009 — hardening phase close:** `ADR_HARDENING` (UK/EN); CHECKLIST § Hardening smoke; LIVING_SPEC/README/JAVA sync; NEXT→**P28-001**.
- **P26-008 — latency_high EWMA baseline + UI ETA:** AVG = EWMA α=0.2 (bad samples excluded); `LatencyHighRuleConfig.approximateFiringEta`; Help/Settings copy; ADR §7; NEXT→**P26-009**.
- **P26-007 — package JaCoCo thresholds:** окремі PACKAGE minima (`config`/`probe`/`monitor` ≥85%, `telemetry` ≥80%, `persistence` ≥75%) + BUNDLE ≥80%; UI `io/pingui/ui/**` exclusion явний; NEXT→**P26-008**.
- **P28 — runtime hardening follow-up (черга після P27):** з аудиту `pimgui-5.md` — P28-001 SinkRegistry hang isolation; P28-002 `inFlight` before pool; P28-003 Python schema `!=` gate. NEXT лишається **P26-007**.
- **P27 — SQLite format normalize (черга після P26):** P27-001…003 — telemetry columns SSOT → typed `persistence_event` → normalized `host_session`; Java-only; без міграції старих `.db`.
- **P27-003 — normalized host_session (schema v7):** `session_route_hop` / `session_ping_sample` / `session_hop_stats` / `session_hop_rtt_sample`; `load`/`save` API без змін.
- **P27-002 — typed persistence_event (schema v6):** колонки `state`/`message`/`old_ips_json`/`new_ips_json`/`detail_json`; без `payload_json`; `payloadJson()` лише для UI rebuild.
- **P27-001 — telemetry schema v5:** `telemetry_sample`/`telemetry_event` без `payload_json`; `labels_json` (+ `old_ips_json`/`new_ips_json`); list/dump з колонок; legacy schema → PersistenceException.
- **P26-006 — MonitorService split:** post-poll effects → `PollResultEffects` + `TelemetryEmission`; poll orchestration лишається в `MonitorService` (467 LOC); `PollResultEffectsTest`; NEXT→**P26-007**.
- **P26-005 — MainController ≤550 LOC:** geometry/settings/easter-egg/persistence session винесено в coordinators; `MainControllerLocGateTest`; NEXT→**P26-006**.
- **P26-004 — launcher smoke matrix:** `scripts/smoke_launcher.sh`/`.cmd` (quoting пробілів, detach/`--foreground`, fail→gui.log); `.bat` quoted args + `PINGUI_JAVAW`; CI java.yml; NEXT→**P26-005**.
- **P26-003 — SQLite reopen/migration/corrupt tests:** `SessionDatabaseHardeningTest` (v1/v3→v4, corrupt/truncated → PersistenceException, concurrent export smoke); NEXT→**P26-004**.
- **P26-002 — telemetry failure isolation:** `SinkRegistry.failureCount` + per-sink call timeout (5s); non-blocking bus offers; shutdown flush; ADR_TELEMETRY §7; NEXT→**P26-003**.
- **P26-001 — docs phase sync:** README/JAVA/docs index більше не кажуть «фаза 22 / NEXT=DONE»; NEXT→**P26-002**.
- **P26 — hardening queue (post-audit):** ROADMAP NEXT=`P26-001`…`P26-009` — docs phase sync, telemetry failure isolation, SQLite reopen tests, launcher smoke, MainController/MonitorService split, package JaCoCo, latency EWMA/window.
- **P25 — UI/docs i18n:** `UiI18n` + `messages_{uk,en,es,it,pl,cs,lv,lt,et}`; меню Мова + `--lang` + persist; ADR_I18N; user-facing docs лише (`USER_GUIDE`/`HOWTO`/`README.<lang>`), без CHECKLIST/ADR у stub-локалях; DE/FR відкладено.
- **Host poll liveness counters:** separate row `спроб N  помилки E  P%` above RTT metrics (reset on Ping only / mode change); dark text on colored host rows.
- **P24-010 — ADR_GUI_PAINT + perf smoke:** політика Canvas coalesce/cache, no forced resize, geometry persist, deferred startup; `GraphCanvasPerfTest` (100 drag ≤1 paint); CHECKLIST Extended+pan+route (+JFR); фаза 24 → **DONE**.
- **GUI launcher detach:** `pingui-java.sh` / `.bat` запускають GUI у фоні (Linux/macOS `nohup`, Windows `javaw`); термінал звільняється. `--foreground` для дебагу; daemon/export/help лишаються attached. Лог: `~/.cache/pingui/gui.log` / `%LOCALAPPDATA%\pingui\gui.log` (`PINGUI_GUI_LOG`). Entry point `PinguiLauncher` (без `extends Application`) — щоб `installDist`/jpackage бачили JavaFX на classpath.
- **P23 — `latency_high`:** правило `rtt ≥ 2×AVG`, FIRING після 3 поганих пінгів поспіль (без вікна часу); YAML/GUI; badge/SQLite; AVG не отруюється spike-семплами; фаза 23 → **DONE**.

### Removed

- **Route Diff panel:** повністю прибрано `RouteDiff` / `RouteDiffPresenter` / `RouteDiffStyle` (Extended лишає граф + історію).

### Fixed

- **Simple window geometry:** старт завжди Простий; leftover Extended / ≈visualBounds (maximize) скидаються; перед fit — demaximize; close у maximized пише floating bounds; Extended→Simple стискає Stage до chrome pref.
- **Extended geometry:** toggle Simple→Extended розширює width+height (~1400×820) за потреби; SplitPane divider ≈ ліва колонка 600 px.

### Changed

- **P36-012 — Legacy/docs close:** видалено `GeoCountry`/`AsnLookup`/`AsnInfo`; `MergingIpMetadataProvider` + ASN hints у bootstrap; Python не розширено; фаза 36 **NEXT=DONE**.
- **Desktop alerts = in-app popup:** JavaFX `Alert` через `JavaFxDesktopAlertSink` (без `notify-send` / D-Bus / tray). Python — injectable popup або INFO log. ADR_ALERTS / CHECKLIST / CLI help оновлено.
- **Trace concurrency default:** `max_concurrent_traces` default **10** (= `HostsConfig.MAX_HOSTS`). Увімкнені TRACE-хости в сесії (до 10) можуть трасуватись паралельно; YAML-зниження — лише свідоме throttling.
- **P22-005 — Auto session DB name:** кнопка «Створити…» → `data/YYYY-MM-DD_HH-mm-ss_<lan-ip>.db`; фаза 22 → **DONE**.
- **P22-004 — Host problem icon + dialog:** значок `!` на рядку хоста при unread `endpoint_down`; клік → деталі + ack; NEXT→P22-005.
- **P22-003 — SQLite quality incidents:** `persistence_event.endpoint_down` на FIRING/RESOLVED (RESOLVED пишеться навіть без channel notify); NEXT→P22-004.
- **P22-002 — Session problem stats + ack:** `HostProblemSummary` у `AlertRuleEngine` (fire_count, max_duration, unread/ack); `MonitorService` accessors; NEXT→P22-003.
- **P22-001 — ADR host problem indicator:** badge/ack/session stats + auto session-DB naming; фаза 22 відкрита, NEXT→P22-002.
- **P21-003 — YAML/GUI alert rules:** `alerts.notify_resolved` + `alerts.rules.endpoint_down` у YAML/GUI; wire `MonitorLifecycle`; фаза 21 → **DONE**.
- **P21-002 — AlertRuleEngine endpoint_down:** lifecycle FIRING/RESOLVED + cooldown; wire `MonitorService` після snapshot; `dispatchQuality` на channels; ROADMAP NEXT → **P21-003**.
- **P21-001 — ADR_ALERT_RULES:** формалізація якісних алертів (`endpoint_down` v1, lifecycle, `notify_resolved`); патч Related у ADR_ALERTS; фаза 21; NEXT → **P21-002**.
- **Alerts settings layout:** `AlertsSettingsDialog` — колонка підписів не стискається (`USE_PREF_SIZE` + `ColumnConstraints`); prefWidth 560.
- **P20-012 — Graph UX:** Extended граф — zoom/pan, hover tooltip, double-click copy hop IP (`RouteGraphInteraction`); ROADMAP NEXT → **DONE** (фаза 20).
- **P20-011 — Alerts settings GUI:** Налаштування → «Сповіщення…» (`AlertsSettingsDialog`) — desktop/webhook/rate_limit; `AlertConfig.toRedactedString`; Apply → dispatcher; ROADMAP NEXT → **P20-012**.
- **P20-010 — Profile params GUI:** Налаштування → «Профіль…» (`ProfileParamsSettingsDialog`) — interval/max_hops/timeout/probe; CLI locks; Apply + dirty → YAML Save; ROADMAP NEXT → **P20-011**.
- **P20-009 — Wire log_aggregates:** `TelemetryAttachment` → `AggregateTelemetryJob` на `TelemetryBus` (accept/flushDue/flushAll); tooltip без backlog; ROADMAP NEXT → **P20-010**.
- **P20-008 — Self-check ProgressBar:** per-preset progress у `PresetSelfCheck` + inline ProgressBar у Expert; Self-check/MTU disabled до кінця; ROADMAP NEXT → **P20-009**.
- **P20-007 — Empty states:** `EmptyStateHints` + ListView placeholder (no SQLite / empty / no host); Simple idle status → журнал у «Розширений»; ROADMAP NEXT → **P20-008**.
- **P20-006 — Keyboard accelerators:** меню «Файл» — `Shortcut+S` Save / `Shortcut+N` Add / F1 Help (`AppAccelerators`); Help § Гарячі клавіші; ROADMAP NEXT → **P20-007**.
- **P20-005 — Export з меню:** `SessionExportUi` + `SessionReportExporter.isHtmlReport`/`export`; Налаштування → «Експорт зараз…» (CSV/HTML, паритет CLI); без SQLite — error; Help; ROADMAP NEXT → **P20-006**.
- **P20-004 — Route diff visual:** `RouteDiffStyle` — prefix (`=`/`~`/`+`/`−`) + колір для Kind; ListCell у `RouteDiffPresenter`; ROADMAP NEXT → **P20-005**.
- **P20-003 — Dirty/unsaved:** `ConfigDirtyState` — індикатор Save*/title*; mark після CRUD/settings; Save очищає; switch profile Confirm Зберегти/Не зберігати/Скасувати; ROADMAP NEXT → **P20-004**.
- **P20-002 — Confirm delete:** Confirm перед delete host/profile (`ConfirmDialogs`); Cancel без змін; ROADMAP NEXT → **P20-003**.
- **P20-001 — Simple feedback:** `UserFeedback`/`UiFeedbackRouter` — у Simple info→status, error→status+Alert; Extended лише log (без Alert); `statusLabel` видимий у Simple; ROADMAP NEXT → **P20-002**.
- **ROADMAP фаза 20:** відкрито GUI UX (P20-001…012) — хвилі швидкий UX → polish → feature depth; лінійна черга #60–71; NEXT → **P20-001**.
- **P19-006 — PostgreSQL optional:** JDBC драйвер `compileOnly` (+ `testImplementation`); default `installDist`/jpackage без `postgresql.jar`; Timescale потребує `-PwithPostgresql=true`; ROADMAP NEXT → **DONE** (фаза 19 закрита).
- **P19-005 — HostRegistry slice:** host list / enabled / probe mode / poll bookmarks винесено з `MonitorService` у `HostRegistry`; поведінка без змін; ROADMAP NEXT → **P19-006**.
- **P19-004 — legacy pingOnly removal:** `MonitorService` більше не тримає dual `Map pingOnly` / `PingOnlyResolver`; лише `probeModes` + `HostProbeModeResolver`; UI перемикає через `setProbeMode`/`setHostProbeMode`; ROADMAP NEXT → **P19-005**.
- **P19-003 — trace parser/builder coverage:** прямі unit-тести `UnixTraceOutputParser`, `WindowsTraceOutputParser`, `TraceCommandBuildersTest` (fixture output); класи прибрано з JaCoCo excludes; ROADMAP NEXT → **P19-004**.
- **P19-002 — Windows CI blocking:** прибрано `continue-on-error` на `check-windows`; обидва job (`ubuntu` + `windows`) блокують merge; ROADMAP NEXT → **P19-003**.
- **P19-001 — єдине джерело версії:** `jpackage --app-version` з Gradle `version` (без `-SNAPSHOT`); видалено окремий `appVersion = "0.1.0"`; `AppInfo` fallback `0.2.0-SNAPSHOT`; OpenAPI `/openapi.json` — динамічна версія; ROADMAP NEXT → **P19-002**.
- **ROADMAP фаза 19:** post-`main` hardening (P19-001…006) — version, Windows CI blocking, trace coverage, pingOnly removal, HostRegistry slice, PG driver scope; NEXT → **P19-001**. UK/EN індекси, README, java/README, ADR (`planned`→shipped), SPIKE_IPV6, CONTRACT `/autopilot` для `DONE`, MODULES/ARCHITECTURE як Python-scope; прибрано «фази 0–16» / «SPIKE planned» / orphan «майбутнє» формулювання після P17.
- **Гілки `main` / `beta` (docs):** README і супутні docs більше не описують `main` як «лише RAM / без SQLite·alerts·daemon·IPv6·Python». Фактично: `main` = останній стабільний merge; `beta` = розробка попереду; Pro-стек і Python — на обох після merge.
- **ROADMAP NEXT + лінійна черга:** єдине поле **Поточна задача**; `/autopilot` без аргументів бере цей ID, якщо не **DONE** (тоді зупиняється). Правило агента: `.cursor/rules/roadmap-next.mdc`.

### Fixed

- **Ping only toggle (P18-010):** mode switch clears hopStats/pingHistory; mid-flight TRACE discarded after toggle; UI `syncMetrics` — no false 100% loss. ROADMAP NEXT → DONE.
- **MonitorService stale-mode discard:** compare resolver/map to start-of-poll snapshots (not to each other) so `PingOnlyResolver` override still applies when the local map stays TRACE.
- **Python CI (mypy):** remove unused `type: ignore` on `daemon_runner` `telemetry.close()` — emitter is always `QueueTelemetryEmitter`.
- **Java CI (headless FX):** TestFX Monocle + jvmArgs for UI unit tests; close SQLite in `RouteHistoryPresenterTest` so Windows `@TempDir` cleanup succeeds.
- **RouteHistoryPresenterTest:** фіксовані timestamps `2026-07-09` виходили за 24h lookback — тести використовують відносний `Instant.now()`.
- **Java UI:** додавання другого хоста більше не перемикає фільтр «Ціль» в «Історії змін» на новий хост — історія лишається для поточної цілі.
- **CI:** GitHub Actions оновлено на Node.js 24 (`checkout@v6`, `setup-java@v5`, `setup-python@v6`) — прибирає deprecation Node 20.
- **Java persistence:** `appendPingSamples` no longer crashes after SQLite reopen when ping history lists were loaded as immutable (`UnsupportedOperationException` on GUI poll).

### Added

- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- **Expert Self-check DF/DSCP/Burst (P17-030):** `PresetSelfCheck` + Exten. «Self-check» → короткий batch → Alert (без wizard). ROADMAP NEXT → **DONE**.
- **MTU wizard UI (P17-021):** `MtuDiscoveryDialog` (progress / Stop / Alert / Apply → Expert `-M do -s`); HostList **MTU** + Expert «MTU wizard…». ROADMAP NEXT → P17-030.
- **MtuDiscovery engine (P17-020):** ascending `-s` sweep (`min→start`) with `-M do`, stop at ≥1% loss, recommended MTU = last good payload + IP/ICMP overhead; `ProcessMtuProbeRunner`. ROADMAP NEXT → P17-021.
- **Expert preset UX (P17-010):** `ping_presets.yaml` `summary`/`expect`/`caution`; Exten. tooltip + status line; clarify preset ≠ MTU wizard. ROADMAP NEXT → P17-020.
- **Help/About + GUI telemetry smoke (P16-094):** About/Help mention SQLite + Telemetry menu; CHECKLIST GUI smoke. (на той момент кінець P16 GUI-черги; далі P17)
- **Python telemetry stance (P16-093):** validate `telemetry:` on start; LOG sinks = Java only; stderr note + CONFIGURATION. ROADMAP NEXT → P16-094.
- **Full telemetry settings UI (P16-092):** dialog edits GELF/Loki/OTLP + `log_aggregates` and shows `toRedactedString()` status. ROADMAP NEXT → P16-093.
- **Telemetry settings dialog (P16-091):** Menu «Налаштування → Телеметрія…» — `events_only`, sqlite, jsonl, syslog(+TLS); Apply → profile + re-wire bus; CLI locks honored. ROADMAP NEXT → P16-092.
- **GUI telemetry bus (P16-090):** `TelemetryAttachment` — shared sink install + bus for JavaFX `MainController` and `DaemonRunner` (close: monitor → attachment → store).
- **OTLP/HTTP export (P16-080):** `OtlpHttpTelemetrySink` posts OTLP JSON to `/v1/logs` and `/v1/metrics` (no OTel SDK); YAML `telemetry.otlp` + `--telemetry-otlp`.
- **Syslog/GELF contract tests (P16-072):** `TelemetryLogFieldFixture` + `SyslogGelfContractTest` — mock TCP, shared event fields across RFC 5424 MSG and GELF `_payload`.
- **Telemetry CHECKLIST smoke + daemon sink wiring (P16-071):** `TelemetrySinkInstaller` registers sqlite/jsonl/syslog/gelf/loki from YAML; CHECKLIST § Java telemetry smoke (local DB + syslog event).
- **LIVING_SPEC telemetry matrix (P16-070):** concrete `*Test` classes for bus/sinks P16-010…052; Phase 16 overview; Python telemetry rows; stale P15-010 test name fixed.
- **DEPLOYMENT § LOG-server (P16-061):** rsyslog TCP, Graylog GELF, optional Loki, local telemetry retention cron; troubleshooting.
- **CONFIGURATION § telemetry (P16-060):** full YAML/CLI field tables for `telemetry:` sinks, retention/dump/metrics-port, Windows preset note.
- **InfluxTelemetrySink (P16-052):** Python bus wrapper over B-05 Influx/Timescale; daemon/GUI write TS via `QueueTelemetryEmitter` (no SessionStore dual-emit).
- **Prometheus as TelemetrySink (P16-051):** `PrometheusTelemetrySink` updates scrape gauges from the bus; daemon registers on `--metrics-port`; MonitorService Prometheus dual-emit removed.
- **Webhook as TelemetrySink (P16-050):** `WebhookTelemetrySink` owns HTTP POST; `WebhookAlertDispatcher` delegates (ADR_ALERTS JSON unchanged).
- **Windows telemetry preset (P16-043):** `hosts.windows.example.yaml` — explicit `telemetry.events_only: true`, no `jsonl_dir`/sqlite high-freq; CHECKLIST smoke.
- **Telemetry secret redaction (P16-042):** `TelemetryConfig.redactUrl` / `redactSecret` / `toRedactedString` (+ Python parity); Loki logs use shared URL redaction.
- **CLI telemetry overrides (P16-041):** `--telemetry-syslog HOST:PORT` / `--telemetry-jsonl DIR` override profile `TelemetryConfig` (Java + Python); distinct from `--telemetry-jsonl-dir` retention.
- **YAML telemetry (P16-040):** `TelemetryConfig` + `ProfilesConfig` / `telemetry_config.py` — `telemetry:` (events_only, log_aggregates, sqlite, jsonl_dir, syslog/gelf/loki); examples in `hosts.example.yaml`.
- **RTT aggregates → LOG (P16-034):** `AggregateTelemetryJob` — 5m avg/max RTT per hop as `rtt_aggregate` events; default off (`log_aggregates`); YAML wire in P16-040.
- **events_only LOG policy (P16-033):** `SinkConfig` — shared `events_only` (default true) for syslog/GELF/Loki; sample wire only when opted out.
- **Loki push sink (P16-032):** `LokiPushSink` — HTTP `/loki/api/v1/push`; labels `job=pingui`/`site`/`host`; line = event JSON; `eventsOnly`.
- **GELF sink (P16-031):** `GelfSink` — GELF 1.1 JSON; TCP `\0` framing (prod) / UDP (lab); `eventsOnly`.
- **Syslog sink (P16-030):** `SyslogSink` — RFC 5424 over TCP (optional TLS); MSG = single-line event JSON; framing trailing NL; `eventsOnly`.
- **Telemetry dump (P16-023):** `TelemetryDump` + CLI `--telemetry-dump PATH` (.csv/.json) from `--session-db`.
- **Telemetry retention (P16-022):** `TelemetryRetentionJob` + CLI `--telemetry-retention N` (optional `--telemetry-jsonl-dir`); cron one-shot purge.
- **JSONL rotate sink (P16-021):** `JsonlRotateSink` — UTC day files `telemetry.jsonl.yyyy-MM-dd` (+ `.N` on size); default off.
- **Sqlite telemetry sink (P16-020):** `SqliteTelemetrySink` + schema v4 (`telemetry_sample` / `telemetry_event`); default off; unit insert/query.
- **Metric names (P16-014):** `MetricNames` / `metric_names.py` — канон `pingui_*` і bus labels `profile`/`probe_mode`/`edition` (Java + Python).
- **Monitor → bus (P16-013):** `MonitorService` / Python `MonitorLoop` offer RTT, hop loss, route_change, probe_error into telemetry bus/emitter without blocking poll.
- **Telemetry bus (P16-012):** `TelemetryBus` + `DropPolicy` — async queue, batch flush, non-blocking offer, `droppedCount`.
- **Sink registry (P16-011):** `TelemetrySink` + `SinkRegistry` — register/unregister, `eventsOnly`, no-op default, ізоляція помилок sink.
- **Telemetry models (P16-010):** `MetricSample` / `TelemetryEvent` — Java `io.pingui.telemetry` + Python `models.py`; спільний JSON (`kind`, host, hop/labels, ts).
- **LOG sinks SPIKE (P16-002):** `docs/SPIKE_LOG_SINKS.md` — порівняння syslog / GELF / Loki; v1 = syslog TCP + GELF; Loki P2.
- **Telemetry ADR (P16-001):** `docs/ADR_TELEMETRY.md` — events vs samples vs aggregates; TelemetryBus → sinks; межі з P10/P15; dual-emit debt.
- **API contract tests (P15-050):** exact JSON contracts for `GET /hosts` / `/routes/{host}` / OpenAPI / 404 / 405; DaemonRunner `--api-port` smoke; фаза 15 закрита.
- **DEPLOYMENT reverse proxy + TLS (P15-041):** nginx HTTPS example перед localhost `--api-port` / `--metrics-port` (Basic Auth, certbot).
- **Read-only REST API (P15-040):** `ReadOnlyApiServer` — `GET /hosts`, `GET /routes/{host}`, `GET /openapi.json` на `127.0.0.1` через `--api-port` (daemon; auth out of scope).
- **Scheduled CSV/HTML export (P15-030):** `ScheduledExport` + CLI `--export-schedule hourly|daily|weekly` з `--export-dir` (cron one-shot, UTC stamps, CSV+HTML).
- **InfluxDB/Timescale writer (P15-020):** Java `persistence/timeseries/` (Influx HTTP line protocol, Timescale JDBC) + CLI `--ts-backend` / `--influx-*` / `--timescale-dsn`; dual-emit via `SessionStore` (parity з Python B-05).
- **CLI `--metrics-port` (P15-011):** `PinguiApplication.parseOptions` → `AppOptions.metricsPort`; daemon binds `127.0.0.1:N/metrics`.
- **Prometheus `/metrics` (P15-010):** `PrometheusExporter` + localhost `MetricsHttpServer`; daemon wire via `AppOptions.metricsPort` (CLI — P15-011); MonitorService updates `pingui_rtt_ms` / `route_change_total` / `target_reachable` / `trace_duration_ms`.
- **Observability ADR (P15-001):** `docs/ADR_OBSERVABILITY.md` — Prometheus pull (`/metrics`) vs опційний push Influx/Timescale; межі з P10/P11/P16.
- **Alerts ADR (P10-001):** `docs/ADR_ALERTS.md` — channels (webhook, desktop), `RouteChangeEvent` JSON, rate limit, failure policy.
- **Java alerts foundation (P10-010…011):** `RouteChangeEvent`, `AlertDispatcher`, dispatch from `MonitorService` on route change.
- **Java alerts pipeline (P10-020…050):** webhook POST, desktop `notify-send`, YAML `alerts:` + CLI overrides, per-host rate limit, `RouteChangeNotifier`, tests and CHECKLIST smoke.
- **Expert ping default IPv4 (V6-054):** single AF mode (`-4` or `-6`); default `-4` for hostname/IPv4; no dual-stack expert ping.
- **Expert ping IPv6 resolve (V6-055):** hostname targets resolve to AAAA when expert ping uses `-6`.
- **Persistence SPIKE (P11-001):** `docs/SPIKE_PERSISTENCE.md` — Java SQLite schema v1 parity + v2 route events.
- **Persistence policy SPIKE (P11-002):** event menu, YAML `persistence.events`, defaults (state+route_change+probe_error), purge confirm, poll-cycle policy.
- **Java SessionDatabase (P11-010):** `io.pingui.persistence.SessionDatabase` — SQLite open/migrate/close, Python-parity `host_session`, `persistence_event` schema v3, unit tests.
- **Java persistence wire (P11-011):** `SessionStore` → `host_session`; `PersistenceEventWriter` + `MonitorService` → `route_change` / `probe_error` events (independent of alerts).
- **Java CLI `--session-db` (P11-012):** `PinguiApplication`, `AppOptions`, `MainController` — optional SQLite path; RAM-only when omitted.
- **Java PersistencePolicy (P11-013):** `PersistencePolicy`, `PersistencePolicyHolder` — gate in `PersistenceEventWriter`; pending policy applies after each poll cycle.
- **Java persistence GUI + config (P11-014…015):** `PersistenceSettingsDialog` (purge confirm), YAML `persistence.events`, CLI `--no-persist-route-change` / `--no-persist-probe-error`.
- **Java route history UI (P11-020…021):** `RouteHistoryPresenter` — 24h/7d `route_change` list; graph replay from selected event.
- **Java session export (P11-030):** `SessionReportExporter` — CSV/HTML from `--session-db`; headless CLI `--export-report PATH` (format by extension).
- **Java GUI SQLite connection (P11-016):** `PersistenceConfig`, `SessionDbResolver` — file picker in «База даних…», YAML `persistence.session_db`, menu active without CLI.
- **Java hop stats from history (P11-040):** `hop_stats` persist to SQLite on every probe; graph labels (`j:`/`loss:`) survive session reopen.
- **SQLite disk/retention docs (P11-050):** `docs/DEPLOYMENT.md` — no auto-TTL on `host_session`, manual event purge, sizing notes.
- **Java headless daemon (P12-001…040):** `--daemon`, `--pid-file`, `--stop`, `--status`; `DaemonRunner`; `systemd/pingui-java.service.example`; [ADR_DAEMON.md](docs/ADR_DAEMON.md).
- **Probe modes ADR (P13-001):** [ADR_PROBE_MODES.md](docs/ADR_PROBE_MODES.md) — `trace | mtr | ping_only` vs transport `probe: auto|process|raw`; MTR = continuous per-hop.
- **MTR probe (P13-010):** `MtrProbe` — per-hop state machine (DISCOVERING → MONITORING), one TTL per poll; `RoutePoller.pollHostMtr`.
- **Probe mode YAML (P13-011):** `probe_mode: trace | mtr | ping_only` на профіль і хост; `MonitorService` гілкує trace/mtr/ping_only; `ping_only: true` → backward compat.
- **Smart poll interval (P13-020):** `HostPollSchedule` — per-host cadence за `probe_mode` (`ping_only` 1.5s, `mtr` 10s, `trace` = profile `interval`); опційний `interval` на хост; `MonitorService` опитує лише due-хости (tick 0.25s).
- **Burst on route change (P13-021):** `BurstSchedulePolicy` — після `route_change` інтервал ×0.25 на 5 хв; інтеграція в `MonitorService.resolveIntervalSeconds`.
- **Trace concurrency cap (P13-030):** `max_concurrent_traces` (default 3) у YAML; `TraceConcurrencyLimiter` обмежує одночасні TRACE-опити; `ping_only`/`mtr` без ліміту.
- **Windows preset (P13-040):** `config/hosts.windows.example.yaml` — `probe_mode: ping_only`, `interval: 60`; CHECKLIST/DEPLOYMENT Windows.
- **MTR vs trace docs (P13-050):** `docs/JAVA.md` — `probe_mode`, MTR limitations vs full trace; Monitor-шар оновлено під P13-020…030.
- **Route diff panel (P14-010):** `RouteDiff` / `RouteDiffPresenter` — hop-by-hop «було → стало» з Δ RTT у розширеному режимі (live + replay історії).
- **Host tags (P14-020):** YAML `tags: [dc, vpn, …]` на хост; фільтр ListView за тегом; збереження через `ProfilesConfig` / `SessionStore`.
- **Tag filter chips (P14-021):** quick filter chips у `HostListPresenter`; кнопка «Теги» + `HostTagsDialog`; `SessionStore.setTags` → Save у YAML.
- **ASN hop labels (P14-030):** offline `AsnLookup` + `asn_hints.yaml`; мітка hop `AS#### Org`; CLI `--asn-hints` / `--no-asn` / `--asn-timeout-ms`.
- **rDNS hop labels (P14-031):** async `DnsResolver` (PTR, cache TTL 5 хв); мітка hop після IP; redraw графа після resolve.
- **Expert ping presets (P14-040):** 4 кнопки в `PingExpertDialog` з `ping_presets.yaml` (MTU probe, DF, DSCP, Burst); AF зберігається.
- **USER_GUIDE pro/NOC (P14-050):** сценарій зміни NOC на Java GUI + headless daemon; EN DEPLOYMENT § Java NOC.
- **Python persistence events (PY-P11):** YAML `persistence.events` + SQLite `persistence_event` (schema v3); CLI `--no-persist-route-change` / `--no-persist-probe-error`.

### Fixed

- **Java GUI SQLite reconnect (P11-016):** `reconnectPersistence` зберігає live enabled/ping-only з `SessionStore`, не скидає до YAML; `MonitorLifecycle` реєструє хости з поточного store — маршрут і `hop_stats` знову пишуться після **Налаштування → База даних…**.
- **Java default target ping + baseline history:** `DefaultTargetPingEnricher` — RTT цілі через `ping` коли Expert ping вимкнено; перший trace пише baseline `route_change` (без alert); «Історія змін» показує «Початковий маршрут».

## [0.2.0] - 2026-07-09

### Added

- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- **Dual-stack IPv6 (phase 9):** Java + Python — RFC 5952 literals, subprocess `traceroute -6`, GeoIP `prefixes_v6`, dual-stack UI.
- **Python IPv6 (PY-S4):** `config.py`, `process_tracer.py`, `geoip/country.py` v6 longest-prefix.
- **Java raw ICMPv6 (V6-040…043):** `IcmpV6Packet`, dual `LinuxJnaIcmpTransport`, `probe: raw` hop-limit trace.
- **Expert ping v6 (V6-050…053):** auto `-6`, validator conflicts, `-F` flow-label UI gating.
- **Docs:** bilingual UK/EN; DEPLOYMENT `cap_net_raw` matrix (V6-045); CHECKLIST IPv6 + raw ICMP smoke steps.

### Fixed

- **IPv6 literal:** `DualStackRouteProbe` — `probe: auto` uses subprocess trace for v6; raw v6 available with `probe: raw`.
- **Expert/ping v6:** auto `-6` for IPv6 literal; `-4`/`-6` conflict with target type.
- **Expert ping UI:** mutual exclusion for address family and dependent flags in dialog.

### Changed

- **P36-012 — Legacy/docs close:** видалено `GeoCountry`/`AsnLookup`/`AsnInfo`; `MergingIpMetadataProvider` + ASN hints у bootstrap; Python не розширено; фаза 36 **NEXT=DONE**.
- **Version:** Java `0.2.0-SNAPSHOT`, Python `0.2.0` on `beta` branch.
- **Tests:** IPv6 fixtures (`unix_v6_*`, `win_v6_*`), `v4FixturesRemainGreen`, `IcmpV6PacketTest`, JaCoCo notes.

## [0.1.0 development notes] *(historical, included in 0.1.0 tag)*

### Changed

- **P36-012 — Legacy/docs close:** видалено `GeoCountry`/`AsnLookup`/`AsnInfo`; `MergingIpMetadataProvider` + ASN hints у bootstrap; Python не розширено; фаза 36 **NEXT=DONE**.
- **Tests:** B-064f — `PingExpertValidatorTest` (compatibility/value specs); `ExpertPingEnricherTest` з stub ping; прибрано JaCoCo exclusion для `ExpertPingEnricher`.
- **Tests:** B-064e — `HostEntryTest`; розширено `GeoCountryTest` (YAML validation, 0.0.0.0/0) та `ProfilesConfigTest` (type errors, save max hosts).
- **Tests:** B-064d — `GeoCountryTest` (longest-prefix, loopback/link-local, invalid hints, IPv6); `ProfilesConfigTest` (string host flags, invalid boolean, save round-trip).
- **Tests:** B-064c — розширено `HostsConfigTest`/`ProfileDocumentTest`/`GeoCountryTest`; покриття config/geoip ↑.
- **Java monitor:** `MonitorService` використовує `PingOnlyResolver` (live `SessionStore`) для ping-only режиму.
- **Tests:** B-064 — розширено `MonitorService`/`SessionStore`/`IcmpPacket` unit-тести; прибрано JaCoCo exclusion для `IcmpPacket`.
- **Tests:** B-064 — розширено config/monitor unit-тести; звужено JaCoCo exclusions (RoutePoller, HopStats, HostEntry, ProfileDocument, HostTargetStats, GeoCountry lookup).
- **Гілки:** sync `beta` → `main` — повний Java test suite + JaCoCo ≥80% (Sprint 11).
- **Гілки:** sync `main` → `beta` — Java roadmap sprints 1–9 (UI split, probe refactor, Checkstyle, build metadata; Sprint 10).
- **Java probe:** `ProcessRouteProbe` розділено — `TraceCommandBuilder` (Linux/macOS/Windows), `UnixTraceOutputParser`, `WindowsTraceOutputParser`.
- **Build:** Checkstyle (UnusedImports, RedundantImport) у `./gradlew check` (M-023).
- **Build:** About показує версію + git sha; `generateBuildProperties`; `layerCheck`.
- **IPv6:** SPIKE → wontfix; явна помилка для IPv6 literal (B-050/B-053).
- **CLI:** M-014 unit-тест — YAML `interval: 30` без `--interval`.
- **Java UI:** `MainController` розділено на координатори (~715 → ~387 рядків).
- **Build:** Spotless + `./gradlew check`.
- **Java CLI:** `CliProfileOverrides` — merge лише переданих прапорів.
- **Docs:** IPv4-only, ROADMAP, Windows warning, CHECKLIST smoke sections.
- **Гілки:** `main` — Java + docs + CI; `beta` — Python + Java, pytest, JaCoCo.

### Added

- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- **CI:** GitHub Actions [Java CI](.github/workflows/java.yml).
- **Tests:** JUnit 5 contract tests + beta JaCoCo coverage gate.
- **Docs:** [docs/LIVING_SPEC.md](docs/LIVING_SPEC.md), [docs/SPIKE_IPV6.md](docs/SPIKE_IPV6.md).
- **Java UI:** меню **Про** та **Довідка** (F1).
- **Java UI:** чекбокс «Ping only» на кожному хості — лише ping до цілі без traceroute (`ping_only` у YAML).
- **Java UI:** кнопка «Exten.» лишається видимою в ping-only при увімкненому «Експерт»; без чекбокса «ланцюжок».
- **Docs:** [docs/CHECKLIST.md](docs/CHECKLIST.md) — checklist розгортання Linux / Windows / macOS.

### Fixed

- **Java:** прибрано дубльований import у `RawIcmpRouteProbe`.
- **Java CLI:** старт без прапорів більше не затирає YAML defaults.
- **Java UI:** після створення/видалення профілю — чорний фрейм (sizeToScene не зменшує вікно на Linux; reload без applyViewMode).
- **Java (Windows):** парсер `tracert` — `<1 ms`, `hostname [IP]`, System32 fallback, `-d`, charset ОС.
- **Java (Windows):** виправлено timeout/deadlock `tracert` (drain stdout, `-w` ≥4000 ms, довший process wait).
- **Java (Windows):** `pingui-java.bat` відмовляє без JDK 21 (parity з `pingui-java.sh`).
- **Java UI:** режим «Експерт» disabled на Windows/macOS (Expert ping — лише Linux iputils).
- **CLI (Python):** некоректний `--geoip-hints` і недоступний Timescale DSN → `Config error` замість traceback.
- **CLI (Java):** некоректні числові опції, config і GeoIP hints → `Config error` на stderr.

### Added

- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- **Java UI:** кілька профілів трасування в одному YAML (`ProfilesConfig`); режим «Експерт» з діалогом параметрів `ping(8)` на хост (кнопка Exten., chain-wide ping, валідація сумісності flags).
- **Java UI:** режими «Простий» / «Розширений»; у простому — метрики кінцевого hop (loss, min/avg/max ms) і постійна кольорова індикація рядка.

### Changed

- **P36-012 — Legacy/docs close:** видалено `GeoCountry`/`AsnLookup`/`AsnInfo`; `MergingIpMetadataProvider` + ASN hints у bootstrap; Python не розширено; фаза 36 **NEXT=DONE**.
- **Гілки:** `main` — робочий код і документація; `beta` — повний репозиторій розробки (тести, CI, specs).
- **Розділення launcherів:** `pingui.sh` — лише Python; Java — `java/pingui-java.sh` (Unix) / `java/pingui-java.bat` (Windows).

### Added

- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- **J-06 Java hop stats:** jitter/loss у graph labels (parity з B-06).
- **B-06 Hop stats:** jitter (RTT stdev) і loss % по hop у graph labels, SQLite persistence, CSV/HTML export.
- **B-05 Time-series:** optional InfluxDB/Timescale backends for RTT samples and route events (`--ts-backend`, `persistence/timeseries/`).
- **B-04 Folium geo-map:** вкладка «Карта» з folium-маркерами hop-ів (country centroids), CLI `--no-geo-map`.
- **B-03 GeoIP:** offline CIDR→country hints у підписах hop-нод (Python `geoip/country`, Java `GeoCountry`), CLI `--geoip-hints` / `--no-geoip`, `config/geoip_hints.yaml`.
- **Java parity sprint:** JavaFX `GraphCanvas` (vertical route graph, dual columns, ping colors).
- Unit tests: `SessionStore`, `RouteHistory`, `MonitorService`, `PingColor`, `RouteGraphLayout`.
- `--verbose` → `LoggingSetup` (SLF4J levels).

### Added (prior)
  - `ProcessRouteProbe` via traceroute/tracert (no cap_net_raw).
  - Gradle build, `pingui-java.sh`, JUnit tests, GitHub Actions `java-ci.yml`.
  - Docs: `java/README.md`, `docs/JAVA.md`.

### Added (prior)

- Повний пакет документації у `docs/` (архітектура, розгортання, тести, API).

## [0.1.0] - 2026-06-26

### Added

- **P29-003 — alert silence / maintenance:** `AlertSilenceConfig` (host/tag/profile until+reason); gate in `PollResultEffects` (persist keeps, dispatch skips); YAML/GUI; NEXT→**P29-004**.
- **P29-002 — incident timeline:** `IncidentTimelineBuilder` + `listHostEvents`; Extended history shows down/latency/route/ack (+ DNS kind reserved); `PROBLEM_ACK` on ack; NEXT→**P29-003**.
- Linux desktop GUI (PyQt6) для моніторингу до 10 цілей.
- ICMP traceroute через scapy (TTL 1..N, RTT, timeout hop `*`).
- Фоновий `LightweightMonitorWorker` (QThread); трасування лише enabled цілей.
- In-memory `SessionStore`: маршрути, ping history, previous route, last known IP.
- `GraphCanvas`: вертикальний граф, дві колонки (inactive / active).
- GUI CRUD: Додати, Змінити, Видалити, Зберегти → YAML.
- Єдина точка входу `pingui.sh` (--deploy, --destroy, GUI).
- CLI: `--config`, `--interval`, `--max-hops`, `--timeout`, `--verbose`.
- CI: GitHub Actions, ruff, mypy, pytest, coverage ≥ 80%.
- Скрипти: `ci_venv.sh`, `check_caps.sh`, `setup_caps.sh`, `check_imports.py`.
- Документи: README, ROADMAP, MVP_SPEC, LIVING_SPEC.

### Changed

- **P36-012 — Legacy/docs close:** видалено `GeoCountry`/`AsnLookup`/`AsnInfo`; `MergingIpMetadataProvider` + ASN hints у bootstrap; Python не розширено; фаза 36 **NEXT=DONE**.
- Замість `scripts/deploy.sh` — `pingui.sh` у корені.
- Тихий запуск GUI (logging ERROR, фільтр Qt messages).

### Removed

- Застарілий `scripts/run_dev.sh`.
- Тимчасові ТЗ-файли `1.txt`, `2.txt`, `3.txt` (замінені на `docs/MVP_SPEC.md`).
- Артефакти `.omx/` з git (локальний workspace).

### Fixed

- Coverage gate для `./pingui.sh --deploy` (~90% після розширення тестів).

[Unreleased]: https://github.com/sesquicadaver/PINGUI/compare/v0.2.0...HEAD
[0.2.0]: https://github.com/sesquicadaver/PINGUI/compare/v0.1.0...v0.2.0
[0.1.0]: https://github.com/sesquicadaver/PINGUI/releases/tag/v0.1.0
