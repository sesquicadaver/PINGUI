package io.pingui.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.pingui.dns.DnsResolver;
import io.pingui.geoip.IpMetadata;
import io.pingui.geoip.IpMetadataRuntime;
import io.pingui.geoip.IpMetadataService;
import io.pingui.geoip.IpMetadataSource;
import io.pingui.geoip.MergingIpMetadataProvider;
import io.pingui.geoip.YamlIpMetadataOverrides;
import io.pingui.model.Models.HopNode;
import io.pingui.model.Models.HopStatsSummary;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PingColorTest {
    @BeforeEach
    void configureIpMetadata() {
        IpMetadataRuntime.install(IpMetadataService.overridesOnly(MergingIpMetadataProvider.of(
                YamlIpMetadataOverrides.fromResource("geoip_hints.yaml"),
                YamlIpMetadataOverrides.fromResource("asn_hints.yaml"))));
        // Disable live PTR so labels stay deterministic; seed cache where needed.
        DnsResolver.configureForTests(true, Duration.ofMinutes(5), java.time.Clock.systemUTC(), addr -> null);
    }

    @AfterEach
    void resetDns() {
        DnsResolver.resetForTests();
        IpMetadataRuntime.close();
    }

    @Test
    void pingColorThresholds() {
        assertEquals("#98fb98", PingColor.pingColor(10.0, false));
        assertEquals("#ffa500", PingColor.pingColor(100.0, false));
        assertEquals("#ff6347", PingColor.pingColor(200.0, false));
        assertEquals("#d3d3d3", PingColor.pingColor(null, true));
    }

    @Test
    void nodeLabelUsesAvgPing() {
        // Warm cache so labels stay cache-only (no race with offer).
        IpMetadataRuntime.get().resolve("192.168.0.1");
        IpMetadataRuntime.get().resolve("8.8.8.8");
        HopNode node = new HopNode(3, "192.168.0.1", 12.0, false);
        assertEquals("Hop 3 · 12 ms\n192.168.0.1\nLAN", PingColor.nodeLabel(node, ip -> 12.0));
        assertEquals(
                "Hop 4 · 5 ms\n8.8.8.8\nUS · AS15169",
                PingColor.nodeLabel(new HopNode(4, "8.8.8.8", 5.0, false), ip -> 5.0));
        assertEquals("Hop 2 · *", PingColor.nodeLabel(new HopNode(2, "*", null, true), ip -> null));
    }

    @Test
    void nodeLabelIncludesLossSuffixNotJitter() {
        IpMetadataRuntime.get().resolve("8.8.8.8");
        HopStatsSummary summary = new HopStatsSummary(3.0, 10.0);
        HopNode node = new HopNode(3, "8.8.8.8", 12.0, false);
        String label = PingColor.nodeLabel(node, ip -> 12.0, hop -> hop == 3 ? summary : null);
        assertTrue(label.startsWith("Hop 3 · 12 ms · L10%"));
        assertFalse(label.contains("j:3"));
        assertTrue(label.contains("US · AS15169"));
        assertFalse(label.contains("Google"));
    }

    @Test
    void nodeLabelOmitsRdnsFromTile() {
        IpMetadataRuntime.get().resolve("8.8.8.8");
        DnsResolver.putCache("8.8.8.8", "dns.google");
        String label = PingColor.nodeLabel(new HopNode(4, "8.8.8.8", 5.0, false), ip -> 5.0);
        assertEquals("Hop 4 · 5 ms\n8.8.8.8\nUS · AS15169", label);
        assertFalse(label.contains("dns.google"));
    }

    @Test
    void prefersInstalledOverridesOverBundledHints() {
        YamlIpMetadataOverrides overrides = YamlIpMetadataOverrides.fromYaml(
                """
                prefixes:
                  8.8.8.8/32:
                    country: UA
                    asn: 64512
                    organization: Lab
                """);
        IpMetadataRuntime.install(IpMetadataService.overridesOnly(overrides));
        IpMetadataRuntime.get().resolve("8.8.8.8");
        String label = PingColor.nodeLabel(new HopNode(1, "8.8.8.8", 1.0, false), ip -> 1.0);
        assertEquals("Hop 1 · 1 ms\n8.8.8.8\nUA · AS64512", label);
        IpMetadata meta = IpMetadataRuntime.get().cached("8.8.8.8");
        assertEquals(IpMetadataSource.OVERRIDE, meta.source());
    }
}
