package J;

import e7.E;
import h.d$e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;

/** HttpsFilteringManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class j$b extends n implements Function1 {
    public j$b(Object value) {
        super(1, value, j.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public final void b(d$e p0) {
        p.g(p0, "p0");
        j.e2((j)super.receiver, p0);
    }

    public Object invoke(Object value) {
        this.b((d$e)value);
        return E.a;
    }
}
