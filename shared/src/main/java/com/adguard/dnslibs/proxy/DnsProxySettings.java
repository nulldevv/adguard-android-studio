package com.adguard.dnslibs.proxy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DnsProxySettings {
    private BlockingMode adblockRulesBlockingMode;
    private boolean blockEch;
    private boolean blockH3Alpn;
    private boolean blockIpv6;
    private long blockedResponseTtlSecs;
    private String customBlockingIpv4;
    private String customBlockingIpv6;
    private boolean detectSearchDomains;
    private Dns64Settings dns64;
    private long dnsCacheSize;
    private boolean enableDNSSECOK;
    private boolean enableFallbackOnUpstreamsFailure;
    private boolean enableHttp3;
    private boolean enableParallelUpstreamQueries;
    private boolean enablePostQuantumCryptography;
    private boolean enableRetransmissionHandling;
    private boolean enableServfailOnUpstreamsFailure;
    private BlockingMode hostsRulesBlockingMode;
    private boolean ipv6Available;
    private boolean optimisticCache;
    private OutboundProxySettings outboundProxy;
    private long upstreamTimeoutMs;
    private List<UpstreamSettings> upstreams = new ArrayList<>();
    private List<UpstreamSettings> fallbacks = new ArrayList<>();
    private List<String> fallbackDomains = new ArrayList<>();
    private List<FilterParams> filterParams = new ArrayList<>();
    private List<ListenerSettings> listeners = new ArrayList<>();

    public enum BlockingMode {
        REFUSED(4),
        NXDOMAIN(1),
        ADDRESS(2),
        UNSPECIFIED_ADDRESS(5);

        private final int code;

        BlockingMode(int i) {
            this.code = i;
        }

        public static BlockingMode fromCode(int i) {
            for (BlockingMode blockingMode : values()) {
                if (blockingMode.code == i) {
                    return blockingMode;
                }
            }
            throw new IllegalArgumentException("code is out of range");
        }

        public int getCode() {
            return this.code;
        }
    }

    public static DnsProxySettings getDefault() {
        return DnsProxy.getDefaultSettings();
    }

    public void enableDNSSECOK(boolean enableDNSSECOK) {
        this.enableDNSSECOK = enableDNSSECOK;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DnsProxySettings dnsProxySettings = (DnsProxySettings) obj;
        return this.blockedResponseTtlSecs == dnsProxySettings.blockedResponseTtlSecs && this.ipv6Available == dnsProxySettings.ipv6Available && this.blockIpv6 == dnsProxySettings.blockIpv6 && Objects.equals(this.upstreams, dnsProxySettings.upstreams) && Objects.equals(this.fallbacks, dnsProxySettings.fallbacks) && Objects.equals(this.fallbackDomains, dnsProxySettings.fallbackDomains) && this.detectSearchDomains == dnsProxySettings.detectSearchDomains && Objects.equals(this.dns64, dnsProxySettings.dns64) && Objects.equals(this.filterParams, dnsProxySettings.filterParams) && Objects.equals(this.listeners, dnsProxySettings.listeners) && Objects.equals(this.outboundProxy, dnsProxySettings.outboundProxy) && this.adblockRulesBlockingMode == dnsProxySettings.adblockRulesBlockingMode && this.hostsRulesBlockingMode == dnsProxySettings.hostsRulesBlockingMode && Objects.equals(this.customBlockingIpv4, dnsProxySettings.customBlockingIpv4) && Objects.equals(this.customBlockingIpv6, dnsProxySettings.customBlockingIpv6) && this.dnsCacheSize == dnsProxySettings.dnsCacheSize && this.optimisticCache == dnsProxySettings.optimisticCache && this.enableDNSSECOK == dnsProxySettings.enableDNSSECOK && this.enableRetransmissionHandling == dnsProxySettings.enableRetransmissionHandling && this.blockEch == dnsProxySettings.blockEch && this.blockH3Alpn == dnsProxySettings.blockH3Alpn && this.enableParallelUpstreamQueries == dnsProxySettings.enableParallelUpstreamQueries && this.enableFallbackOnUpstreamsFailure == dnsProxySettings.enableFallbackOnUpstreamsFailure && this.enableServfailOnUpstreamsFailure == dnsProxySettings.enableServfailOnUpstreamsFailure && this.enableHttp3 == dnsProxySettings.enableHttp3 && this.enablePostQuantumCryptography == dnsProxySettings.enablePostQuantumCryptography && this.upstreamTimeoutMs == dnsProxySettings.upstreamTimeoutMs;
    }

    public BlockingMode getAdblockRulesBlockingMode() {
        return this.adblockRulesBlockingMode;
    }

    public long getBlockedResponseTtlSecs() {
        return this.blockedResponseTtlSecs;
    }

    public String getCustomBlockingIpv4() {
        return this.customBlockingIpv4;
    }

    public String getCustomBlockingIpv6() {
        return this.customBlockingIpv6;
    }

    public Dns64Settings getDns64() {
        return this.dns64;
    }

    public long getDnsCacheSize() {
        return this.dnsCacheSize;
    }

    public List<String> getFallbackDomains() {
        return this.fallbackDomains;
    }

    public List<UpstreamSettings> getFallbacks() {
        return this.fallbacks;
    }

    public List<FilterParams> getFilterParams() {
        return this.filterParams;
    }

    public BlockingMode getHostsRulesBlockingMode() {
        return this.hostsRulesBlockingMode;
    }

    public List<ListenerSettings> getListeners() {
        return this.listeners;
    }

    public OutboundProxySettings getOutboundProxy() {
        return this.outboundProxy;
    }

    public long getUpstreamTimeoutMs() {
        return this.upstreamTimeoutMs;
    }

    public List<UpstreamSettings> getUpstreams() {
        return this.upstreams;
    }

    public int hashCode() {
        return Objects.hash(this.upstreams, this.fallbacks, this.fallbackDomains, Boolean.valueOf(this.detectSearchDomains), this.dns64, Long.valueOf(this.blockedResponseTtlSecs), this.filterParams, this.listeners, this.outboundProxy, Boolean.valueOf(this.ipv6Available), Boolean.valueOf(this.blockIpv6), this.adblockRulesBlockingMode, this.hostsRulesBlockingMode, this.customBlockingIpv4, this.customBlockingIpv6, Long.valueOf(this.dnsCacheSize), Boolean.valueOf(this.optimisticCache), Boolean.valueOf(this.enableDNSSECOK), Boolean.valueOf(this.enableRetransmissionHandling), Boolean.valueOf(this.blockEch), Boolean.valueOf(this.blockH3Alpn), Boolean.valueOf(this.enableParallelUpstreamQueries), Boolean.valueOf(this.enableFallbackOnUpstreamsFailure), Boolean.valueOf(this.enableServfailOnUpstreamsFailure), Boolean.valueOf(this.enableHttp3), Boolean.valueOf(this.enablePostQuantumCryptography), Long.valueOf(this.upstreamTimeoutMs));
    }

    public boolean isBlockEch() {
        return this.blockEch;
    }

    public boolean isBlockH3Alpn() {
        return this.blockH3Alpn;
    }

    public boolean isBlockIpv6() {
        return this.blockIpv6;
    }

    public boolean isDetectSearchDomains() {
        return this.detectSearchDomains;
    }

    public boolean isEnableFallbackOnUpstreamsFailure() {
        return this.enableFallbackOnUpstreamsFailure;
    }

    public boolean isEnableHttp3() {
        return this.enableHttp3;
    }

    public boolean isEnableParallelUpstreamQueries() {
        return this.enableParallelUpstreamQueries;
    }

    public boolean isEnablePostQuantumCryptography() {
        return this.enablePostQuantumCryptography;
    }

    public boolean isEnableRetransmissionHandling() {
        return this.enableRetransmissionHandling;
    }

    public boolean isEnableServfailOnUpstreamsFailure() {
        return this.enableServfailOnUpstreamsFailure;
    }

    public boolean isEnabledDNSSECOK() {
        return this.enableDNSSECOK;
    }

    public boolean isIpv6Available() {
        return this.ipv6Available;
    }

    public boolean isOptimisticCache() {
        return this.optimisticCache;
    }

    public void setAdblockRulesBlockingMode(BlockingMode adblockRulesBlockingMode) {
        this.adblockRulesBlockingMode = adblockRulesBlockingMode;
    }

    public void setBlockEch(boolean blockEch) {
        this.blockEch = blockEch;
    }

    public void setBlockH3Alpn(boolean blockH3Alpn) {
        this.blockH3Alpn = blockH3Alpn;
    }

    public void setBlockIpv6(boolean blockIpv6) {
        this.blockIpv6 = blockIpv6;
    }

    public void setBlockedResponseTtlSecs(long blockedResponseTtlSecs) {
        this.blockedResponseTtlSecs = blockedResponseTtlSecs;
    }

    public void setCustomBlockingIpv4(String customBlockingIpv4) {
        this.customBlockingIpv4 = customBlockingIpv4;
    }

    public void setCustomBlockingIpv6(String customBlockingIpv6) {
        this.customBlockingIpv6 = customBlockingIpv6;
    }

    public void setDetectSearchDomains(boolean detectSearchDomains) {
        this.detectSearchDomains = detectSearchDomains;
    }

    public void setDns64(Dns64Settings dns64) {
        this.dns64 = dns64;
    }

    public void setDnsCacheSize(long dnsCacheSize) {
        this.dnsCacheSize = dnsCacheSize;
    }

    public void setEnableFallbackOnUpstreamsFailure(boolean enableFallbackOnUpstreamsFailure) {
        this.enableFallbackOnUpstreamsFailure = enableFallbackOnUpstreamsFailure;
    }

    public void setEnableHttp3(boolean enableHttp3) {
        this.enableHttp3 = enableHttp3;
    }

    public void setEnableParallelUpstreamQueries(boolean enableParallelUpstreamQueries) {
        this.enableParallelUpstreamQueries = enableParallelUpstreamQueries;
    }

    public void setEnablePostQuantumCryptography(boolean enablePostQuantumCryptography) {
        this.enablePostQuantumCryptography = enablePostQuantumCryptography;
    }

    public void setEnableRetransmissionHandling(boolean enableRetransmissionHandling) {
        this.enableRetransmissionHandling = enableRetransmissionHandling;
    }

    public void setEnableServfailOnUpstreamsFailure(boolean enableServfailOnUpstreamsFailure) {
        this.enableServfailOnUpstreamsFailure = enableServfailOnUpstreamsFailure;
    }

    public void setFallbackDomains(List<String> fallbackDomains) {
        this.fallbackDomains = new ArrayList(fallbackDomains);
    }

    public void setFallbacks(List<UpstreamSettings> fallbacks) {
        this.fallbacks = new ArrayList(fallbacks);
    }

    public void setFilterParams(List<FilterParams> filterParams) {
        this.filterParams = new ArrayList(filterParams);
    }

    public void setHostsRulesBlockingMode(BlockingMode hostsRulesBlockingMode) {
        this.hostsRulesBlockingMode = hostsRulesBlockingMode;
    }

    public void setIpv6Available(boolean ipv6Available) {
        this.ipv6Available = ipv6Available;
    }

    public void setListeners(List<ListenerSettings> listeners) {
        this.listeners = new ArrayList(listeners);
    }

    public void setOptimisticCache(boolean optimisticCache) {
        this.optimisticCache = optimisticCache;
    }

    public void setOutboundProxy(OutboundProxySettings outboundProxy) {
        this.outboundProxy = outboundProxy;
    }

    public void setUpstreamTimeoutMs(long upstreamTimeoutMs) {
        this.upstreamTimeoutMs = upstreamTimeoutMs;
    }

    public void setUpstreams(List<UpstreamSettings> upstreams) {
        this.upstreams = new ArrayList(upstreams);
    }

    public void setFilterParams(Map<Integer, String> map, boolean z) {
        this.filterParams = new ArrayList(map.size());
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            getFilterParams().add(new FilterParams(entry.getKey().intValue(), entry.getValue(), z));
        }
    }
}
