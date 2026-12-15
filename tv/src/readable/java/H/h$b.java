package H;

import h.d$e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;
import m6.E;

/** HttpsFilteringManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class h$b extends n implements Function1 {
    public h$b(Object value) {
        super(1, value, h.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public Object invoke(Object value) {
        this.t((d$e)value);
        return E.a;
    }

    public final void t(d$e p0) {
        p.f(p0, "p0");
        h.R1((h)super.receiver, p0);
    }
}
