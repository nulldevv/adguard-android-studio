package w;

/** DnsFilteringManagerImpl.kt */
public final class c$c$a extends kotlin.jvm.internal.r implements B6.a {
    public static final w.c$c$a e;

    static {
        w.c$c$a item = new w.c$c$a();
        e = item;
    }

    public c$c$a() {
        super(0);
    }

    public final com.adguard.dnslibs.proxy.DnsProxySettings a() {
        return com.adguard.dnslibs.proxy.DnsProxySettings.getDefault();
    }

    public Object invoke() {
        com.adguard.dnslibs.proxy.DnsProxySettings dnsProxySettings = this.a();
        return dnsProxySettings;
    }
}
