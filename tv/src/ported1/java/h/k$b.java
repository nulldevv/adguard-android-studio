package h;

/** LoggerConfigurator.kt */
public final class k$b {
    public static final u6.a a;
    public static final u6.a b;

    private k$b() {}

    static {
        com.adguard.dnslibs.proxy.DnsProxy.LogLevel[] array = com.adguard.dnslibs.proxy.DnsProxy.LogLevel.values();
        u6.a item = u6.b.a((Enum[]) array);
        a = item;
        com.adguard.corelibs.logger.NativeLoggerLogLevel[] array2 = com.adguard.corelibs.logger.NativeLoggerLogLevel.values();
        u6.a item2 = u6.b.a((Enum[]) array2);
        b = item2;
    }
}
