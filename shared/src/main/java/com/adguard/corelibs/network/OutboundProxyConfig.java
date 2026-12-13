package com.adguard.corelibs.network;

import androidx.annotation.NonNull;

public class OutboundProxyConfig {
    private String host;
    private OutboundProxyMode mode = OutboundProxyMode.DIRECT;
    private String pass;
    private int port;
    private boolean trustAnyCertificate;
    private boolean udpThroughSocks5Enabled;
    private String user;

    public String getHost() {
        return this.host;
    }

    public OutboundProxyMode getMode() {
        return this.mode;
    }

    public String getPass() {
        return this.pass;
    }

    public int getPort() {
        return this.port;
    }

    public String getUser() {
        return this.user;
    }

    public boolean isTrustAnyCertificate() {
        return this.trustAnyCertificate;
    }

    public boolean isUdpThroughSocks5Enabled() {
        return this.udpThroughSocks5Enabled;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setMode(OutboundProxyMode mode) {
        this.mode = mode;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public void setTrustAnyCertificate(boolean trustAnyCertificate) {
        this.trustAnyCertificate = trustAnyCertificate;
    }

    public void setUdpThroughSocks5Enabled(boolean udpThroughSocks5Enabled) {
        this.udpThroughSocks5Enabled = udpThroughSocks5Enabled;
    }

    public void setUser(String user) {
        this.user = user;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OutboundProxyConfig{mode=");
        sb.append(this.mode);
        sb.append(", host=");
        String str = this.host;
        if (str == null) {
            str = "unknown";
        }
        sb.append(str);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", user=");
        String str2 = this.user;
        if (str2 == null) {
            str2 = "unknown";
        }
        sb.append(str2);
        sb.append(", password=");
        String str3 = this.pass;
        sb.append(str3 != null ? str3 : "unknown");
        sb.append(", trustAnyCertificate=");
        sb.append(this.trustAnyCertificate);
        sb.append(", udpThroughSocks5Enabled=");
        sb.append(this.udpThroughSocks5Enabled);
        sb.append('}');
        return sb.toString();
    }
}
