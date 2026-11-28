package io.pingui.ui;

import io.pingui.geoip.IpMetadata;
import io.pingui.model.Models;
import io.pingui.model.Models.HopNode;
import io.pingui.model.Models.HopStatsSummary;
import java.util.function.Function;

/** RTT → fill color mapping (parity with Python graph_canvas.ping_color). */
public final class PingColor {
    private PingColor() {}

    public static String pingColor(Double avgMs, boolean isTimeout) {
        if (isTimeout || avgMs == null) {
            return "#d3d3d3";
        }
        if (avgMs < 50) {
            return "#98fb98";
        }
        if (avgMs < 150) {
            return "#ffa500";
        }
        return "#ff6347";
    }

    public static String nodeColor(HopNode node, Function<String, Double> avgPingFn, boolean inactive) {
        if (inactive) {
            return RouteGraphLayout.INACTIVE_NODE;
        }
        if (node.timeout() || Models.TIMEOUT_IP.equals(node.ip())) {
            return pingColor(null, true);
        }
        Double avg = avgPingFn.apply(node.ip());
        double sample = avg != null ? avg : (node.pingMs() != null ? node.pingMs() : Double.NaN);
        return pingColor(Double.isNaN(sample) ? null : sample, false);
    }

    public static String nodeLabel(HopNode node, Function<String, Double> avgPingFn) {
        return nodeLabel(node, avgPingFn, hop -> null);
    }

    /**
     * Compact graph-tile label (max ~3 lines). rDNS / ASN org / full stats stay in tooltip /
     * inspector.
     *
     * <pre>
     * Hop 11 · 22 ms
     * 8.8.8.8
     * US · AS15169
     * </pre>
     */
    public static String nodeLabel(
            HopNode node, Function<String, Double> avgPingFn, Function<Integer, HopStatsSummary> hopStatsFn) {
        if (node.timeout() || Models.TIMEOUT_IP.equals(node.ip())) {
            return "Hop " + node.hop() + " · *" + lossSuffix(node.hop(), hopStatsFn);
        }
        String status = "Hop " + node.hop() + " · " + rttToken(node, avgPingFn) + lossSuffix(node.hop(), hopStatsFn);
        String displayIp = HopDisplay.formatHopIp(node.ip());
        IpMetadata meta = HopGeoLabels.cachedOrOffer(node.ip());
        String geoCompact = HopGeoLabels.compactLine(node.ip(), meta);
        if (geoCompact.isEmpty()) {
            return status + "\n" + displayIp;
        }
        return status + "\n" + displayIp + "\n" + geoCompact;
    }

    private static String rttToken(HopNode node, Function<String, Double> avgPingFn) {
        Double avg = avgPingFn.apply(node.ip());
        if (avg != null) {
            return avg.intValue() + " ms";
        }
        if (node.pingMs() != null) {
            return node.pingMs().intValue() + " ms";
        }
        return "—";
    }

    /** Short loss marker for the status line; jitter stays in tooltip. */
    private static String lossSuffix(int hop, Function<Integer, HopStatsSummary> hopStatsFn) {
        if (hopStatsFn == null) {
            return "";
        }
        HopStatsSummary summary = hopStatsFn.apply(hop);
        if (summary == null || summary.lossPct() == null) {
            return "";
        }
        int loss = summary.lossPct().intValue();
        if (loss <= 0) {
            return "";
        }
        return " · L" + loss + "%";
    }
}
