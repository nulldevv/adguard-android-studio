package com.adguard.corelibs.proxy;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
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

        public void setSubscriptionEnabled(boolean z9) {
            this.subscriptionEnabled = z9;
        }

        public void setUserscriptEnabled(boolean z9) {
            this.userscriptEnabled = z9;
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

        public void setContent(String str) {
            this.content = str;
        }

        public void setListId(int i10) {
            this.listId = i10;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setStrictBlocked(boolean z9) {
            this.strictBlocked = z9;
        }

        public void setTrusted(boolean z9) {
            this.trusted = z9;
        }
    }

    public static class HarWriter {
        private String location;

        public String getLocation() {
            return this.location;
        }

        public void setLocation(String str) {
            this.location = str;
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

        public void setBlacklist(String str) {
            this.blacklist = str;
        }

        public void setBlockAdultWebsites(boolean z9) {
            this.blockAdultWebsites = z9;
        }

        public void setBlockExecutablesDownload(boolean z9) {
            this.blockExecutablesDownload = z9;
        }

        public void setPassword(String str) {
            this.password = str;
        }

        public void setSafeSearchEnabled(boolean z9) {
            this.safeSearchEnabled = z9;
        }

        public void setWhitelist(String str) {
            this.whitelist = str;
        }
    }

    public static class Safebrowsing {
        private boolean sendAnonymousStatistics;

        public boolean getSendAnonymousStatistics() {
            return this.sendAnonymousStatistics;
        }

        public void setSendAnonymousStatistics(boolean z9) {
            this.sendAnonymousStatistics = z9;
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

            public void setClientHelloSplitFragmentSize(int i10) {
                this.clientHelloSplitFragmentSize = i10;
            }

            public void setClientHelloSplitStrategy(SplitStrategy splitStrategy) {
                this.clientHelloSplitStrategy = splitStrategy;
            }

            public void setHttpSpaceJuggling(boolean z9) {
                this.httpSpaceJuggling = z9;
            }

            public void setHttpSplitFragmentSize(int i10) {
                this.httpSplitFragmentSize = i10;
            }

            public void setIncreaseFirstPacketSize(boolean z9) {
                this.increaseFirstPacketSize = z9;
            }

            public void setSplitDelayMs(int i10) {
                this.splitDelayMs = i10;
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

        public void setBlockBrowserFlash(boolean z9) {
            this.blockBrowserFlash = z9;
        }

        public void setBlockBrowserJava(boolean z9) {
            this.blockBrowserJava = z9;
        }

        public void setBlockBrowserLocationApi(boolean z9) {
            this.blockBrowserLocationApi = z9;
        }

        public void setBlockBrowserPushApi(boolean z9) {
            this.blockBrowserPushApi = z9;
        }

        public void setBlockFirstPartyCookies(boolean z9) {
            this.blockFirstPartyCookies = z9;
        }

        public void setBlockFirstPartyCookiesMin(int i10) {
            this.blockFirstPartyCookiesMin = i10;
        }

        public void setBlockThirdPartyAuthorization(boolean z9) {
            this.blockThirdPartyAuthorization = z9;
        }

        public void setBlockThirdPartyCookies(boolean z9) {
            this.blockThirdPartyCookies = z9;
        }

        public void setBlockThirdPartyCookiesMin(int i10) {
            this.blockThirdPartyCookiesMin = i10;
        }

        public void setCustomIp(String str) {
            this.customIp = str;
        }

        public void setCustomReferrer(String str) {
            this.customReferrer = str;
        }

        public void setCustomUserAgent(String str) {
            this.customUserAgent = str;
        }

        public void setDisableThirdPartyCache(boolean z9) {
            this.disableThirdPartyCache = z9;
        }

        public void setHideIp(boolean z9) {
            this.hideIp = z9;
        }

        public void setHideSearchQueries(boolean z9) {
            this.hideSearchQueries = z9;
        }

        public void setHideUserAgent(boolean z9) {
            this.hideUserAgent = z9;
        }

        public void setPreventWebRtcIpLeak(boolean z9) {
            this.preventWebRtcIpLeak = z9;
        }

        public void setRemoveReferrerFromThirdPartyRequests(boolean z9) {
            this.removeReferrerFromThirdPartyRequests = z9;
        }

        public void setRemoveXClientDataHeader(boolean z9) {
            this.removeXClientDataHeader = z9;
        }

        public void setSendDoNotTrackSignals(boolean z9) {
            this.sendDoNotTrackSignals = z9;
        }
    }

    public static class UserscriptConfig {
        private String metaData;
        private String userjsData;

        public UserscriptConfig(String str, String str2) {
            this.metaData = str;
            this.userjsData = str2;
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
        int i10 = 0;
        for (FilterConfig filterConfig : filters) {
            iArr[i10] = filterConfig.getListId();
            strArr[i10] = filterConfig.getName();
            strArr2[i10] = filterConfig.getContent();
            zArr[i10] = filterConfig.getTrusted();
            zArr2[i10] = filterConfig.getStrictBlocked();
            i10++;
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

    public void setAdBlockingEnabled(boolean z9) {
        this.adBlockingEnabled = z9;
    }

    public void setAdguardHeadersEnabled(boolean z9) {
        this.adguardHeadersEnabled = z9;
    }

    public void setClickedLinksInterceptionConfig(ClickedLinksInterceptionConfig clickedLinksInterceptionConfig) {
        this.clickedLinksInterception = clickedLinksInterceptionConfig;
    }

    public void setCompressHttpBody(boolean z9) {
        this.compressHttpBody = z9;
    }

    public void setFilters(List<FilterConfig> list) {
        this.filters = list;
    }

    public void setHarWriterConfig(HarWriter harWriter) {
        this.har = harWriter;
    }

    public void setLocale(String str) {
        this.locale = str;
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

    public void setUserFilterListId(int i10) {
        this.userFilterListId = i10;
    }

    public void setUserscripts(UserscriptConfig[] userscriptConfigArr) {
        this.userscripts = userscriptConfigArr;
    }
}
