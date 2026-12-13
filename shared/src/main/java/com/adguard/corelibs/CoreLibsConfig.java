package com.adguard.corelibs;

import java.util.Arrays;
import java.util.List;

public class CoreLibsConfig {
    private final String appName;
    private final int appUpdateChannel;
    private final String appVersion;
    private final String corelibsDirectoryPath;
    private final boolean crliteEnabled;
    private final DefaultOverrides overrides = new DefaultOverrides();
    private final boolean safebrowsingV2Enabled;

    public enum AppUpdateChannel {
        RELEASE,
        BETA,
        NIGHTLY
    }

    public static class DefaultOverrides {
        private String altInjectionsHost;
        private String crliteAttachmentsUrl;
        private String crliteChannel;
        private String crliteRecordsUrl;
        private String injectionsHost;
        private String[] injectionsHostIps;
        private int safebrowsingBackoffTimeoutSeconds;
        private int safebrowsingCacheEntryTimeoutSeconds;
        private String safebrowsingDnsApiHost;
        private String safebrowsingV2ApiHost;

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

        public String getInjectionsHost() {
            return this.injectionsHost;
        }

        public List<String> getInjectionsHostIps() {
            return Arrays.asList(this.injectionsHostIps);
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

        public void setAltInjectionsHost(String altInjectionsHost) {
            this.altInjectionsHost = altInjectionsHost;
        }

        public void setCrliteAttachmentsUrl(String crliteAttachmentsUrl) {
            this.crliteAttachmentsUrl = crliteAttachmentsUrl;
        }

        public void setCrliteChannel(String crliteChannel) {
            this.crliteChannel = crliteChannel;
        }

        public void setCrliteRecordsUrl(String crliteRecordsUrl) {
            this.crliteRecordsUrl = crliteRecordsUrl;
        }

        public void setInjectionsHost(String injectionsHost) {
            this.injectionsHost = injectionsHost;
        }

        public void setInjectionsHostIps(List<String> list) {
            this.injectionsHostIps = list != null ? (String[]) list.toArray(new String[0]) : null;
        }

        public void setSafebrowsingBackoffTimeoutSeconds(int safebrowsingBackoffTimeoutSeconds) {
            this.safebrowsingBackoffTimeoutSeconds = safebrowsingBackoffTimeoutSeconds;
        }

        public void setSafebrowsingCacheEntryTimeoutSeconds(int safebrowsingCacheEntryTimeoutSeconds) {
            this.safebrowsingCacheEntryTimeoutSeconds = safebrowsingCacheEntryTimeoutSeconds;
        }

        public void setSafebrowsingDnsApiHost(String safebrowsingDnsApiHost) {
            this.safebrowsingDnsApiHost = safebrowsingDnsApiHost;
        }

        public void setSafebrowsingV2ApiHost(String safebrowsingV2ApiHost) {
            this.safebrowsingV2ApiHost = safebrowsingV2ApiHost;
        }
    }

    public CoreLibsConfig(String corelibsDirectoryPath, String appName, String appVersion, AppUpdateChannel appUpdateChannel, boolean safebrowsingV2Enabled, boolean crliteEnabled) {
        this.corelibsDirectoryPath = corelibsDirectoryPath;
        this.appName = appName;
        this.appVersion = appVersion;
        this.appUpdateChannel = appUpdateChannel.ordinal();
        this.safebrowsingV2Enabled = safebrowsingV2Enabled;
        this.crliteEnabled = crliteEnabled;
    }

    public String getAppName() {
        return this.appName;
    }

    public AppUpdateChannel getAppUpdateChannel() {
        return AppUpdateChannel.values()[this.appUpdateChannel];
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCorelibsDirectoryPath() {
        return this.corelibsDirectoryPath;
    }

    public boolean isCrliteEnabled() {
        return this.crliteEnabled;
    }

    public boolean isSafebrowsingV2Enabled() {
        return this.safebrowsingV2Enabled;
    }

    public DefaultOverrides overrides() {
        return this.overrides;
    }
}
