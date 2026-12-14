package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallGlobalRulesFragment.kt */
public final class FirewallGlobalRulesFragment$g extends kotlin.jvm.internal.r implements t7.a {
    public final A7.f e;

    public FirewallGlobalRulesFragment$g(A7.f item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        A7.f item = this.e;
        t7.a item2 = (t7.a) item;
        Object object = item2.invoke();
        I2.C$b item3 = (I2.C$b) object;
        if (item3 == null) {
            if (item3 == null) {
                return Boolean.valueOf(false);
            }
            boolean flag = item3.e();
            if (flag) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        boolean flag2 = item3.n();
        if (flag2) {
            if (item3 == null) {
                return Boolean.valueOf(false);
            }
            boolean flag3 = item3.e();
            if (flag3) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
