package com.adguard.android.ui.fragment.protection.firewall;

/** FirewallFragment.kt */
public final class FirewallFragment$o extends kotlin.jvm.internal.r implements t7.a {
    public final A7.f e;

    public FirewallFragment$o(A7.f item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        A7.f item = this.e;
        t7.a item2 = (t7.a) item;
        Object object = item2.invoke();
        I2.F$b item3 = (I2.F$b) object;
        if (item3 == null) {
            int value = (0 ^ 1);
            return Boolean.valueOf((value != 0));
        }
        boolean flag = item3.r();
        if (flag != true) {
            int value2 = (0 ^ 1);
            return Boolean.valueOf((value2 != 0));
        }
        int value3 = (1 ^ 1);
        return Boolean.valueOf((value3 != 0));
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
