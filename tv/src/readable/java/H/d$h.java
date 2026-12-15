package h;

import B6.a;
import h.d$g;
import kotlin.jvm.internal.n;

/** AppsProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$h extends n implements a {
    public d$h(Object value) {
        super(0, value, d.class, "getApps", "getApps()Lcom/adguard/android/management/AppsProvider$ManagedApps;", 0);
    }

    public Object invoke() {
        return this.t();
    }

    public final d$g t() {
        return d.b((d)super.receiver);
    }
}
