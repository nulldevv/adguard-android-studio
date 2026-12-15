package L1;

import X3.a;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** GlobalFirewallRule_N93_3707ec4543.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"},
    d2 = {"LL1/r$a;", "LX3/a;", "LL1/r;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LL1/r;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class r$a implements a {
    public r$a() {
    }

    public r$a(h value) {
        this();
    }

    public Object a(c4.a value) {
        return this.b(value);
    }

    public r b(c4.a view) {
        p.g(view, "view");
        Boolean value = view.g("internetOnCellularIsAllowed");
        boolean flag = true;
        boolean flag2;
        if (value != null) {
            flag2 = value;
        } else {
            flag2 = true;
        }

        value = view.g("internetOnCellularIsAllowedWhenScreenTurnedOff");
        boolean flag3;
        if (value != null) {
            flag3 = value;
        } else {
            flag3 = true;
        }

        value = view.g("internetOnWiFiIsAllowed");
        boolean flag4;
        if (value != null) {
            flag4 = value;
        } else {
            flag4 = true;
        }

        value = view.g("internetOnWiFiIsAllowedWhenScreenTurnedOff");
        boolean flag5;
        if (value != null) {
            flag5 = value;
        } else {
            flag5 = true;
        }

        Boolean value2 = view.g("internetRoamingState");
        if (value2 != null) {
            flag = value2;
        }

        return new r(flag2, flag3, flag4, flag5, flag);
    }
}
