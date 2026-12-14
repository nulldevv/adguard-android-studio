package h;

/** LoggerConfigurator.kt */
public final class k$b {
    public static final m7.a a;
    public static final m7.a b;

    private k$b() {}

    static {
        com.adguard.dnslibs.proxy.DnsProxy.LogLevel[] array = com.adguard.dnslibs.proxy.DnsProxy.LogLevel.values();
        m7.a item = m7.b.a((Enum[]) array);
        a = item;
        com.adguard.corelibs.logger.NativeLoggerLogLevel[] array2 = com.adguard.corelibs.logger.NativeLoggerLogLevel.values();
        m7.a item2 = m7.b.a((Enum[]) array2);
        b = item2;
    }
}
