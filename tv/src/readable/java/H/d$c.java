package h;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.p;
import l1.f$b;
import m6.E;

/** AppsProvider.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class d$c extends n implements Function1 {
    public d$c(Object value) {
        super(
            1,
            value,
            d.class,
            "onSystemLocaleChangedEvent",
            "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V",
            0
        );
    }

    public Object invoke(Object value) {
        this.t((f$b)value);
        return E.a;
    }

    public final void t(f$b p0) {
        p.f(p0, "p0");
        d.j((d)super.receiver, p0);
    }
}
