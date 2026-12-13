package com.adguard.corelibs.proxy;

public class DefaultFilteringSettings {
    private final String altInjectionsHost;
    private final boolean compressHttpBodyEnabled;
    private final String crliteAttachmentsUrl;
    private final String crliteChannel;
    private final String crliteRecordsUrl;
    private final int defaultChSplitFragmentSize;
    private final SplitStrategy defaultChSplitStrategy;
    private final int defaultHttpSplitFragmentSize;
    private final int defaultSplitDelayMs;
    private final boolean enableCrlite;
    private final boolean enableEch;
    private final boolean enableSafeBrowsingV2;
    private final boolean enableTLS13;
    private final boolean enforceCertificateTransparency;
    private final boolean filterDnsTransparently;
    private final String[] filterPreprocessingDefines;
    private final boolean filterSecureDns;
    private final boolean filterSecureDnsTransparently;
    private final int firstPartyCookiesTtlMin;
    private final String hiddenIp;
    private final boolean http3FilteringEnabled;
    private final boolean httpSpaceJugglingEnabled;
    private final boolean increaseFirstPacketSizeEnabled;
    private final String injectionsHost;
    private final boolean keepAliveEnabled;
    private final int keepAliveIntervalSecs;
    private final int keepAliveTimeoutSecs;
    private final boolean ocspCheckEnabled;
    private final int safebrowsingBackoffTimeoutSeconds;
    private final int safebrowsingCacheEntryTimeoutSeconds;
    private final String safebrowsingDnsApiHost;
    private final String safebrowsingV2ApiHost;
    private final int thirdPartyCookiesTtlMin;

    public DefaultFilteringSettings(String hiddenIp, int firstPartyCookiesTtlMin, int thirdPartyCookiesTtlMin, String injectionsHost, String altInjectionsHost, int safebrowsingCacheEntryTimeoutSeconds, int safebrowsingBackoffTimeoutSeconds, String safebrowsingDnsApiHost, String safebrowsingV2ApiHost, boolean compressHttpBodyEnabled, int defaultChSplitFragmentSize, int i6, int defaultHttpSplitFragmentSize, int defaultSplitDelayMs, boolean httpSpaceJugglingEnabled, boolean increaseFirstPacketSizeEnabled, boolean enableTLS13, boolean ocspCheckEnabled, boolean filterSecureDns, boolean filterSecureDnsTransparently, boolean enforceCertificateTransparency, boolean enableEch, boolean keepAliveEnabled, int keepAliveIntervalSecs, int keepAliveTimeoutSecs, String[] filterPreprocessingDefines, boolean http3FilteringEnabled, boolean filterDnsTransparently, String crliteRecordsUrl, String crliteAttachmentsUrl, String crliteChannel, boolean enableCrlite, boolean enableSafeBrowsingV2) {
        this.hiddenIp = hiddenIp;
        this.firstPartyCookiesTtlMin = firstPartyCookiesTtlMin;
        this.thirdPartyCookiesTtlMin = thirdPartyCookiesTtlMin;
        this.injectionsHost = injectionsHost;
        this.altInjectionsHost = altInjectionsHost;
        this.safebrowsingCacheEntryTimeoutSeconds = safebrowsingCacheEntryTimeoutSeconds;
        this.safebrowsingBackoffTimeoutSeconds = safebrowsingBackoffTimeoutSeconds;
        this.safebrowsingDnsApiHost = safebrowsingDnsApiHost;
        this.safebrowsingV2ApiHost = safebrowsingV2ApiHost;
        this.compressHttpBodyEnabled = compressHttpBodyEnabled;
        this.defaultChSplitFragmentSize = defaultChSplitFragmentSize;
        this.defaultChSplitStrategy = SplitStrategy.fromCode(i6);
        this.defaultHttpSplitFragmentSize = defaultHttpSplitFragmentSize;
        this.defaultSplitDelayMs = defaultSplitDelayMs;
        this.httpSpaceJugglingEnabled = httpSpaceJugglingEnabled;
        this.increaseFirstPacketSizeEnabled = increaseFirstPacketSizeEnabled;
        this.enableTLS13 = enableTLS13;
        this.ocspCheckEnabled = ocspCheckEnabled;
        this.filterSecureDns = filterSecureDns;
        this.filterSecureDnsTransparently = filterSecureDnsTransparently;
        this.enforceCertificateTransparency = enforceCertificateTransparency;
        this.enableEch = enableEch;
        this.keepAliveEnabled = keepAliveEnabled;
        this.keepAliveIntervalSecs = keepAliveIntervalSecs;
        this.keepAliveTimeoutSecs = keepAliveTimeoutSecs;
        this.filterPreprocessingDefines = filterPreprocessingDefines;
        this.http3FilteringEnabled = http3FilteringEnabled;
        this.filterDnsTransparently = filterDnsTransparently;
        this.crliteRecordsUrl = crliteRecordsUrl;
        this.crliteAttachmentsUrl = crliteAttachmentsUrl;
        this.crliteChannel = crliteChannel;
        this.enableCrlite = enableCrlite;
        this.enableSafeBrowsingV2 = enableSafeBrowsingV2;
    }

