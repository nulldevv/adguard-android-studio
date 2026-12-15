package H;

import X3.a;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** GlobalFirewallRule.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"LH/B$a;", "LX3/a;", "LH/B;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LH/B;", "base_mobileRelease"},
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
        Boolean value = view.g("internetOnCellularIsAllowed");
        boolean flag;
        if (value != null) {
            flag = value;
        } else {
            flag = true;
        }

        value = view.g("internetOnCellularIsAllowedWhenScreenTurnedOff");
        boolean flag2;
        if (value != null) {
            flag2 = value;
        } else {
            flag2 = true;
        }

        value = view.g("internetOnWiFiIsAllowed");
        boolean flag3;
        if (value != null) {
            flag3 = value;
        } else {
            flag3 = true;
        }

        value = view.g("internetOnWiFiIsAllowedWhenScreenTurnedOff");
        boolean flag4;
        if (value != null) {
            flag4 = value;
        } else {
            flag4 = true;
        }

        Boolean value2 = view.g("internetRoamingState");
        boolean flag5;
        if (value2 != null) {
            flag5 = value2;
        } else {
            flag5 = true;
        }

        return new B(flag, flag2, flag3, flag4, flag5);
    }
}
