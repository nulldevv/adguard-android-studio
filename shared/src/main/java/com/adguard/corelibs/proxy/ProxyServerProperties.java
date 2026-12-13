package com.adguard.corelibs.proxy;

public class ProxyServerProperties {
    private final int localApiServerPort;
    private final int proxyListenPort;

    public ProxyServerProperties(int proxyListenPort, int localApiServerPort) {
        this.proxyListenPort = proxyListenPort;
        this.localApiServerPort = localApiServerPort;
    }

    public int getLocalApiServerPort() {
        return this.localApiServerPort;
    }

    public int getProxyListenPort() {
        return this.proxyListenPort;
    }
}
