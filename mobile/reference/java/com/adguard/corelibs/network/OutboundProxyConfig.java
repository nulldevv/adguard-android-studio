package com.adguard.corelibs.network;

import androidx.annotation.NonNull;
import androidx.core.os.EnvironmentCompat;
import ch.qos.logback.core.CoreConstants;

/* JADX INFO: loaded from: classes2.dex */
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

    public void setHost(String str) {
        this.host = str;
    }

    public void setMode(OutboundProxyMode outboundProxyMode) {
        this.mode = outboundProxyMode;
    }

    public void setPass(String str) {
        this.pass = str;
    }

    public void setPort(int i10) {
        this.port = i10;
    }

    public void setTrustAnyCertificate(boolean z9) {
        this.trustAnyCertificate = z9;
    }

    public void setUdpThroughSocks5Enabled(boolean z9) {
        this.udpThroughSocks5Enabled = z9;
    }

    public void setUser(String str) {
        this.user = str;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OutboundProxyConfig{mode=");
        sb.append(this.mode);
        sb.append(", host=");
        String str = this.host;
        String str2 = EnvironmentCompat.MEDIA_UNKNOWN;
        if (str == null) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        sb.append(str);
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", user=");
        String str3 = this.user;
        if (str3 == null) {
            str3 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        sb.append(str3);
        sb.append(", password=");
        String str4 = this.pass;
        if (str4 != null) {
            str2 = str4;
        }
        sb.append(str2);
        sb.append(", trustAnyCertificate=");
        sb.append(this.trustAnyCertificate);
        sb.append(", udpThroughSocks5Enabled=");
        sb.append(this.udpThroughSocks5Enabled);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
