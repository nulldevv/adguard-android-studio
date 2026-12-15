package L1;

import X3.a;
import f7.q;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** PersistentCustomFirewallRuleBundle_N93_3707ec4543.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"LL1/B$a;", "LX3/a;", "LL1/B;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/B;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class B$a implements a {
    public B$a() {
    }

    public B$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public B b(c4.a view) {
        p.g(view, "view");
        List list = view.m("packageNames", L1.B$a$a.e);
        if (list != null) {
            list = q.i0(list);
            if (list != null) {
                return new B(
                    list,
                    view.g("internetOnCellularIsAllowed"),
                    view.g("internetOnCellularIsAllowedWhenScreenTurnedOff"),
                    view.g("internetOnWiFiIsAllowed"),
                    view.g("internetOnWiFiIsAllowedWhenScreenTurnedOff"),
                    view.g("internetRoamingState")
                );
            }
        }

        list = q.m();
        return new B(
            list,
            view.g("internetOnCellularIsAllowed"),
            view.g("internetOnCellularIsAllowedWhenScreenTurnedOff"),
            view.g("internetOnWiFiIsAllowed"),
            view.g("internetOnWiFiIsAllowedWhenScreenTurnedOff"),
            view.g("internetRoamingState")
        );
    }
}
