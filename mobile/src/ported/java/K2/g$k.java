package K2;

/** TabAssistant.kt */
public final class g$k extends kotlin.jvm.internal.r implements t7.a {
    public final K2.g e;
    public final com.adguard.corelibs.proxy.ProxyFilter i;
    public final com.adguard.corelibs.network.OutboundProxyConfig j;
    public final kotlin.jvm.functions.Function1 k;
    public final v2.l l;
    public final int m;
    public final String n;
    public final boolean o;

    public g$k(K2.g item, com.adguard.corelibs.proxy.ProxyFilter proxyFilter, com.adguard.corelibs.network.OutboundProxyConfig outboundProxyConfig, kotlin.jvm.functions.Function1 function1, v2.l item2, int value, String text, boolean flag) {
        super(0);
        this.e = item;
        this.i = proxyFilter;
        this.j = outboundProxyConfig;
        this.k = function1;
        this.l = item2;
        this.m = value;
        this.n = text;
        this.o = flag;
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
        K2.g item4 = this.e;
        kotlin.jvm.functions.Function2 function2 = K2.g.w(item4);
        K2.g item5 = this.e;
        kotlin.jvm.functions.Function2 function22 = K2.g.v(item5);
        kotlin.jvm.functions.Function1 function1 = this.k;
        v2.l item6 = this.l;
        v2.c$c item7 = item2.n(text, proxyFilter, outboundProxyConfig, function2, function22, function1, item6);
        K2.g item8 = this.e;
        int value = this.m;
        String text2 = this.n;
        boolean flag = this.o;
        K2.g.A(item8, value, item7, text2, flag);
    }
}
