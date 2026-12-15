package W0;

import com.adguard.corelibs.proxy.FilterAction;

/** StrategiesForProxyServer.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"},
    d2 = {"LW0/g$f;", "LW0/g;", "<init>", "()V", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class g$f extends g {
    public static final g$f d = new g$f();

    public g$f() {
        super(FilterAction.REJECT, true, "Open connections limit is maxed out", null);
    }
}
