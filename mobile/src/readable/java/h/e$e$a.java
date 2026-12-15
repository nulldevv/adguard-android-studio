package h;

import F3.g;
import e7.E;
import h.e$e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;

/** CRLiteManager.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class e$e$a extends n implements Function1 {
    public e$e$a(Object value) {
        super(
            1,
            value,
            e$e.class,
            "onInternetStateChanged",
            "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V",
            0
        );
    }

    public final void b(g p0) {
        p.g(p0, "p0");
        e$e.f((e$e)super.receiver, p0);
    }

    public Object invoke(Object value) {
        this.b((g)value);
        return E.a;
    }
}
