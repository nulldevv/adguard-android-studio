package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import com.adguard.corelibs.network.OutboundProxyConfig;
import java.util.ArrayList;
import java.util.List;

public class ProxyServerConfig {
    private String applicationId;
    private boolean filterDnsTransparently;
    private FilteringConfig filtering;
    private String[] httpDowngradeAppNames;
    private HttpsFiltering https;
    private Keepalive keepalive;
    private int localApiServerPort;
    private int localDnsProxyTcpPort;
    private OutboundProxyConfig outboundProxyConfig;

    public enum HardcodedRootCert {
        RU;

        public static native String getAlias0(int i);

        public String getAlias() {
            return getAlias0(ordinal());
        }
    }

    public static class HttpsFiltering {
        private String alwaysFilterEvDomainList;
        private String blacklist;
        private String certificatesCache;
        private EchClient echClient;
        private boolean filterEvCertificates;
        private FilterSecureDns filterSecureDns;
        private boolean http3FilteringEnabled;
        private Mode mode;
        private byte[] rootCertificate;
        private byte[] rootCertificateKey;
        private byte[] secondaryCertificate;
        private byte[] secondaryCertificateKey;
        private String whitelist;
        private boolean enableTLS13 = ProxyUtils.getDefaultFilteringSettings().isEnableTLS13();
        private boolean ocspCheckEnabled = ProxyUtils.getDefaultFilteringSettings().isOcspCheckEnabled();
        private boolean enforceCertificateTransparency = ProxyUtils.getDefaultFilteringSettings().isEnforceCertificateTransparency();
        private List<PerAppTrustConfig> perAppTrustConfigs = new ArrayList<>();

        public static class EchClient {
            private int localDnsProxyTcpPort;

            public int getLocalDnsProxyTcpPort() {
                return this.localDnsProxyTcpPort;
            }

            public void setLocalDnsProxyTcpPort(int localDnsProxyTcpPort) {
                this.localDnsProxyTcpPort = localDnsProxyTcpPort;
            }

            @NonNull
            public String toString() {
                return "EchClient{localDnsProxyTcpPort=" + this.localDnsProxyTcpPort + '}';
            }
        }

        public static class FilterSecureDns {
            private int localDnsProxyTcpPort;

            public int getLocalDnsProxyTcpPort() {
                return this.localDnsProxyTcpPort;
            }

            public void setLocalDnsProxyTcpPort(int localDnsProxyTcpPort) {
                this.localDnsProxyTcpPort = localDnsProxyTcpPort;
            }

            @NonNull
            public String toString() {
                return "FilterSecureDns{localDnsProxyTcpPort=" + this.localDnsProxyTcpPort + '}';
            }
        }

        public enum Mode {
            BLACKLIST,
            WHITELIST
        }

        public String getAlwaysFilterEvDomainList() {
            return this.alwaysFilterEvDomainList;
        }

        public String getBlacklist() {
            return this.blacklist;
        }

        public String getCertificatesCache() {
            return this.certificatesCache;
        }

        public EchClient getEchClient() {
            return this.echClient;
        }

        public FilterSecureDns getFilterSecureDns() {
            return this.filterSecureDns;
        }

        public Mode getMode() {
            return this.mode;
        }

        public List<PerAppTrustConfig> getPerAppTrustConfigs() {
            return this.perAppTrustConfigs;
        }

        public byte[] getRootCertificate() {
            return this.rootCertificate;
        }

        public byte[] getRootCertificateKey() {
            return this.rootCertificateKey;
        }

        public byte[] getSecondaryCertificate() {
            return this.secondaryCertificate;
        }

        public byte[] getSecondaryCertificateKey() {
            return this.secondaryCertificateKey;
        }

        public String getWhitelist() {
            return this.whitelist;
        }

        public boolean isEnableTLS13() {
            return this.enableTLS13;
        }

        public boolean isEnforceCertificateTransparency() {
            return this.enforceCertificateTransparency;
        }

