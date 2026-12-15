package V2;

import e7.E;
import h.d$e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;

/** RecentActivityViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class l$b extends n implements Function1 {
    public l$b(Object value) {
        super(1, value, l.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public final void b(d$e p0) {
        p.g(p0, "p0");
        l.B((l)super.receiver, p0);
    }

    public Object invoke(Object value) {
        this.b((d$e)value);
        return E.a;
    }
}
