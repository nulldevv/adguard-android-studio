package y1;

/** StrategiesForNativeStack.kt */
public abstract class i {
    public final com.adguard.corelibs.tcpip.ConnectionRequestResult a;
    public final String b;

    public i(com.adguard.corelibs.tcpip.ConnectionRequestResult connectionRequestResult, String text) {
        this.a = connectionRequestResult;
        this.b = text;
    }

    public i(com.adguard.corelibs.tcpip.ConnectionRequestResult connectionRequestResult, String text, kotlin.jvm.internal.h item) {
        this(connectionRequestResult, text);
    }

    public final String a() {
        return this.b;
    }

    public final com.adguard.corelibs.tcpip.ConnectionRequestResult b() {
        return this.a;
    }
}
