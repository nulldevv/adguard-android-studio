package Q0;

/** StrategiesForProxyServer.kt */
public abstract class g {
    public final com.adguard.corelibs.proxy.FilterAction a;
    public final boolean b;
    public final String c;

    public g(com.adguard.corelibs.proxy.FilterAction filterAction, boolean flag, String text) {
        this.a = filterAction;
        this.b = flag;
        this.c = text;
    }

    public g(com.adguard.corelibs.proxy.FilterAction filterAction, boolean flag, String text, kotlin.jvm.internal.h item) {
        this(filterAction, flag, text);
    }

    public final com.adguard.corelibs.proxy.FilterAction a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }
}
