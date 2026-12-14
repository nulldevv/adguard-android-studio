package K2;

/** TabAssistant.kt */
public final class g$i extends kotlin.jvm.internal.r implements t7.a {
    public final K2.g e;
    public final com.adguard.corelibs.proxy.ProxyFilter i;
    public final com.adguard.corelibs.network.OutboundProxyConfig j;

    public g$i(K2.g item, com.adguard.corelibs.proxy.ProxyFilter proxyFilter, com.adguard.corelibs.network.OutboundProxyConfig outboundProxyConfig) {
        super(0);
        this.e = item;
        this.i = proxyFilter;
        this.j = outboundProxyConfig;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        K2.g item = this.e;
        v2.c item2 = K2.g.r(item);
        K2.g item3 = this.e;
        String text = K2.g.x(item3);
        com.adguard.corelibs.proxy.ProxyFilter proxyFilter = this.i;
        com.adguard.corelibs.network.OutboundProxyConfig outboundProxyConfig = this.j;
        item2.j(text, proxyFilter, outboundProxyConfig);
    }
}
