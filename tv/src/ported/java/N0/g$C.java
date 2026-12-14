package N0;

/** ProtectionManager.kt */
public final class g$C extends kotlin.jvm.internal.r implements B6.a {
    public final w.b$d e;

    public g$C(w.b$d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        w.b$d item = this.e;
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = item.a();
        String text = String.valueOf((Object) blockingMode);
        String[] array = new String[] {"Adblock rules blocking mode", text};
        return n6.q.p((Object[]) array);
    }
}
