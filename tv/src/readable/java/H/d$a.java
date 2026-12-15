package h;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;
import l1.d$b;
import m6.E;

/** AppsProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$a extends n implements Function1 {
    public d$a(Object value) {
        super(1, value, d.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
    }

    public Object invoke(Object value) {
        this.t((d$b)value);
        return E.a;
    }

    public final void t(d$b p0) {
        p.f(p0, "p0");
        d.h((d)super.receiver, p0);
    }
}
