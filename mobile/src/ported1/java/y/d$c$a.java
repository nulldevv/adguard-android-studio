package y;

/** DnsFilteringManagerImpl.kt */
public final class d$c$a extends kotlin.jvm.internal.r implements t7.a {
    public static final y.d$c$a e;

    static {
        y.d$c$a item = new y.d$c$a();
        e = item;
    }

    public d$c$a() {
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
