package C0;

/** Extensions.kt */
public final class a {
    private a() {}

    public static final com.adguard.corelibs.network.OutboundProxyConfig a(C0.c item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        com.adguard.corelibs.network.OutboundProxyConfig outboundProxyConfig = new com.adguard.corelibs.network.OutboundProxyConfig();
        C0.c$a item2 = item.h();
        com.adguard.corelibs.network.OutboundProxyMode outboundProxyMode = item2.i();
        outboundProxyConfig.setMode(outboundProxyMode);
        C0.c$a item3 = item.h();
        String text = item3.h();
        outboundProxyConfig.setHost(text);
        C0.c$a item4 = item.h();
        int value = item4.j();
        outboundProxyConfig.setPort(value);
        C0.c$a item5 = item.h();
        String text2 = item5.m();
        outboundProxyConfig.setUser(text2);
        C0.c$a item6 = item.h();
        String text3 = item6.g();
        outboundProxyConfig.setPass(text3);
        C0.c$a item7 = item.h();
        boolean flag = item7.k();
        outboundProxyConfig.setTrustAnyCertificate(flag);
        C0.c$a item8 = item.h();
        boolean flag2 = item8.l();
        outboundProxyConfig.setUdpThroughSocks5Enabled(flag2);
        return outboundProxyConfig;
    }
}
