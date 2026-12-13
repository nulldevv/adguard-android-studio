package com.adguard.corelibs.proxy;

import java.util.List;

public class FilteringConfig {
    private boolean adBlockingEnabled;
    private boolean adguardHeadersEnabled;
    private ClickedLinksInterceptionConfig clickedLinksInterception;
    private boolean compressHttpBody;
    private List<FilterConfig> filters;
    private HarWriter har;
    private String locale;
    private ParentalControl parentalControl;
    private Safebrowsing safebrowsing;
    private Stealthmode stealthmode;
    private int userFilterListId;
    private UserscriptConfig[] userscripts;

    public static class ClickedLinksInterceptionConfig {
        private boolean subscriptionEnabled;
        private boolean userscriptEnabled;

        public boolean isSubscriptionEnabled() {
            return this.subscriptionEnabled;
        }

        public boolean isUserscriptEnabled() {
            return this.userscriptEnabled;
        }

        public void setSubscriptionEnabled(boolean subscriptionEnabled) {
            this.subscriptionEnabled = subscriptionEnabled;
        }

        public void setUserscriptEnabled(boolean userscriptEnabled) {
            this.userscriptEnabled = userscriptEnabled;
        }
    }

    public static class FilterConfig {
        private String content;
        private int listId;
        private String name;
        private boolean strictBlocked;
        private boolean trusted;

        public String getContent() {
            return this.content;
        }

        public int getListId() {
            return this.listId;
        }

        public String getName() {
            return this.name;
        }

        public boolean getStrictBlocked() {
            return this.strictBlocked;
        }

