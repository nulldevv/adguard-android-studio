package H;

import e7.E;
import h.d$e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;

/** FirewallManagerImpl.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class y$b extends n implements Function1 {
    public y$b(Object value) {
        super(1, value, y.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
    }

    public final void b(d$e p0) {
        p.g(p0, "p0");
        y.Cb((y)super.receiver, p0);
    }

    public Object invoke(Object value) {
        this.b((d$e)value);
        return E.a;
    }
}