        public boolean isFilterEvCertificates() {
            return this.filterEvCertificates;
        }

        public boolean isHttp3FilteringEnabled() {
            return this.http3FilteringEnabled;
        }

        public boolean isOcspCheckEnable() {
            return this.ocspCheckEnabled;
        }

        public void setAlwaysFilterEvDomainList(String alwaysFilterEvDomainList) {
            this.alwaysFilterEvDomainList = alwaysFilterEvDomainList;
        }

        public void setBlacklist(String blacklist) {
            this.blacklist = blacklist;
        }

        public void setCertificatesCache(String certificatesCache) {
            this.certificatesCache = certificatesCache;
        }

        public void setEchClient(EchClient echClient) {
            this.echClient = echClient;
        }

        public void setEnableTLS13(boolean enableTLS13) {
            this.enableTLS13 = enableTLS13;
        }

        public void setEnforceCertificateTransparency(boolean enforceCertificateTransparency) {
            this.enforceCertificateTransparency = enforceCertificateTransparency;
        }

        public void setFilterEvCertificates(boolean filterEvCertificates) {
            this.filterEvCertificates = filterEvCertificates;
        }

        public void setFilterSecureDns(FilterSecureDns filterSecureDns) {
            this.filterSecureDns = filterSecureDns;
        }

        public void setHttp3FilteringEnabled(boolean http3FilteringEnabled) {
            this.http3FilteringEnabled = http3FilteringEnabled;
        }

        public void setMode(Mode mode) {
            this.mode = mode;
        }

        public void setOcspCheckEnable(boolean ocspCheckEnabled) {
            this.ocspCheckEnabled = ocspCheckEnabled;
        }

        public void setPerAppTrustConfigs(List<PerAppTrustConfig> perAppTrustConfigs) {
            this.perAppTrustConfigs = perAppTrustConfigs;
        }

        public void setRootCertificate(byte[] rootCertificate) {
            this.rootCertificate = rootCertificate;
        }

        public void setRootCertificateKey(byte[] rootCertificateKey) {
            this.rootCertificateKey = rootCertificateKey;
        }

        public void setSecondaryCertificate(byte[] secondaryCertificate) {
            this.secondaryCertificate = secondaryCertificate;
        }

        public void setSecondaryCertificateKey(byte[] secondaryCertificateKey) {
            this.secondaryCertificateKey = secondaryCertificateKey;
        }

        public void setWhitelist(String whitelist) {
            this.whitelist = whitelist;
        }

        @NonNull
        public String toString() {
            String str;
            String str2;
            String str3;
            StringBuilder sb = new StringBuilder();
            sb.append("HttpsFilteringConfig{rootCertificate=");
            String str4 = "null";
            if (this.rootCertificate == null) {
                str = "null";
            } else {
                str = "byte[" + this.rootCertificate.length + "]";
            }
            sb.append(str);
            sb.append(", rootCertificateKey=");
            if (this.rootCertificateKey == null) {
                str2 = "null";
            } else {
                str2 = "byte[" + this.rootCertificateKey.length + "]";
            }
            sb.append(str2);
            sb.append(", secondaryCertificate=");
            if (this.secondaryCertificate == null) {
                str3 = "null";
            } else {
                str3 = "byte[" + this.secondaryCertificate.length + "]";
            }
            sb.append(str3);
            sb.append(", secondaryCertificateKey=");
            if (this.secondaryCertificateKey != null) {
                str4 = "byte[" + this.secondaryCertificateKey.length + "]";
            }
            sb.append(str4);
            sb.append(", certificatesCache='");
            sb.append(this.certificatesCache);
            sb.append('\'');
            sb.append(", filterEvCertificates=");
            sb.append(this.filterEvCertificates);
            sb.append(", alwaysFilterEvDomainList='");
            sb.append(this.alwaysFilterEvDomainList);
            sb.append('\'');
            sb.append(", mode=");
            sb.append(this.mode);
            sb.append(", whitelist='");
            sb.append(this.whitelist);
            sb.append('\'');
            sb.append(", blacklist='");
            sb.append(this.blacklist);
            sb.append('\'');
            sb.append(", enableTLS13=");
            sb.append(this.enableTLS13);
            sb.append(", ocspCheckEnabled=");
            sb.append(this.ocspCheckEnabled);
            sb.append(", enforceCertificateTransparency=");
            sb.append(this.enforceCertificateTransparency);
            sb.append(", filterSecureDns=");
            sb.append(this.filterSecureDns);
            sb.append(", echClient=");
            sb.append(this.echClient);
            sb.append(", http3FilteringEnabled=");
            sb.append(this.http3FilteringEnabled);
            sb.append(", perAppTrustConfigs=");
            sb.append(this.perAppTrustConfigs);
            sb.append('}');
            return sb.toString();
        }
    }