        public boolean getTrusted() {
            return this.trusted;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public void setListId(int listId) {
            this.listId = listId;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setStrictBlocked(boolean strictBlocked) {
            this.strictBlocked = strictBlocked;
        }

        public void setTrusted(boolean trusted) {
            this.trusted = trusted;
        }
    }

    public static class HarWriter {
        private String location;

        public String getLocation() {
            return this.location;
        }

        public void setLocation(String location) {
            this.location = location;
        }
    }

    public static class ParentalControl {
        private String blacklist;
        private boolean blockAdultWebsites;
        private boolean blockExecutablesDownload;
        private String password;
        private boolean safeSearchEnabled;
        private String whitelist;

        public String getBlacklist() {
            return this.blacklist;
        }

        public boolean getBlockAdultWebsites() {
            return this.blockAdultWebsites;
        }

        public boolean getBlockExecutablesDownload() {
            return this.blockExecutablesDownload;
        }

        public String getPassword() {
            return this.password;
        }

        public boolean getSafeSearchEnabled() {
            return this.safeSearchEnabled;
        }

        public String getWhitelist() {
            return this.whitelist;
        }

        public void setBlacklist(String blacklist) {
            this.blacklist = blacklist;
        }

        public void setBlockAdultWebsites(boolean blockAdultWebsites) {
            this.blockAdultWebsites = blockAdultWebsites;
        }

        public void setBlockExecutablesDownload(boolean blockExecutablesDownload) {
            this.blockExecutablesDownload = blockExecutablesDownload;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public void setSafeSearchEnabled(boolean safeSearchEnabled) {
            this.safeSearchEnabled = safeSearchEnabled;
        }

        public void setWhitelist(String whitelist) {
            this.whitelist = whitelist;
        }
    }

    public static class Safebrowsing {
        private boolean sendAnonymousStatistics;

        public boolean getSendAnonymousStatistics() {
            return this.sendAnonymousStatistics;
        }

        public void setSendAnonymousStatistics(boolean sendAnonymousStatistics) {
            this.sendAnonymousStatistics = sendAnonymousStatistics;
        }
    }

    public static class Stealthmode {
        private AntiDpiConfig antiDpiConfig;
        private boolean blockBrowserFlash;
        private boolean blockBrowserJava;
        private boolean blockBrowserLocationApi;
        private boolean blockBrowserPushApi;
        private boolean blockFirstPartyCookies;
        private int blockFirstPartyCookiesMin;
        private boolean blockThirdPartyAuthorization;
        private boolean blockThirdPartyCookies;
        private int blockThirdPartyCookiesMin;
        private String customIp;
        private String customReferrer;
        private String customUserAgent;
        private boolean disableThirdPartyCache;
        private boolean hideIp;
        private boolean hideSearchQueries;
        private boolean hideUserAgent;
        private boolean preventWebRtcIpLeak;
        private boolean removeReferrerFromThirdPartyRequests;
        private boolean removeXClientDataHeader;
        private boolean sendDoNotTrackSignals;

        public static class AntiDpiConfig {
            private int clientHelloSplitFragmentSize;
            private SplitStrategy clientHelloSplitStrategy = SplitStrategy.TCP_FIXED;
            private boolean httpSpaceJuggling;
            private int httpSplitFragmentSize;
            private boolean increaseFirstPacketSize;
            private int splitDelayMs;

            public int getClientHelloSplitFragmentSize() {
                return this.clientHelloSplitFragmentSize;
            }

            public SplitStrategy getClientHelloSplitStrategy() {
                return this.clientHelloSplitStrategy;
            }

            public int getHttpSplitFragmentSize() {
                return this.httpSplitFragmentSize;
            }

            public int getSplitDelayMs() {
                return this.splitDelayMs;
            }

            public boolean isHttpSpaceJuggling() {
                return this.httpSpaceJuggling;
            }

            public boolean isIncreaseFirstPacketSize() {
                return this.increaseFirstPacketSize;
            }

            public void setClientHelloSplitFragmentSize(int clientHelloSplitFragmentSize) {
                this.clientHelloSplitFragmentSize = clientHelloSplitFragmentSize;
            }

            public void setClientHelloSplitStrategy(SplitStrategy clientHelloSplitStrategy) {
                this.clientHelloSplitStrategy = clientHelloSplitStrategy;
            }

            public void setHttpSpaceJuggling(boolean httpSpaceJuggling) {
                this.httpSpaceJuggling = httpSpaceJuggling;
            }

            public void setHttpSplitFragmentSize(int httpSplitFragmentSize) {
                this.httpSplitFragmentSize = httpSplitFragmentSize;
            }

            public void setIncreaseFirstPacketSize(boolean increaseFirstPacketSize) {
                this.increaseFirstPacketSize = increaseFirstPacketSize;
            }

            public void setSplitDelayMs(int splitDelayMs) {
                this.splitDelayMs = splitDelayMs;
            }
        }

        public AntiDpiConfig getAntiDpiConfig() {
            return this.antiDpiConfig;
        }

        public boolean getBlockBrowserFlash() {
            return this.blockBrowserFlash;
        }

        public boolean getBlockBrowserJava() {
            return this.blockBrowserJava;
        }

        public boolean getBlockBrowserLocationApi() {
            return this.blockBrowserLocationApi;
        }

        public boolean getBlockBrowserPushApi() {
            return this.blockBrowserPushApi;
        }

        public boolean getBlockFirstPartyCookies() {
            return this.blockFirstPartyCookies;
        }

        public int getBlockFirstPartyCookiesMin() {
            return this.blockFirstPartyCookiesMin;
        }

        public boolean getBlockThirdPartyAuthorization() {
            return this.blockThirdPartyAuthorization;
        }

        public boolean getBlockThirdPartyCookies() {
            return this.blockThirdPartyCookies;
        }

        public int getBlockThirdPartyCookiesMin() {
            return this.blockThirdPartyCookiesMin;
        }

        public String getCustomIp() {
            return this.customIp;
        }

        public String getCustomReferrer() {
            return this.customReferrer;
        }

        public String getCustomUserAgent() {
            return this.customUserAgent;
        }

        public boolean getDisableThirdPartyCache() {
            return this.disableThirdPartyCache;
        }

        public boolean getHideIp() {
            return this.hideIp;
        }

        public boolean getHideSearchQueries() {
            return this.hideSearchQueries;
        }

        public boolean getHideUserAgent() {
            return this.hideUserAgent;
        }

        public boolean getPreventWebRtcIpLeak() {
            return this.preventWebRtcIpLeak;
        }

        public boolean getRemoveReferrerFromThirdPartyRequests() {
            return this.removeReferrerFromThirdPartyRequests;
        }

        public boolean getRemoveXClientDataHeader() {
            return this.removeXClientDataHeader;
        }

        public boolean getSendDoNotTrackSignals() {
            return this.sendDoNotTrackSignals;
        }

        public void setAntiDpiConfig(AntiDpiConfig antiDpiConfig) {
            this.antiDpiConfig = antiDpiConfig;
        }

        public void setBlockBrowserFlash(boolean blockBrowserFlash) {
            this.blockBrowserFlash = blockBrowserFlash;
        }

        public void setBlockBrowserJava(boolean blockBrowserJava) {
            this.blockBrowserJava = blockBrowserJava;
        }

        public void setBlockBrowserLocationApi(boolean blockBrowserLocationApi) {
            this.blockBrowserLocationApi = blockBrowserLocationApi;
        }

        public void setBlockBrowserPushApi(boolean blockBrowserPushApi) {
            this.blockBrowserPushApi = blockBrowserPushApi;
        }

        public void setBlockFirstPartyCookies(boolean blockFirstPartyCookies) {
            this.blockFirstPartyCookies = blockFirstPartyCookies;
        }

        public void setBlockFirstPartyCookiesMin(int blockFirstPartyCookiesMin) {
            this.blockFirstPartyCookiesMin = blockFirstPartyCookiesMin;
        }

        public void setBlockThirdPartyAuthorization(boolean blockThirdPartyAuthorization) {
            this.blockThirdPartyAuthorization = blockThirdPartyAuthorization;
        }

        public void setBlockThirdPartyCookies(boolean blockThirdPartyCookies) {
            this.blockThirdPartyCookies = blockThirdPartyCookies;
        }

        public void setBlockThirdPartyCookiesMin(int blockThirdPartyCookiesMin) {
            this.blockThirdPartyCookiesMin = blockThirdPartyCookiesMin;
        }

        public void setCustomIp(String customIp) {
            this.customIp = customIp;
        }

        public void setCustomReferrer(String customReferrer) {
            this.customReferrer = customReferrer;
        }

        public void setCustomUserAgent(String customUserAgent) {
            this.customUserAgent = customUserAgent;
        }

        public void setDisableThirdPartyCache(boolean disableThirdPartyCache) {
            this.disableThirdPartyCache = disableThirdPartyCache;
        }

        public void setHideIp(boolean hideIp) {
            this.hideIp = hideIp;
        }

        public void setHideSearchQueries(boolean hideSearchQueries) {
            this.hideSearchQueries = hideSearchQueries;
        }

        public void setHideUserAgent(boolean hideUserAgent) {
            this.hideUserAgent = hideUserAgent;
        }

        public void setPreventWebRtcIpLeak(boolean preventWebRtcIpLeak) {
            this.preventWebRtcIpLeak = preventWebRtcIpLeak;
        }

        public void setRemoveReferrerFromThirdPartyRequests(boolean removeReferrerFromThirdPartyRequests) {
            this.removeReferrerFromThirdPartyRequests = removeReferrerFromThirdPartyRequests;
        }

        public void setRemoveXClientDataHeader(boolean removeXClientDataHeader) {
            this.removeXClientDataHeader = removeXClientDataHeader;
        }

        public void setSendDoNotTrackSignals(boolean sendDoNotTrackSignals) {
            this.sendDoNotTrackSignals = sendDoNotTrackSignals;
        }
    }

    public static class UserscriptConfig {
        private String metaData;
        private String userjsData;

        public UserscriptConfig(String metaData, String userjsData) {
            this.metaData = metaData;
            this.userjsData = userjsData;
        }

        public String getMetaData() {
            return this.metaData;
        }

        public String getUserjsData() {
            return this.userjsData;
        }
    }

    public ClickedLinksInterceptionConfig getClickedLinksInterceptionConfiguration() {
        return this.clickedLinksInterception;
    }

    public List<FilterConfig> getFilters() {
        return this.filters;
    }

    public Object[] getFiltersJNI() {
        if (getFilters() == null) {
            return null;
        }
        List<FilterConfig> filters = getFilters();
        int[] iArr = new int[filters.size()];
        String[] strArr = new String[filters.size()];
        String[] strArr2 = new String[filters.size()];
        boolean[] zArr = new boolean[filters.size()];
        boolean[] zArr2 = new boolean[filters.size()];
        int i = 0;
        for (FilterConfig filterConfig : filters) {
            iArr[i] = filterConfig.getListId();
            strArr[i] = filterConfig.getName();
            strArr2[i] = filterConfig.getContent();
            zArr[i] = filterConfig.getTrusted();
            zArr2[i] = filterConfig.getStrictBlocked();
            i++;
        }
        return new Object[]{iArr, strArr, strArr2, zArr, zArr2};
    }

    public HarWriter getHarWriteConfig() {
        return this.har;
    }

    public String getLocale() {
        return this.locale;
    }

    public ParentalControl getParentalControlConfig() {
        return this.parentalControl;
    }

    public Safebrowsing getSafebrowsingConfig() {
        return this.safebrowsing;
    }

    public Stealthmode getStealthmodeConfig() {
        return this.stealthmode;
    }

    public int getUserFilterListId() {
        return this.userFilterListId;
    }

    public UserscriptConfig[] getUserscripts() {
        return this.userscripts;
    }

    public boolean isAdBlockingEnabled() {
        return this.adBlockingEnabled;
    }

    public boolean isAdguardHeadersEnabled() {
        return this.adguardHeadersEnabled;
    }

    public boolean isCompressHttpBody() {
        return this.compressHttpBody;
    }

    public void setAdBlockingEnabled(boolean adBlockingEnabled) {
        this.adBlockingEnabled = adBlockingEnabled;
    }

    public void setAdguardHeadersEnabled(boolean adguardHeadersEnabled) {
        this.adguardHeadersEnabled = adguardHeadersEnabled;
    }

    public void setClickedLinksInterceptionConfig(ClickedLinksInterceptionConfig clickedLinksInterception) {
        this.clickedLinksInterception = clickedLinksInterception;
    }

    public void setCompressHttpBody(boolean compressHttpBody) {
        this.compressHttpBody = compressHttpBody;
    }

    public void setFilters(List<FilterConfig> filters) {
        this.filters = filters;
    }

    public void setHarWriterConfig(HarWriter har) {
        this.har = har;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public void setParentalControlConfig(ParentalControl parentalControl) {
        this.parentalControl = parentalControl;
    }

    public void setSafebrowsingConfig(Safebrowsing safebrowsing) {
        this.safebrowsing = safebrowsing;
    }

    public void setStealthmodeConfig(Stealthmode stealthmode) {
        this.stealthmode = stealthmode;
    }

    public void setUserFilterListId(int userFilterListId) {
        this.userFilterListId = userFilterListId;
    }

    public void setUserscripts(UserscriptConfig[] userscripts) {
        this.userscripts = userscripts;
    }
}
