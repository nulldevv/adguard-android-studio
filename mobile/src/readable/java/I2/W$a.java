package I2;

import H.x$c;
import e7.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** QuickActionsViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class W$a extends kotlin.jvm.internal.n implements Function1 {
    public W$a(Object value) {
        super(
            1,
            value,
            W.class,
            "onNetworkActivityUpdatedEvent",
            "onNetworkActivityUpdatedEvent(Lcom/adguard/android/management/firewall/FirewallManager$NetworkActivityEventsUpdatedEvent;)V",
            0
        );
    }

    public final void b(x$c p0) {
        p.g(p0, "p0");
        W.l((W)super.receiver, p0);
    }

    public Object invoke(Object value) {
        this.b((x$c)value);
        return E.a;
    }
}
