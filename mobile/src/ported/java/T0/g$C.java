package T0;

/** ProtectionManager.kt */
public final class g$C extends kotlin.jvm.internal.r implements t7.a {
    public final y.c$e e;

    public g$C(y.c$e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        y.c$e item = this.e;
        com.adguard.dnslibs.proxy.DnsProxySettings.BlockingMode blockingMode = item.a();
        String text = String.valueOf((Object) blockingMode);
        String[] array = new String[] {"Adblock rules blocking mode", text};
        return f7.q.p((Object[]) array);
    }
}