    public String getAltInjectionsHost() {
        return this.altInjectionsHost;
    }

    public String getCrliteAttachmentsUrl() {
        return this.crliteAttachmentsUrl;
    }

    public String getCrliteChannel() {
        return this.crliteChannel;
    }

    public String getCrliteRecordsUrl() {
        return this.crliteRecordsUrl;
    }

    public int getDefaultChSplitFragmentSize() {
        return this.defaultChSplitFragmentSize;
    }

    public SplitStrategy getDefaultChSplitStrategy() {
        return this.defaultChSplitStrategy;
    }

    public int getDefaultHttpSplitFragmentSize() {
        return this.defaultHttpSplitFragmentSize;
    }

    public int getDefaultSplitDelayMs() {
        return this.defaultSplitDelayMs;
    }

    public String[] getFilterPreprocessingDefines() {
        return this.filterPreprocessingDefines;
    }

    public int getFirstPartyCookiesTtlMin() {
        return this.firstPartyCookiesTtlMin;
    }

    public String getHiddenIp() {
        return this.hiddenIp;
    }

    public String getInjectionsHost() {
        return this.injectionsHost;
    }

    public int getKeepAliveIntervalSecs() {
        return this.keepAliveIntervalSecs;
    }

    public int getKeepAliveTimeoutSecs() {
        return this.keepAliveTimeoutSecs;
    }

    public int getSafebrowsingBackoffTimeoutSeconds() {
        return this.safebrowsingBackoffTimeoutSeconds;
    }

    public int getSafebrowsingCacheEntryTimeoutSeconds() {
        return this.safebrowsingCacheEntryTimeoutSeconds;
    }

    public String getSafebrowsingDnsApiHost() {
        return this.safebrowsingDnsApiHost;
    }

    public String getSafebrowsingV2ApiHost() {
        return this.safebrowsingV2ApiHost;
    }

    public int getThirdPartyCookiesTtlMin() {
        return this.thirdPartyCookiesTtlMin;
    }

    public boolean isCompressHttpBodyEnabled() {
        return this.compressHttpBodyEnabled;
    }

    public boolean isEnableCrlite() {
        return this.enableCrlite;
    }

    public boolean isEnableEch() {
        return this.enableEch;
    }

    public boolean isEnableSafeBrowsingV2() {
        return this.enableSafeBrowsingV2;
    }

    public boolean isEnableTLS13() {
        return this.enableTLS13;
    }

    public boolean isEnforceCertificateTransparency() {
        return this.enforceCertificateTransparency;
    }

    public boolean isFilterDnsTransparently() {
        return this.filterDnsTransparently;
    }

    public boolean isFilterSecureDns() {
        return this.filterSecureDns;
    }

    public boolean isFilterSecureDnsTransparently() {
        return this.filterSecureDnsTransparently;
    }

    public boolean isHttp3FilteringEnabled() {
        return this.http3FilteringEnabled;
    }

    public boolean isHttpSpaceJugglingEnabled() {
        return this.httpSpaceJugglingEnabled;
    }

    public boolean isIncreaseFirstPacketSizeEnabled() {
        return this.increaseFirstPacketSizeEnabled;
    }

    public boolean isKeepAliveEnabled() {
        return this.keepAliveEnabled;
    }

    public boolean isOcspCheckEnabled() {
        return this.ocspCheckEnabled;
    }
}
