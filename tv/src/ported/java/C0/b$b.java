package C0;

/** OrbotSupporter.kt */
public final class b$b {
    public final com.adguard.corelibs.network.OutboundProxyMode a;
    public final String b;
    public final Integer c;
    public final boolean d;

    public b$b(com.adguard.corelibs.network.OutboundProxyMode outboundProxyMode, String text, Integer integer, boolean flag) {
        this.a = outboundProxyMode;
        this.b = text;
        this.c = integer;
        this.d = flag;
    }

    public b$b(com.adguard.corelibs.network.OutboundProxyMode outboundProxyMode, String text, Integer integer, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(outboundProxyMode, text, integer, ((value & 8) != 0 ? true : flag));
    }
}