    public static class Keepalive {
        private int idleTimeSeconds;
        private int timeoutSeconds;

        public int getIdleTimeSeconds() {
            return this.idleTimeSeconds;
        }

        public int getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public void setIdleTimeSeconds(int idleTimeSeconds) {
            this.idleTimeSeconds = idleTimeSeconds;
        }

        public void setTimeoutSeconds(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
        }

        @NonNull
        public String toString() {
            return "Keepalive{idleTimeSeconds=" + this.idleTimeSeconds + ", timeoutSeconds=" + this.timeoutSeconds + '}';
        }
    }

    public static class PerAppTrustConfig {
        private String addTrusted;
        private String appName;

        public String getAddTrusted() {
            return this.addTrusted;
        }

        public String getAppName() {
            return this.appName;
        }

        public void setAddTrusted(String addTrusted) {
            this.addTrusted = addTrusted;
        }

        public void setAppName(String appName) {
            this.appName = appName;
        }

        @NonNull
        public String toString() {
            return "PerAppTrustConfig{appName='" + this.appName + "', addTrusted='" + this.addTrusted + "'}";
        }
    }

    public String getApplicationId() {
        return this.applicationId;
    }

    public FilteringConfig getFilteringConfig() {
        return this.filtering;
    }

    public String[] getHttpDowngradeAppNames() {
        return this.httpDowngradeAppNames;
    }

    public HttpsFiltering getHttpsFilteringConfig() {
        return this.https;
    }

    public Keepalive getKeepalive() {
        return this.keepalive;
    }

    public int getLocalApiServerPort() {
        return this.localApiServerPort;
    }

    public int getLocalDnsProxyTcpPort() {
        return this.localDnsProxyTcpPort;
    }

    public OutboundProxyConfig getOutboundProxyConfig() {
        return this.outboundProxyConfig;
    }

    public boolean isFilterDnsTransparently() {
        return this.filterDnsTransparently;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public void setFilterDnsTransparently(boolean filterDnsTransparently) {
        this.filterDnsTransparently = filterDnsTransparently;
    }

    public void setFilteringConfig(FilteringConfig filtering) {
        this.filtering = filtering;
    }

    public void setHttpDowngradeAppNames(String[] httpDowngradeAppNames) {
        this.httpDowngradeAppNames = httpDowngradeAppNames;
    }

    public void setHttpsFilteringConfig(HttpsFiltering https) {
        this.https = https;
    }

    public void setKeepalive(Keepalive keepalive) {
        this.keepalive = keepalive;
    }

    public void setLocalApiServerPort(int localApiServerPort) {
        this.localApiServerPort = localApiServerPort;
    }

    public void setLocalDnsProxyTcpPort(int localDnsProxyTcpPort) {
        this.localDnsProxyTcpPort = localDnsProxyTcpPort;
    }

    public void setOutboundProxyConfig(OutboundProxyConfig outboundProxyConfig) {
        this.outboundProxyConfig = outboundProxyConfig;
    }
}
