package com.adguard.corelibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyServerProperties {
    private final int localApiServerPort;
    private final int proxyListenPort;

    public ProxyServerProperties(int i10, int i11) {
        this.proxyListenPort = i10;
        this.localApiServerPort = i11;
    }

    public int getLocalApiServerPort() {
        return this.localApiServerPort;
    }

    public int getProxyListenPort() {
        return this.proxyListenPort;
    }
}
