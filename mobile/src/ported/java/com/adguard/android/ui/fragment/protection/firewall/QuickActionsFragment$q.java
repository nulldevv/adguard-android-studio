package com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt */
public final class QuickActionsFragment$q extends kotlin.jvm.internal.r implements t7.a {
    public final A7.f e;

    public QuickActionsFragment$q(A7.f item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        A7.f item = this.e;
        t7.a item2 = (t7.a) item;
        Object object = item2.invoke();
        I2.W$e item3 = (I2.W$e) object;
        if (item3 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item3.b();
        if (flag) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
